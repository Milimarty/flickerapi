package com.milimarty.flicker.utils

object Utils {

    fun dpToPx(recourseID: Int): Float {
        return (Constants._contextG.resources.getDimension(recourseID) / Constants._contextG.resources.displayMetrics.density)
    }
}