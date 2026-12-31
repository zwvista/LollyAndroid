package com.zwstudio.lolly.restapi.blogs

import com.zwstudio.lolly.models.blogs.MLangBlogGPs
import com.zwstudio.lolly.models.blogs.MLangBlogGroup
import com.zwstudio.lolly.models.blogs.MLangBlogGroups
import io.reactivex.rxjava3.core.Single
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface RestLangBlogGroup {
    @GET("langbloggroups")
    fun getDataByLang(@Query("filter") filter: String, @Query("order") order: String): Single<MLangBlogGroups>

    @GET("vlangbloggp?order=groupname")
    fun getDataByLangPost(@Query("filter") vararg filters: String): Single<MLangBlogGPs>

    @POST("langbloggroups")
    fun create(@Body item: MLangBlogGroup): Single<Int>

    @PUT("langbloggroups/{id}")
    fun update(@Path("id") id: Int, @Body item: MLangBlogGroup): Single<Int>

    @DELETE("langbloggroups/{id}")
    fun delete(@Path("id") id: Int): Single<Int>
}