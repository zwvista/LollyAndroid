package com.zwstudio.lolly.models.misc

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class MLanguages(
    var records: List<MLanguage> = emptyList()
)

data class MLanguage(
    @Expose(serialize = false, deserialize = true)
    var id: Int = 0,
    @SerializedName("name")
    var langname: String = "",
) : Serializable
