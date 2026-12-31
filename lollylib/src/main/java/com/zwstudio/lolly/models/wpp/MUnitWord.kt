package com.zwstudio.lolly.models.wpp

import android.os.Parcelable
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.zwstudio.lolly.models.misc.MTextbook
import kotlinx.parcelize.IgnoredOnParcel
import kotlinx.parcelize.Parcelize
import java.io.Serializable
import kotlin.math.floor

data class MUnitWords(
    var records: List<MUnitWord> = emptyList()
)

@Parcelize
data class MUnitWord(
    @Expose(serialize = false, deserialize = true)
    var id: Int = 0,
    var langid: Int = 0,
    var textbookid: Int = 0,
    var textbookname: String = "",
    var unit: Int = 0,
    var part: Int = 0,
    var seqnum: Int = 0,
    var word: String = "",
    var note: String = "",
    var wordid: Int = 0,
    var famiid: Int = 0,
    var correct: Int = 0,
    var total: Int = 0,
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
    val wordnote: String
        get() = "$word($note)"
    val accuracy: String
        get() = if (total == 0) "N/A" else "${floor(correct.toDouble() / total.toDouble() * 1000) / 10}%"

    var unitIndex: Int
        get() = textbook.lstUnits.indexOfFirst { it.value == unit }
        set(value) { unit = textbook.lstUnits[value].value }
    var partIndex: Int
        get() = textbook.lstParts.indexOfFirst { it.value == part }
        set(value) { part = textbook.lstParts[value].value }
}
