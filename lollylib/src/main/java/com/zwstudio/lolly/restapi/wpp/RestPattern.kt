package com.zwstudio.lolly.restapi.wpp

import com.zwstudio.lolly.models.wpp.MPattern
import com.zwstudio.lolly.models.wpp.MPatterns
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
    suspend fun getDataByLang(@Query("filter") filter: String): MPatterns

    @GET("patterns")
    suspend fun getDataById(@Query("filter") filter: String): MPatterns

    @FormUrlEncoded
    @PUT("patterns/{id}")
    suspend fun updateNote(@Path("id") id: Int, @Field("note") note: String): Int

    @PUT("patterns/{id}")
    suspend fun update(@Path("id") id: Int, @Body item: MPattern): Int

    @POST("patterns")
    suspend fun create(@Body item: MPattern): Int

    @DELETE("patterns/{id}")
    suspend fun delete(@Path("id") id: Int): Int
}
