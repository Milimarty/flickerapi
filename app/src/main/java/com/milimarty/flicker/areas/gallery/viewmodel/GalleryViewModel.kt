package com.milimarty.flicker.areas.gallery.viewmodel

import androidx.hilt.lifecycle.ViewModelInject
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.switchMap
import com.milimarty.flicker.areas.gallery.repo.GalleryRepository
import com.milimarty.flicker.utils.Constants
import com.milimarty.flicker.utils.Constants.DEFAULT_SEARCH_TEXT

class GalleryViewModel @ViewModelInject constructor(private val repository: GalleryRepository) :
    ViewModel() {

    private val searchTextLiveData = MutableLiveData(Constants.DEFAULT_SEARCH_TEXT)
    val photoList = searchTextLiveData.switchMap {
        repository.searchPhoto(it)
    }

    fun searchPhotos(searchText:String) {
        searchTextLiveData.value = searchText
    }

}