package com.zwstudio.lolly.restapi.wpp

import com.zwstudio.lolly.models.wpp.MPattern
import com.zwstudio.lolly.models.wpp.MPatterns
import io.reactivex.rxjava3.core.Single
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface RestPattern {
    @GET("patterns?order=pattern")
    fun getDataByLang(@Query("filter") filter: String): Single<MPatterns>

    @GET("patterns")
    fun getDataById(@Query("filter") filter: String): Single<MPatterns>

    @FormUrlEncoded
    @PUT("patterns/{id}")
    fun updateNote(@Path("id") id: Int, @Field("note") note: String): Single<Int>

    @PUT("patterns/{id}")
    fun update(@Path("id") id: Int, @Body item: MPattern): Single<Int>

    @POST("patterns")
    fun create(@Body item: MPattern): Single<Int>

    @DELETE("patterns/{id}")
    fun delete(@Path("id") id: Int): Single<Int>
}
