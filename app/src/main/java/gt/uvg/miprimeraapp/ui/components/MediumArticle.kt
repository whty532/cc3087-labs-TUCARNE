package gt.uvg.miprimeraapp.ui.components

import androidx.compose.ui.tooling.preview.Preview
import gt.uvg.miprimeraapp.data.articles
import gt.uvg.miprimeraapp.ui.theme.MiPrimeraAppTheme
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import gt.uvg.miprimeraapp.model.Article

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
                        .background(Color(0xFF3EE1B3))
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = article.name,
                    fontSize = 12.sp,
                    color = Color.Gray
                )

            }

            Spacer(modifier = Modifier.height(8.dp))

            // Título
            Text(
                text = article.title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Resumen
            Text(
                text = article.resume,
                fontSize = 14.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Metadata
            Row {

                Text(
                    text = "${article.readTime} min de lectura • ${article.date}",
                    fontSize = 12.sp,
                    color = Color.Gray
                )

            }

        }

        Spacer(modifier = Modifier.width(16.dp))

        // Miniatura
        Box(
            modifier = Modifier
                .size(80.dp)
                .background(Color(0xFFE8C588))
        )

    }

}

@Preview(showBackground = true)
@Composable
fun MediumArticlePreview() {

    MiPrimeraAppTheme {

        MediumArticle(
            article = articles[0]
        )

    }

}