package com.zwstudio.lolly.models.misc

import android.os.Parcelable
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize
import java.io.Serializable

data class MOnlineTextbooks(
    var records: List<MOnlineTextbook> = emptyList()
)

@Parcelize
class MOnlineTextbook(
    @Expose(serialize = false, deserialize = true)
    var id: Int = 0,
    var langid: Int = 0,
    var textbookid: Int = 0,
    var textbookname: String = "",
    var unit: Int = 0,
    var title: String = "",
    var url: String = "",
) : Serializable, Parcelable
