package com.zwstudio.lolly.models.misc

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class MUSMappings(
    var records: List<MUSMapping> = emptyList()
)

data class MUSMapping(
    @Expose(serialize = false, deserialize = true)
    var id: Int = 0,
    var name: String = "",
    var kind: Int = 0,
    var entityid: Int = 0,
    var valueid: Int = 0,
    var level: Int = 0,
) : Serializable {
    companion object Companion {

        const val name_uslang = "uslang"

        const val name_ustextbook = "ustextbook"
        const val name_usdictreference = "usdictreference"
        const val name_usdictnote = "usdictnote"
        const val name_usdicttranslation = "usdicttranslation"
        const val NAME_USVOICE = "usandroidvoice"

        const val name_usunitfrom = "usunitfrom"
        const val name_uspartfrom = "uspartfrom"
        const val name_usunitto = "usunitto"
        const val name_uspartto = "uspartto"
    }
}

