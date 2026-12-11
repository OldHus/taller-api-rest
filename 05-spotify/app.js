// Login con OAuth 2.0 (PKCE) y búsqueda en la Web API de Spotify.
// PKCE permite autenticarse desde el navegador sin Client Secret.

const config = window.SPOTIFY_CONFIG
const AUTH_URL = 'https://accounts.spotify.com/authorize'
const TOKEN_URL = 'https://accounts.spotify.com/api/token'
const API = 'https://api.spotify.com/v1'
const SCOPES = 'user-read-private' // permisos que se piden al usuario

const $ = (id) => document.getElementById(id)
const logEl = $('log')
let primerLog = true

function log(metodo, url, status) {
  if (primerLog) { logEl.innerHTML = ''; primerLog = false }
  const clase = status >= 200 && status < 300 ? 'ok' : 'bad'
  logEl.innerHTML += `<div><span class="status ${clase}">${status}</span>${metodo} ${url}</div>`
}

function avisar(html) {
  const el = $('aviso')
  el.innerHTML = html
  el.hidden = !html
}

// PKCE: cadena aleatoria (code verifier)
function aleatorio(largo) {
  const chars = 'ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789'
  const valores = crypto.getRandomValues(new Uint8Array(largo))
  return Array.from(valores, (v) => chars[v % chars.length]).join('')
}

// PKCE: hash SHA-256 del verifier en base64url (code challenge)
async function challengeDe(verifier) {
  const hash = await crypto.subtle.digest('SHA-256', new TextEncoder().encode(verifier))
  return btoa(String.fromCharCode(...new Uint8Array(hash)))
    .replace(/=/g, '').replace(/\+/g, '-').replace(/\//g, '_')
}

async function login() {
  const verifier = aleatorio(64)
  localStorage.setItem('code_verifier', verifier)
  const params = new URLSearchParams({
    response_type: 'code',
    client_id: config.clientId,
    scope: SCOPES,
    code_challenge_method: 'S256',
    code_challenge: await challengeDe(verifier),
    redirect_uri: config.redirectUri,
  })
  window.location.href = `${AUTH_URL}?${params}`
}

async function cambiarCodigoPorToken(code) {
  const res = await fetch(TOKEN_URL, {
    method: 'POST',
    headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
    body: new URLSearchParams({
      grant_type: 'authorization_code',
      code,
      redirect_uri: config.redirectUri,
      client_id: config.clientId,
      code_verifier: localStorage.getItem('code_verifier'),
    }),
  })
  log('POST', TOKEN_URL, res.status)
  const data = await res.json()
  if (!res.ok) throw new Error(data.error_description || data.error || 'No se pudo obtener el token')
  sessionStorage.setItem('access_token', data.access_token)
  localStorage.removeItem('code_verifier')
}

async function llamarApi(ruta) {
  const url = `${API}${ruta}`
  const res = await fetch(url, {
    headers: { Authorization: `Bearer ${sessionStorage.getItem('access_token')}` },
  })
  log('GET', url, res.status)

  if (res.status === 401) {
    sessionStorage.removeItem('access_token')
    mostrarSesion(false)
    throw new Error('<b>401 Unauthorized:</b> el token venció o no es válido. Vuelve a iniciar sesión.')
  }
  if (res.status === 403) {
    throw new Error('<b>403 Forbidden:</b> Spotify sabe quién eres, pero esta cuenta no está autorizada en la app. En el nivel Personal solo entran los usuarios que el dueño agregue (máximo 5).')
  }
  if (!res.ok) throw new Error(`El API respondió ${res.status}`)
  return res.json()
}

async function cargarPerfil() {
  const yo = await llamarApi('/me')
  $('perfil').innerHTML = `Sesión de <b>${yo.display_name ?? yo.id}</b>`
}

const TIPOS = [
  { clave: 'tracks', tipo: 'track', titulo: 'Canciones' },
  { clave: 'artists', tipo: 'artist', titulo: 'Artistas' },
  { clave: 'albums', tipo: 'album', titulo: 'Álbumes' },
]
let items = {}

function tarjeta(item, tipo) {
  const foto = tipo === 'track' ? item.album?.images?.[0]?.url : item.images?.[0]?.url
  const sub = tipo === 'artist'
    ? 'Artista'
    : item.artists.map((a) => a.name).join(', ')
  return `
    <div class="card ${tipo === 'artist' ? 'artista' : ''}" data-id="${item.id}" data-tipo="${tipo}" role="button" tabindex="0">
      <div class="portada">
        ${foto ? `<img src="${foto}" alt="${item.name}" loading="lazy">` : '<div class="sin-foto"></div>'}
        <div class="play" aria-hidden="true"><svg viewBox="0 0 24 24" fill="#0b1424"><path d="M7 4v16l13-8z"/></svg></div>
      </div>
      <p title="${item.name}">${item.name}</p>
      <span>${sub}</span>
    </div>`
}

async function buscar(evento) {
  evento.preventDefault()
  avisar('')
  const q = $('q').value.trim()
  // En el nivel Personal el máximo es 10 resultados por tipo
  const params = new URLSearchParams({ q, type: 'track,artist,album', limit: '6' })
  try {
    const data = await llamarApi(`/search?${params}`)
    items = {}
    let html = ''
    for (const { clave, tipo, titulo } of TIPOS) {
      const lista = (data[clave]?.items || []).filter(Boolean)
      lista.forEach((it) => { items[`${tipo}:${it.id}`] = it })
      if (lista.length) {
        html += `<section class="seccion"><h2>${titulo}</h2><div class="fila">${lista.map((it) => tarjeta(it, tipo)).join('')}</div></section>`
      }
    }
    $('resultados').innerHTML = html || '<p class="vacio">Sin resultados. Prueba con otra búsqueda.</p>'
    const primera = data.tracks?.items?.[0]
    if (primera) reproducir('track', primera.id)
  } catch (e) {
    avisar(e.message)
  }
}

// El reproductor embebido de Spotify no necesita token
function reproducir(tipo, id) {
  const item = items[`${tipo}:${id}`]
  if (!item) return
  const embed = $('embed')
  embed.src = `https://open.spotify.com/embed/${tipo}/${id}?utm_source=generator`
  embed.classList.toggle('alto', tipo !== 'track')
  $('abrir').href = item.external_urls.spotify
  $('player').hidden = false
  document.querySelectorAll('.card').forEach((c) =>
    c.classList.toggle('activa', c.dataset.id === id && c.dataset.tipo === tipo))
  $('player').scrollIntoView({ behavior: 'smooth', block: 'nearest' })
}

function alHacerClic(evento) {
  const card = evento.target.closest('.card')
  if (card) reproducir(card.dataset.tipo, card.dataset.id)
}

function mostrarSesion(activa) {
  $('sin-sesion').hidden = activa
  $('con-sesion').hidden = !activa
  $('perfil-caja').hidden = !activa
}

function logout() {
  sessionStorage.removeItem('access_token')
  $('resultados').innerHTML = ''
  $('player').hidden = true
  $('embed').removeAttribute('src')
  avisar('')
  mostrarSesion(false)
}

// Al volver del login, Spotify agrega ?code= a la URL
async function iniciar() {
  if (!config || config.clientId.startsWith('PEGA_')) {
    avisar('Falta configurar <b>config.js</b> con tu Client ID. Mira el README.')
    $('login').disabled = true
    return
  }
  $('login').onclick = login
  $('logout').onclick = logout
  $('buscar').onsubmit = buscar
  $('resultados').onclick = alHacerClic
  $('resultados').onkeydown = (e) => { if (e.key === 'Enter') alHacerClic(e) }

  const params = new URLSearchParams(window.location.search)
  try {
    if (params.get('error')) throw new Error(`Spotify respondió: ${params.get('error')}`)
    if (params.get('code')) {
      await cambiarCodigoPorToken(params.get('code'))
      window.history.replaceState({}, '', config.redirectUri) // limpia ?code= de la URL
    }
    if (sessionStorage.getItem('access_token')) {
      mostrarSesion(true)
      await cargarPerfil()
    }
  } catch (e) {
    avisar(e.message)
  }
}

iniciar()