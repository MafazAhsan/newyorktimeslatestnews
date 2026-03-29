package com.example.newyorktimeslatestnews.data.entity


import com.google.gson.annotations.SerializedName

data class NewsResponse(
    @SerializedName("status")
    val status: String,

    @SerializedName("copyright")
    val copyright: String,

    @SerializedName("section")
    val section: String,

    @SerializedName("last_updated")
    val lastUpdated: String,

    @SerializedName("num_results")
    val numResults: Int,

    @SerializedName("results")
    val results: List<Article>
)

data class Article(
    @SerializedName("section")
    val section: String,

    @SerializedName("subsection")
    val subsection: String,

    @SerializedName("title")
    val title: String,

    @SerializedName("multimedia")
    val multimedia: List<Multimedia>?
)

data class Multimedia(
    @SerializedName("url")
    val url: String
)
