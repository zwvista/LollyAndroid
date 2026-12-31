package com.zwstudio.lolly.models.wpp

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class MWordsFami(
    var records: List<MWordFami> = emptyList()
)

data class MWordFami(
    @Expose(serialize = false, deserialize = true)
    var id: Int = 0,
    var userid: String = "",
    var wordid: Int = 0,
    var correct: Int = 0,
    var total: Int = 0,
) : Serializable
