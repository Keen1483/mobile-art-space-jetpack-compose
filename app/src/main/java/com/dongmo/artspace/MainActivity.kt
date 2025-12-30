package com.dongmo.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dongmo.artspace.ui.theme.ArtSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ArtSpaceLayout(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArtSpacePreview() {
    ArtSpaceTheme {
        ArtSpaceLayout()
    }
}

@Composable
fun ArtSpaceLayout(modifier: Modifier = Modifier) {
    var currentImageId by remember {
        mutableIntStateOf(R.drawable.dice_1)
    }
    val currentImageResource = painterResource(currentImageId)

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
            .padding( horizontal = 10.dp, vertical = 10.dp)
    ) {
        Image(
            painter = currentImageResource,
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.6f)
        )
        Column (
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.4f)
                .padding(vertical = 20.dp)
        ) {
            Text(
                text = "Artwork Title"
            )
            Text(
                text = "Artwork Artist year"
            )
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.4f)
        ) {
            Button(
                onClick = {
                    currentImageId = previousButton(currentImageId)
                },
                enabled = currentImageId != R.drawable.dice_1,
                modifier = Modifier
                    .padding(end = 5.dp)
                    .width(108.dp)
            ) {
                Text(text = "Previous")
            }

            Button(
                onClick = {
                    currentImageId = nextButton(currentImageId)
                },
                enabled = currentImageId != R.drawable.dice_6,
                modifier = Modifier
                    .padding(start = 5.dp)
                    .width(108.dp)
            ) {
                Text(text = "Next")
            }
        }
    }
}

private fun previousButton(currentImageId: Int): Int {
    return when (currentImageId) {
        R.drawable.dice_6 -> R.drawable.dice_5
        R.drawable.dice_5 -> R.drawable.dice_4
        R.drawable.dice_4 -> R.drawable.dice_3
        R.drawable.dice_3 -> R.drawable.dice_2
        else -> R.drawable.dice_1
    }
}

private fun nextButton(currentImageId: Int): Int {
    return when (currentImageId) {
        R.drawable.dice_1 -> R.drawable.dice_2
        R.drawable.dice_2 -> R.drawable.dice_3
        R.drawable.dice_3 -> R.drawable.dice_4
        else -> R.drawable.dice_6
    }
}
