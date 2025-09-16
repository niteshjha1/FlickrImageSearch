package com.niteshkumarjha.flickrphotosearch.data.model

data class PhotoModel(
    val id: String,
    val secret: String,
    val server: String,
    val farm: Int
) {
    val imageUrl: String
        get() = "https://farm$farm.staticflickr.com/$server/${id}_$secret.jpg"
}