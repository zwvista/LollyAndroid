package com.zwstudio.lolly.models.wpp

import android.os.Parcelable
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize
import java.io.Serializable

data class MPatterns(
    var records: List<MPattern> = emptyList()
)

@Parcelize
data class MPattern(
    @Expose(serialize = false, deserialize = true)
    var id: Int = 0,
    var langid: Int = 0,
    var pattern: String = "",
    var tags: String = "",
    var title: String = "",
    var url: String = "",
) : Serializable, Parcelable

class MPatternVariation {
    var index = 0
    var variation = ""
}
