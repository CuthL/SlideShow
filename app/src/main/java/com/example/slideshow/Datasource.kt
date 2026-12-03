package com.example.slideshow

object Datasource {
    fun loadTeams() = listOf(
        TeamSlide(R.drawable.image1, "Amazon"),
        TeamSlide(R.drawable.image2, "CSI"),
        TeamSlide(R.drawable.image3, "Instagram"),
        TeamSlide(R.drawable.image4, "Youtube"),
        TeamSlide(R.drawable.image5, "College Football")
    )
}