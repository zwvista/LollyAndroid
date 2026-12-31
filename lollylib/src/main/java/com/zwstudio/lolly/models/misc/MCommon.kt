package com.zwstudio.lolly.models.misc

import com.google.gson.annotations.SerializedName
import java.io.Serializable

class MSelectItem(val value: Int, val label: String) : Serializable

data class MSPResult(
    var new_id: String? = null,
    var result: String = "",
) : Serializable
