import { useEffect, useState } from 'react'
import Card from './Card.jsx'

const URL = 'https://rickandmortyapi.com/api/character'

export default function App() {
  // 1. ESTADO: una caja vacía donde guardaremos los personajes
  const [personajes, setPersonajes] = useState([])
  const [cargando, setCargando] = useState(true)
  const [error, setError] = useState(null)

  // 2. EFECTO: cuando la página carga, le pedimos los datos al API
  useEffect(() => {
    fetch(URL)
      .then((res) => {
        if (!res.ok) throw new Error(`El servidor respondió ${res.status}`)
        return res.json()
      })
      .then((data) => setPersonajes(data.results))
      .catch((err) => setError(err.message))
      .finally(() => setCargando(false))
  }, [])

  // 3. RENDER: cada objeto del JSON se vuelve una tarjeta
  return (
    <main>
      <header>
        <p className="eyebrow"><b>GET</b> {URL}</p>
        <h1>Personajes de Rick and Morty</h1>
      </header>

      {cargando && <p className="mensaje">Cargando personajes…</p>}
      {error && <p className="mensaje error">Algo salió mal: {error}</p>}

      <section className="grid">
        {personajes.map((p) => (
          <Card
            key={p.id}
            nombre={p.name}
            foto={p.image}
            estado={p.status}
            especie={p.species}
          />
        ))}
      </section>
    </main>
  )
}
