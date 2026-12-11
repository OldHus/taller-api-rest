import { useEffect, useState } from 'react'
import Card from './Card.jsx'

const URL = 'https://rickandmortyapi.com/api/character'

export default function App() {
  const [personajes, setPersonajes] = useState([])
  const [cargando, setCargando] = useState(true)
  const [error, setError] = useState(null)

  useEffect(() => {
    fetch(URL)
      .then((res) => {
        // fetch no falla con un 404 o un 500: hay que revisar res.ok
        if (!res.ok) throw new Error(`El servidor respondió ${res.status}`)
        return res.json()
      })
      .then((data) => setPersonajes(data.results))
      .catch((err) => setError(err.message))
      .finally(() => setCargando(false))
  }, [])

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