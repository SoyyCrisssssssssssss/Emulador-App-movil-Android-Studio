package com.example.musicapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.musicapp.R
import androidx.compose.material3.Text
import androidx.compose.material3.Button


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MusicApp()
        }
    }
}

@Composable
fun MusicApp() {
    var selectedGenre by remember { mutableStateOf("Todos") }
    val genres = listOf("Todos", "Pop", "Rock", "Jazz", "Electrónica", "Hip Hop")

    val featuredSongs = listOf(
        mapOf("title" to "Blinding Lights", "genre" to "Pop", "imageRes" to R.drawable.theweekend, "rating" to 4.9f),
        mapOf("title" to "Back in Black", "genre" to "Rock", "imageRes" to R.drawable.acdc, "rating" to 4.7f),
        mapOf("title" to "Take Five", "genre" to "Jazz", "imageRes" to R.drawable.jazz, "rating" to 4.8f),
        mapOf("title" to "Titanium", "genre" to "Electrónica", "imageRes" to R.drawable.skrillex, "rating" to 4.6f)
    )

    val allSongs = listOf(
        *featuredSongs.toTypedArray(),
        mapOf("title" to "Lose Yourself", "genre" to "Hip Hop", "imageRes" to R.drawable.eminem, "rating" to 4.9f),
        mapOf("title" to "Levitating", "genre" to "Pop", "imageRes" to R.drawable.bbno, "rating" to 4.5f),
        mapOf("title" to "Sweet Child O' Mine", "genre" to "Rock", "imageRes" to R.drawable.guns, "rating" to 4.6f),
        mapOf("title" to "So What", "genre" to "Jazz", "imageRes" to R.drawable.jazz2, "rating" to 4.9f)
    )

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Explorar Música", fontSize = 24.sp, fontWeight = FontWeight.Bold)

        Text("Géneros", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        LazyRow {
            items(genres) { genre ->
                Button(onClick = { selectedGenre = genre }) {
                    Text(genre)
                }
            }
        }

        Text("Destacados", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        LazyRow {
            items(featuredSongs) { song ->
                Column(Modifier.width(180.dp)) {
                    Image(
                        painter = painterResource(id = song["imageRes"] as Int),
                        contentDescription = song["title"] as String,
                        modifier = Modifier
                            .height(120.dp)
                            .fillMaxWidth(),
                        contentScale = ContentScale.Crop
                    )
                    Text(song["title"] as String, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text(song["genre"] as String, fontSize = 12.sp)
                    Text("★ ${song["rating"]}", fontSize = 14.sp)
                    Button(onClick = { }) {
                        Text("Escuchar")
                    }
                }
            }
        }

        Text("Todas las Canciones", fontSize = 18.sp, fontWeight = FontWeight.Bold)

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(
                if (selectedGenre == "Todos") allSongs
                else allSongs.filter { (it["genre"] as String).contains(selectedGenre, ignoreCase = true) }
            ) { song ->
                Row(Modifier.padding(8.dp)) {
                    Image(
                        painter = painterResource(id = song["imageRes"] as Int),
                        contentDescription = song["title"] as String,
                        modifier = Modifier.size(80.dp),
                        contentScale = ContentScale.Crop
                    )
                    Column(Modifier.weight(1f).padding(start = 8.dp)) {
                        Text(song["title"] as String, fontWeight = FontWeight.Bold)
                        Text(song["genre"] as String, fontSize = 12.sp)
                        Text("★ ${song["rating"]}", fontSize = 14.sp)
                    }
                    Button(onClick = { }) {
                        Text("Comprar")
                    }
                }
            }

            item {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp)
                ) {
                    Text(
                        "© 2025 Cristian\nTodos los derechos reservados.",
                        textAlign = TextAlign.Center,
                        fontSize = 12.sp
                    )
                    Image(
                        painter = painterResource(id = R.drawable.perrito),
                        contentDescription = "Logo",
                        modifier = Modifier
                            .height(80.dp)
                            .width(80.dp),
                        contentScale = ContentScale.Crop
                    )
                }
            }
        }
    }
}
