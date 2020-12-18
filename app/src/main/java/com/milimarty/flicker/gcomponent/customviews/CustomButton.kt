package com.milimarty.flicker.gcomponent.customviews

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatButton
import androidx.appcompat.widget.AppCompatEditText
import androidx.appcompat.widget.AppCompatTextView
import androidx.core.content.ContextCompat
import com.milimarty.flicker.R
import com.milimarty.flicker.utils.Constants.customFont
import com.milimarty.flicker.utils.Utils


class CustomButton : AppCompatButton {


    constructor(context: Context?, attrs: AttributeSet?, defStyle: Int) : super(
        context!!, attrs, defStyle
    ) {
        init()
    }

    constructor(context: Context?, attrs: AttributeSet?) : super(
        context!!, attrs
    ) {
        init()
    }

    constructor(context: Context?) : super(context!!) {
        init()
    }

    @SuppressLint("ResourceAsColor")
    private fun init() {
        /**
         * setBackgroundColor
         */
        background = ContextCompat.getDrawable(context, R.drawable.selector_button)

        /**
         * Set Text Color
         */
        setTextColor(Color.WHITE)
        /**
         * set text Size
         */
        textSize = Utils.dpToPx(R.dimen.buttons)


        if (!isInEditMode) {
            typeface = Typeface.createFromAsset(context.assets, customFont)
        }
    }
}