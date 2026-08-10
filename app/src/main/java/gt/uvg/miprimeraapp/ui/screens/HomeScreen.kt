package gt.uvg.miprimeraapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import gt.uvg.miprimeraapp.data.articles
import gt.uvg.miprimeraapp.ui.components.Divider
import gt.uvg.miprimeraapp.ui.components.MediumArticle
import gt.uvg.miprimeraapp.ui.components.Tabs
import gt.uvg.miprimeraapp.ui.components.TopBar
import gt.uvg.miprimeraapp.ui.theme.MiPrimeraAppTheme

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier
) {
    //me ayudó chat utilizando el forEach que recorre colecciones como una lista y se usa para
    // facilitar la lectura sin usar bucles infinitos
    Column(
        modifier = modifier.fillMaxSize()
    ) {

        TopBar()

        Tabs()

        Divider()

        articles.forEach { article ->

            MediumArticle(
                article = article
            )

            Divider()

        }

    }

}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {

    MiPrimeraAppTheme(
        darkTheme = false,
        dynamicColor = false
    ) {

        HomeScreen()

    }

}