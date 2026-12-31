package com.zwstudio.lolly.models.misc

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class MUserSettings(
    var records: List<MUserSetting> = emptyList()
)

data class MUserSetting(
    @Expose(serialize = false, deserialize = true)
    var id: Int = 0,
    var userid: String = "",
    var kind: Int = 0,
    var entityid: Int = 0,
    var value1: String? = null,
    var value2: String? = null,
    var value3: String? = null,
    var value4: String? = null,
) : Serializable

class MUserSettingInfo(var usersettingid: Int = 0, var valueid: Int = 0)
