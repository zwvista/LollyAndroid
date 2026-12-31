package com.zwstudio.lolly.models.blogs

import android.os.Parcelable
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.IgnoredOnParcel
import kotlinx.parcelize.Parcelize
import java.io.Serializable

data class MLangBlogGroups(
    var records: List<MLangBlogGroup> = emptyList()
)

@Parcelize
data class MLangBlogGroup(
    @Expose(serialize = false, deserialize = true)
    var id: Int = 0,
    var langid: Int = 0,
    @SerializedName("name")
    var groupname: String = ""
) : Serializable, Parcelable {
    @IgnoredOnParcel
    @Transient var gpid = 0
}
