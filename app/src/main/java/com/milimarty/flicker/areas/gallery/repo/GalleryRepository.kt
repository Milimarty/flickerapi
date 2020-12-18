package com.milimarty.flicker.areas.gallery.repo

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.liveData
import com.milimarty.flicker.api.FlickerApi
import com.milimarty.flicker.utils.Constants
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GalleryRepository @Inject constructor(private val flickerApi: FlickerApi) {


    fun searchPhoto(searchText:String) =
        Pager(
            config =  PagingConfig(
                pageSize = Constants.PARE_PAGE,
                maxSize = 80,
                enablePlaceholders = false
            ),
            pagingSourceFactory = {
                GalleryPagingSource(flickerApi , searchText)
            }
        ).liveData

}