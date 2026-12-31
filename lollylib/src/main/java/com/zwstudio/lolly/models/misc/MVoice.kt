package com.zwstudio.lolly.models.misc

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class MVoices(
    var records: List<MVoice> = emptyList()
)

data class MVoice(
    @Expose(serialize = false, deserialize = true)
    var id: Int = 0,
    var langid: Int = 0,
    var voicetypeid: Int = 0,
    var voicelang: String = "",
    var voicename: String = "",
) : Serializable
