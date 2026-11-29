package com.example.studying.presentation.appdetails

import com.example.studying.R
import com.example.studying.domain.AppDetails

data class AppDetailsState(
    val details: AppDetails = AppDetails(
        "https://fastly.picsum.photos/id/237/200/200.jpg?hmac=zHUGikXUDyLCCmvyww1izLK3R3k8oRYBRiTizZEdyfI",
        "Calc",
        "QuickSoft Inc.",
        "Smart calculator",
        "Tools"
    ),
    val loading: Boolean = false
)