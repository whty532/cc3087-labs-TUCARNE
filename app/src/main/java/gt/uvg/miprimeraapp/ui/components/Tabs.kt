package gt.uvg.miprimeraapp.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun Tabs(
    selectedTab: String,
    onTabSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(20.dp)
    ) {

        Text(
            text = "Para ti",
            fontWeight = if (selectedTab == "Para ti") {
                FontWeight.Bold
            } else {
                FontWeight.Normal
            },
            color = if (selectedTab == "Para ti") {
                Color.Black
            } else {
                Color.Gray
            },
            modifier = Modifier.clickable {
                onTabSelected("Para ti")
            }
        )

        Text(
            text = "Siguiendo",
            fontWeight = if (selectedTab == "Siguiendo") {
                FontWeight.Bold
            } else {
                FontWeight.Normal
            },
            color = if (selectedTab == "Siguiendo") {
                Color.Black
            } else {
                Color.Gray
            },
            modifier = Modifier.clickable {
                onTabSelected("Siguiendo")
            }
        )

        Text(
            text = "Destacados",
            fontWeight = if (selectedTab == "Destacados") {
                FontWeight.Bold
            } else {
                FontWeight.Normal
            },
            color = if (selectedTab == "Destacados") {
                Color.Black
            } else {
                Color.Gray
            },
            modifier = Modifier.clickable {
                onTabSelected("Destacados")
            }
        )

    }

}