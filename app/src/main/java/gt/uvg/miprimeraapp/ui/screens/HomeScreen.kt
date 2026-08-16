package gt.uvg.miprimeraapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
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

    // Estado de la busqueda
    var searchQuery by rememberSaveable {
        mutableStateOf("")
    }

    // Estado del filtro de lecturas cortas
    var showShortReadsOnly by rememberSaveable {
        mutableStateOf(false)
    }

    // Estado de la pestana seleccionada
    var selectedTab by rememberSaveable {
        mutableStateOf("Para ti")
    }

    // Estado del contador de aplausos
    var applauseCount by rememberSaveable {
        mutableIntStateOf(0)
    }

    // Lista que cambia dependiendo de los filtros
    val visibleArticles = articles.filter { article ->

        val matchesSearch =
            article.title.contains(
                searchQuery,
                ignoreCase = true
            ) ||
                    article.author.contains(
                        searchQuery,
                        ignoreCase = true
                    )

        val matchesShortReads =
            !showShortReadsOnly ||
                    article.readingMinutes <= 5

        val matchesTab = when (selectedTab) {

            "Siguiendo" -> article.isAuthorFollowed

            "Destacados" -> article.isFeatured

            else -> true
        }

        matchesSearch &&
                matchesShortReads &&
                matchesTab
    }

    Column(
        modifier = modifier.fillMaxSize()
    ) {

        TopBar()

        Tabs(
            selectedTab = selectedTab,
            onTabSelected = {
                selectedTab = it
            }
        )

        Divider()

        // Busqueda
        OutlinedTextField(
            value = searchQuery,
            onValueChange = {
                searchQuery = it
            },
            placeholder = {
                Text("Buscar por titulo o autor")
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )

        // Filtro de lecturas cortas
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            Switch(
                checked = showShortReadsOnly,
                onCheckedChange = {
                    showShortReadsOnly = it
                }
            )

            Text(
                text = "Solo lecturas cortas",
                modifier = Modifier.padding(
                    start = 8.dp,
                    top = 12.dp
                )
            )

        }

        // Cantidad de resultados
        Text(
            text = "${visibleArticles.size} resultados",
            modifier = Modifier.padding(
                start = 16.dp,
                top = 8.dp,
                bottom = 8.dp
            )
        )

        // Contador de aplausos
        Button(
            onClick = {
                applauseCount++
            },
            modifier = Modifier.padding(
                start = 16.dp,
                bottom = 8.dp
            )
        ) {

            Text(
                text = "👏 $applauseCount"
            )

        }

        // Cuando no hay articulos
        if (visibleArticles.isEmpty()) {

            Text(
                text = "No se encontraron articulos",
                modifier = Modifier.padding(16.dp)
            )

            Text(
                text = "Cambia la pestana, la busqueda o el filtro.",
                modifier = Modifier.padding(horizontal = 16.dp)
            )

        } else {

            // Muestra los articulos
            visibleArticles.forEach { article ->

                MediumArticle(
                    article = article
                )

                Divider()

            }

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