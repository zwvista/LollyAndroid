package com.zwstudio.lolly.models.blogs

import android.os.Parcelable
import com.google.gson.annotations.Expose
import kotlinx.parcelize.IgnoredOnParcel
import kotlinx.parcelize.Parcelize
import java.io.Serializable

data class MLangBlogPosts(
    var records: List<MLangBlogPost> = emptyList()
)

@Parcelize
data class MLangBlogPost(
    @Expose(serialize = false, deserialize = true)
    var id: Int = 0,
    var langid: Int = 0,
    var title: String = "",
    var url: String = ""
) : Serializable, Parcelable {
    @IgnoredOnParcel
    @Transient var gpid = 0
}
