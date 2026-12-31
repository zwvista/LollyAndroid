package com.zwstudio.lolly.models.wpp

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class MLangPhrases(
    var records: List<MLangPhrase> = emptyList()
)

data class MLangPhrase(
    @Expose(serialize = false, deserialize = true)
    var id: Int = 0,
    var langid: Int = 0,
    var phrase: String = "",
    var translation: String = "",
) : Serializable
