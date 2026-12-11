package co.edu.unal.rickandmorty.data

// Modelos con la misma forma del JSON que devuelve el API.

data class CharacterResponse(
    val info: Info,
    val results: List<Character>
)

// Datos de paginación
data class Info(
    val count: Int,
    val pages: Int,
    val next: String?, // null en la última página
    val prev: String?
)

data class Character(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val image: String
)