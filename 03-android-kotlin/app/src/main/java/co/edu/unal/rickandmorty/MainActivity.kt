package co.edu.unal.rickandmorty

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import co.edu.unal.rickandmorty.ui.CharactersScreen
import co.edu.unal.rickandmorty.ui.TallerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Punto de entrada: aplica el tema y muestra la pantalla
        setContent {
            TallerTheme {
                CharactersScreen()
            }
        }
    }
}