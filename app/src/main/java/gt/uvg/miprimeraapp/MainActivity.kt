package gt.uvg.miprimeraapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import gt.uvg.miprimeraapp.ui.screens.HomeScreen
import gt.uvg.miprimeraapp.ui.theme.MiPrimeraAppTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            MiPrimeraAppTheme(
                //me aparecia en negro la pantalla entonces le pedi a chat que me ayudara para
                //quitarle el dark theme
                darkTheme = false,
                dynamicColor = false
            ) {

                Scaffold { innerPadding ->

                    HomeScreen(
                        modifier = Modifier.padding(innerPadding)
                    )

                }

            }

        }

    }
}