package com.zwstudio.lolly.models.misc

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class MUsers(
    var records: List<MUser> = emptyList()
)

data class MUser(
    @Expose(serialize = false, deserialize = true)
    var id: Int = 0,
    var userid: String = "",
    var username: String = "",
    var password: String = "",
) : Serializable
