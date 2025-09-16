package com.niteshkumarjha.flickrphotosearch

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.niteshkumarjha.flickrphotosearch.data.api.RetrofitInstance
import com.niteshkumarjha.flickrphotosearch.ui.theme.FlickrPhotoSearchTheme
import com.niteshkumarjha.flickrphotosearch.viewmodel.SearchViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val viewModel: SearchViewModel = viewModel()
            FlickrPhotoSearchTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PhotoScreen(
                        modifier = Modifier.padding(innerPadding),
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}

@Composable
fun PhotoScreen(modifier: Modifier = Modifier, viewModel: SearchViewModel) {
    val photos by viewModel.photos.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.searchPhotos("Paris")
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when {
            isLoading -> {
                CircularProgressIndicator()
            }
            photos.isEmpty() -> {
                Text("No photos found")
            }
            else -> {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3), // 3 items per row
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(photos) { photo ->
                        AsyncImage(
                            model = photo.imageUrl,
                            contentDescription = photo.id,
                            modifier = Modifier
                                .aspectRatio(1f) // keeps items square
                                .clip(RoundedCornerShape(8.dp))
                        )
                    }
                }

            }
        }
    }
}

@Composable
fun PhotoTest() {
    LaunchedEffect(Unit) {
        try {
            val response = RetrofitInstance.api.searchPhotos(text = "Heidelberg")
            val photosList = response.photos.photo
            photosList.forEach { photo ->
                Log.d("API_TEST", photo.imageUrl)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
