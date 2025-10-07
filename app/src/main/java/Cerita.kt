package com.example.nusakids

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Cerita(
    val id: Int,
    val judul: String,
    val asal: String,
    val gambarCover: Int,
    val gambarBanner: Int,
    val kontenGambar: List<Int>
) : Parcelable