package com.example.slideshow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.slideshow.ui.theme.SlideShowTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                SlideshowApp()
            }
        }
    }
}

@Composable
fun SlideshowApp() {
    val teams = remember { Datasource.loadTeams() }
    var currentIndex by rememberSaveable { mutableIntStateOf(0) }
    var imageNumber by rememberSaveable { mutableStateOf("") }
    var showError by rememberSaveable { mutableStateOf(false) }
    val team = teams[currentIndex]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Slideshow", style = MaterialTheme.typography.headlineMedium)

        Spacer(Modifier.height(20.dp))

        Image(
            painter = painterResource(team.imageResourceId),
            contentDescription = team.caption,
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
        )

        Spacer(Modifier.height(12.dp))

        Text(team.caption, style = MaterialTheme.typography.headlineSmall)
        Text("Image ${currentIndex + 1} of ${teams.size}")

        Spacer(Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = {
                    currentIndex = (currentIndex - 1 + teams.size) % teams.size
                    showError = false
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Back")
            }

            Button(
                onClick = {
                    currentIndex = (currentIndex + 1) % teams.size
                    showError = false
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Next")
            }
        }

        Spacer(Modifier.height(20.dp))

        OutlinedTextField(
            value = imageNumber,
            onValueChange = {
                imageNumber = it.filter(Char::isDigit)
                showError = false
            },
            label = { Text("Image number (1-${teams.size})") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true
        )

        Spacer(Modifier.height(8.dp))

        Button(
            onClick = {
                val requestedIndex = imageNumber.toIntOrNull()?.minus(1)
                if (requestedIndex != null && requestedIndex in teams.indices) {
                    currentIndex = requestedIndex
                    imageNumber = ""
                    showError = false
                } else {
                    showError = true
                }
            },
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Go to image")
        }

        if (showError) {
            Text(
                "Enter a number from 1 to ${teams.size}.",
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}

data class TeamSlide(
    val imageResourceId: Int,
    val caption: String
)