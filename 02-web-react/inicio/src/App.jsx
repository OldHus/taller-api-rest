import { useEffect, useState } from 'react'
import Card from './Card.jsx'

const URL = 'https://rickandmortyapi.com/api/character'

export default function App() {
  const personajes = [] // TODO 1: reemplaza esta línea

  useEffect(() => {
    // TODO 2: pide los datos aquí
  }, [])

  return (
    <main>
      <header>
        <p className="eyebrow"><b>GET</b> {URL}</p>
        <h1>Personajes de Rick and Morty</h1>
      </header>

      {personajes.length === 0 && (
        <p className="mensaje">Aún no hay personajes. Completa los TODO 1 y 2.</p>
      )}

      <section className="grid">
        {/* TODO 3: dibuja una tarjeta por cada personaje */}
      </section>
    </main>
  )
}