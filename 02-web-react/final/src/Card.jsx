// Tarjeta visual de un personaje. Solo recibe datos y los pinta:
// no sabe nada del API. Eso es separar la vista de la lógica.
export default function Card({ nombre, foto, estado, especie }) {
  return (
    <article className="card">
      <div className="foto">
        <img src={foto} alt={nombre} loading="lazy" />
        <span className={`estado estado-${estado.toLowerCase()}`}>{estado}</span>
      </div>
      <div className="card-body">
        <h3 title={nombre}>{nombre}</h3>
        <p className="especie">{especie}</p>
      </div>
    </article>
  )
}