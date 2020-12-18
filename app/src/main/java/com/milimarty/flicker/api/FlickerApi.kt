package com.milimarty.flicker.api

import android.graphics.pdf.PdfDocument
import com.milimarty.flicker.BuildConfig
import com.milimarty.flicker.areas.gallery.model.GalleryItemModels
import com.milimarty.flicker.utils.Constants.PARE_PAGE
import retrofit2.http.GET
import retrofit2.http.Query

interface FlickerApi {
    companion object {
        /**
         * ENUM FOR METHODS
         */
        enum class Methods(val method: String) {
            SEARCH_PHOTOS("flickr.photos.search"),
            GET_PHOTO("flickr.photos.getInfo")
        }

        const val FLICKER_API_KEY: String = BuildConfig.FILICKER_API_KEY


    }


    @GET("")
    suspend fun searchPhotos(
        @Query("method") method: String = Methods.SEARCH_PHOTOS.method,
        @Query("page") page:Int,
        @Query("text") searchText:String,
        @Query("api_key") apiKey: String = FLICKER_API_KEY,
        @Query("format") responseFormat: String = "json",
        @Query("per_page") perPage: Int = PARE_PAGE
    ):GalleryItemModels



}