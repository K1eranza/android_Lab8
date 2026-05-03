package com.zubber.android_lab8.model
import  androidx.annotation.DrawableRes
import  androidx.annotation.StringRes


data class Anime (
    @StringRes val titleResourceId: Int,
    @StringRes val descriptionResourceId: Int,
    @DrawableRes val imageResourceId: Int,
)
