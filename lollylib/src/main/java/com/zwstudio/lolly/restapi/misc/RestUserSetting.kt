package com.zwstudio.lolly.restapi.misc

import com.zwstudio.lolly.models.misc.MUserSettings
import io.reactivex.rxjava3.core.Single
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

// https://stackoverflow.com/questions/46892100/how-to-use-rxjava2-with-retrofit-in-android
interface RestUserSetting {
    @GET("usersettings")
    fun getDataByUser(@Query("filter") filter: String): Single<MUserSettings>

    @FormUrlEncoded
    @PUT("usersettings/{id}")
    fun updateValue1(@Path("id") id: Int, @Field("value1") v: String): Single<Int>

    @FormUrlEncoded
    @PUT("usersettings/{id}")
    fun updateValue2(@Path("id") id: Int, @Field("value2") v: String): Single<Int>

    @FormUrlEncoded
    @PUT("usersettings/{id}")
    fun updateValue3(@Path("id") id: Int, @Field("value3") v: String): Single<Int>

    @FormUrlEncoded
    @PUT("usersettings/{id}")
    fun updateValue4(@Path("id") id: Int, @Field("value4") v: String): Single<Int>
}
