package com.zwstudio.lolly.models.blogs

import com.google.gson.annotations.Expose
import java.io.Serializable

data class MLangBlogPostContents(
    var records: List<MLangBlogPostContent> = emptyList()
)

data class MLangBlogPostContent(
    @Expose(serialize = false, deserialize = true)
    var id: Int = 0,
    var title: String = "",
    var content: String = ""
) : Serializable
