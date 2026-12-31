package com.zwstudio.lolly.models.wpp

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class MPatternWebPages(
    var records: List<MPatternWebPage> = emptyList()
)

data class MPatternWebPage(
    @Expose(serialize = false, deserialize = true)
    var id: Int = 0,
    var patternid: Int = 0,
    var langid: Int = 0,
    var pattern: String = "",
    var webpageid: Int = 0,
    var seqnum: Int = 0,
    var title: String = "",
    var url: String = "",
) : Serializable
