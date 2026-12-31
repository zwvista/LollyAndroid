package com.zwstudio.lolly.models.blogs

import com.google.gson.annotations.Expose
import java.io.Serializable

class MUnitBlogPosts(
    var records: List<MUnitBlogPost> = emptyList()
)

data class MUnitBlogPost(
    @Expose(serialize = false, deserialize = true)
    var id: Int = 0,
    var textbookid: Int = 0,
    var unit: Int = 0,
    var content: String = "",
) : Serializable
