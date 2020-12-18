package com.milimarty.flicker.areas.gallery.model

import android.icu.text.CaseMap
import android.os.Parcelable
import kotlinx.android.parcel.Parcelize

@Parcelize
data class GalleryItemModels(
    val page: String,
    val total: String,
    val photo: List<Photo>,
    val status:String
) : Parcelable {
    data class Photo(
        val id:String,
        val secret:String,
        val title: String,
        val farmId:Int,
        val serverId:Long
    )
    {
        val photoUrl = "https://farm${farmId}.staticflickr.com/${serverId}/${id}_${secret}.jpg"
    }

}