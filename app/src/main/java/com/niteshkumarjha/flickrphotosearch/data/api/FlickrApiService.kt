package com.niteshkumarjha.flickrphotosearch.data.api

import com.niteshkumarjha.flickrphotosearch.BuildConfig
import com.niteshkumarjha.flickrphotosearch.data.model.FlickrResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

interface FlickrApiService {

    @GET("rest/")
    suspend fun searchPhotos(
        @Query("method") method: String = "flickr.photos.search",
        @Query("api_key") apiKey: String = BuildConfig.FLICKR_API_KEY,
        @Query("format") format: String = "json",
        @Query("nojsoncallback") noJsonCallback: Int = 1,
        @Query("safe_search") safeSearch: Int = 1,
        @Query("text") text: String
    ): FlickrResponse
}

object RetrofitInstance {

    private val retrofit by lazy {
        Retrofit.Builder().baseUrl("https://api.flickr.com/services/rest/")
            .addConverterFactory(GsonConverterFactory.create()).build()
    }

    val api: FlickrApiService by lazy {
        retrofit.create(FlickrApiService::class.java)
    }
}
