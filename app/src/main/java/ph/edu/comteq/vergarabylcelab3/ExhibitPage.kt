package ph.edu.comteq.vergarabylcelab3

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.google.gson.Gson
import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.ui.graphics.Color.Companion.White

class ExhibitPage : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val Image = intent.getStringExtra("ARTWORK_image") ?: ""

            val artwork = Artwork(
                title = "Mona Lisa",  //the val artworkimage galing sa last activity
                years = "c. 1503-19",
                bornAt = "Florence, Italy",
                comment = "The best known, the most visited, " +
                        "the most written about, the most sung about, " +
                        "the most parodied work of art in the world",
                image = Image
            )
            ArtistExhibitScreen(artwork, modifier = Modifier)
        }
    }
}

fun loadArtworksFromJson(context: Context): List<Artwork> {
    val jsonString = context.assets.open("Cover/artwork.json").bufferedReader().use { it.readText() }
    return Gson().fromJson(jsonString, Array<Artwork>::class.java).toList()
}

@Composable
fun ArtistExhibitScreen(artwork: Artwork, modifier: Modifier = Modifier) {
    Column(modifier = Modifier
        .padding(16.dp)
        .fillMaxSize()
        .background(Color.Black),
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {

        Column(modifier = Modifier
            .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Image na ni select
            Image(
                painter = rememberAsyncImagePainter(artwork.image),
                contentDescription = null,
                modifier = Modifier
                    .height(450.dp)
                    .width(280.dp)
                    .clip(RoundedCornerShape(topStart = 200.dp, topEnd = 200.dp)),
                contentScale = ContentScale.Crop
            )
            Row(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()
                    .background(Color(0xFFEEDC82),)

            ){
                Column (modifier = Modifier.padding(16.dp)
                    .fillMaxWidth()
                    .background(Color(0xFFEEDC82),)
                ){
                    Text(
                        text = artwork.title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.Gray,
                        fontWeight = FontWeight.Bold
                    )
                    Text(text = "Born: ${artwork.bornAt}")
                }

            }
        }
        Row {
            Image(
            painter = painterResource(R.drawable.quote),
            contentDescription = null,
            modifier = Modifier
                .size(80.dp),
            contentScale = ContentScale.Crop
        )
            Text(modifier = Modifier
                .width(200.dp),
                text = artwork.comment,
                color = Color.White
            )
        }

        }
    }



