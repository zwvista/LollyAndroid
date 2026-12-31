package com.zwstudio.lolly.models.blogs

import com.google.gson.annotations.Expose
import java.io.Serializable

data class MLangBlogGPs(
    var records: List<MLangBlogGP> = emptyList()
)

data class MLangBlogGP(
    @Expose(serialize = false, deserialize = true)
    var id: Int = 0,
    var groupid: Int = 0,
    var postid: Int = 0,
    var groupname: String = "",
    var title: String = "",
    var url: String = ""
) : Serializable
