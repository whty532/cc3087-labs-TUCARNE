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
import gt.uvg.miprimeraapp.model.Article
import gt.uvg.miprimeraapp.ui.components.Divider
import gt.uvg.miprimeraapp.ui.components.MediumArticle
import gt.uvg.miprimeraapp.ui.components.Tabs
import gt.uvg.miprimeraapp.ui.components.TopBar

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier
) {

    var searchQuery by rememberSaveable {
        mutableStateOf("")
    }

    var showShortReadsOnly by rememberSaveable {
        mutableStateOf(false)
    }

    var selectedTab by rememberSaveable {
        mutableStateOf("Para ti")
    }

    var applauseCount by rememberSaveable {
        mutableIntStateOf(0)
    }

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

    HomeContent(
        visibleArticles = visibleArticles,

        searchQuery = searchQuery,
        onSearchQueryChange = {
            searchQuery = it
        },

        showShortReadsOnly = showShortReadsOnly,
        onShortReadsOnlyChange = {
            showShortReadsOnly = it
        },

        selectedTab = selectedTab,
        onTabSelected = {
            selectedTab = it
        },

        applauseCount = applauseCount,
        onApplaud = {
            applauseCount++
        },

        modifier = modifier
    )
}

@Composable
fun HomeContent(
    visibleArticles: List<Article>,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    showShortReadsOnly: Boolean,
    onShortReadsOnlyChange: (Boolean) -> Unit,
    selectedTab: String,
    onTabSelected: (String) -> Unit,
    applauseCount: Int,
    onApplaud: () -> Unit,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier.fillMaxSize()
    ) {

        TopBar()

        Tabs(
            selectedTab = selectedTab,
            onTabSelected = onTabSelected
        )

        Divider()

        // Busqueda
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChange,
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
                onCheckedChange = onShortReadsOnlyChange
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

        // Aplausos
        Button(
            onClick = onApplaud,
            modifier = Modifier.padding(
                start = 16.dp,
                bottom = 8.dp
            )
        ) {

            Text(
                text = "👏 $applauseCount"
            )

        }

        // Estado sin resultados
        if (visibleArticles.isEmpty()) {

            Text(
                text = "No se encontraron articulos",
                modifier = Modifier.padding(16.dp)
            )

            Text(
                text = "Cambia la pestaña, la busqueda o el filtro.",
                modifier = Modifier.padding(horizontal = 16.dp)
            )

        } else {

            visibleArticles.forEach { article ->

                MediumArticle(
                    article = article
                )

                Divider()

            }

        }

    }
}

@Preview(
    showBackground = true,
    name = "Con resultados"
)
@Composable
fun HomeContentWithResultsPreview() {

    HomeContent(
        visibleArticles = articles,
        searchQuery = "a",
        onSearchQueryChange = {},
        showShortReadsOnly = false,
        onShortReadsOnlyChange = {},
        selectedTab = "Para ti",
        onTabSelected = {},
        applauseCount = 3,
        onApplaud = {}
    )
}

@Preview(
    showBackground = true,
    name = "Sin resultados"
)
@Composable
fun HomeContentEmptyPreview() {

    HomeContent(
        visibleArticles = emptyList(),
        searchQuery = "sin coincidencia",
        onSearchQueryChange = {},
        showShortReadsOnly = false,
        onShortReadsOnlyChange = {},
        selectedTab = "Destacados",
        onTabSelected = {},
        applauseCount = 3,
        onApplaud = {}
    )
}