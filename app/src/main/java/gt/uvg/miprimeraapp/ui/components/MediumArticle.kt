package gt.uvg.miprimeraapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import gt.uvg.miprimeraapp.data.articles
import gt.uvg.miprimeraapp.model.Article
import gt.uvg.miprimeraapp.ui.theme.MiPrimeraAppTheme

@Composable
fun MediumArticle(
    article: Article,
    modifier: Modifier = Modifier
) {

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {

        Column(
            modifier = Modifier.weight(1f)
        ) {

            // Autor
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF3BE1C6))
                )

                Spacer(
                    modifier = Modifier.width(8.dp)
                )

                Text(
                    text = article.author,
                    fontSize = 12.sp,
                    color = Color.Gray
                )

            }

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            // Titulo
            Text(
                text = article.title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            // Extracto
            Text(
                text = article.excerpt,
                fontSize = 14.sp,
                color = Color.Gray
            )

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            // Tiempo de lectura y fecha
            Row {

                Text(
                    text = "${article.readingMinutes} min de lectura • ${article.date}",
                    fontSize = 12.sp,
                    color = Color.Gray
                )

            }

        }

        Spacer(
            modifier = Modifier.width(16.dp)
        )

        // Miniatura
        Box(
            modifier = Modifier
                .size(80.dp)
                .background(Color(0xFFE8C77F))
        )

    }

}

@Preview(showBackground = true)
@Composable
fun MediumArticlePreview() {

    MiPrimeraAppTheme(
        darkTheme = false,
        dynamicColor = false
    ) {

        MediumArticle(
            article = articles[0]
        )

    }

}