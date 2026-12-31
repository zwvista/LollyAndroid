package com.zwstudio.lolly.models.wpp

import android.os.Parcelable
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.zwstudio.lolly.models.misc.MTextbook
import kotlinx.parcelize.IgnoredOnParcel
import kotlinx.parcelize.Parcelize
import java.io.Serializable

data class MUnitPhrases(
    var records: List<MUnitPhrase> = emptyList()
)

@Parcelize
data class MUnitPhrase(
    @Expose(serialize = false, deserialize = true)
    var id: Int = 0,
    var langid: Int = 0,
    var textbookid: Int = 0,
    var textbookname: String = "",
    var unit: Int = 0,
    var part: Int = 0,
    var seqnum: Int = 0,
    var phraseid: Int = 0,
    var phrase: String = "",
    var translation: String = "",
) : Serializable, Parcelable {
    @IgnoredOnParcel
    @Transient var isChecked = false
    @IgnoredOnParcel
    @Transient lateinit var textbook: MTextbook
    val unitstr: String
        get() = textbook.unitstr(unit)
    val partstr: String
        get() = textbook.partstr(part)
    val unitpartseqnum: String
        get() = "$unitstr\n$partstr\n$seqnum"

    var unitIndex: Int
        get() = textbook.lstUnits.indexOfFirst { it.value == unit }
        set(value) { unit = textbook.lstUnits[value].value }
    var partIndex: Int
        get() = textbook.lstParts.indexOfFirst { it.value == part }
        set(value) { part = textbook.lstParts[value].value }
}
