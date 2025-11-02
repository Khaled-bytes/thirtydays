package com.example.thirtydays.data

import com.example.thirtydays.R

object TipsRepository {
    val tips = (0..29).map { index ->
        Tip(
            dayRes = R.string::class.java.getField("day${index + 1}").getInt(null),
            titleRes = R.string::class.java.getField("title${index + 1}").getInt(null),
            descriptionRes = R.string::class.java.getField("desc${index + 1}").getInt(null),
            colorIndex = index
        )
    }
}
