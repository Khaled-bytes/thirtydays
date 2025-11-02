package com.example.thirtydays.data

import androidx.annotation.StringRes


data class Tip(
    @StringRes val dayRes: Int,
    @StringRes val titleRes: Int,
    @StringRes val descriptionRes: Int,
    val colorIndex: Int
)