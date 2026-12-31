package com.zwstudio.lolly.models.misc

// Generated 2014-10-4 23:22:52 by Hibernate Tools 4.3.1

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class MTextbooks(
    var records: List<MTextbook> = emptyList()
)

data class MTextbook(
    @Expose(serialize = false, deserialize = true)
    var id: Int = 0,
    var langid: Int = 0,
    @SerializedName("name")
    var textbookname: String = "",
    var units: String = "",
    var parts: String = "",
    var isonline: Boolean = false,
) : Serializable {
    var lstUnits = listOf<MSelectItem>()
    fun unitstr(unit: Int) = lstUnits.first { it.value == unit }.label
    var lstParts = listOf<MSelectItem>()
    fun partstr(part: Int) = lstParts.first { it.value == part }.label
}
