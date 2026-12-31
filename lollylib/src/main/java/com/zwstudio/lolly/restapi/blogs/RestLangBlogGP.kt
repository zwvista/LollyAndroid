package com.zwstudio.lolly.restapi.blogs

import com.zwstudio.lolly.models.blogs.MLangBlogGP
import io.reactivex.rxjava3.core.Single
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface RestLangBlogGP {
    @POST("langbloggp")
    fun create(@Body item: MLangBlogGP): Single<Int>

    @PUT("langbloggp/{id}")
    fun update(@Path("id") id: Int, @Body item: MLangBlogGP): Single<Int>

    @DELETE("langbloggp/{id}")
    fun delete(@Path("id") id: Int): Single<Int>
}