package com.zwstudio.lolly.restapi.blogs

import com.zwstudio.lolly.models.blogs.MLangBlogGroup
import com.zwstudio.lolly.models.blogs.MLangBlogGroups
import com.zwstudio.lolly.models.blogs.MLangBlogGPs
import retrofit2.http.*

interface RestLangBlogGroup {
    @GET("langbloggroups")
    suspend fun getDataByLang(@Query("filter") filter: String, @Query("order") order: String): MLangBlogGroups

    @GET("vlangbloggp?order=groupname")
    suspend fun getDataByLangPost(@Query("filter") vararg filters: String): MLangBlogGPs

    @POST("langbloggroups")
    suspend fun create(@Body item: MLangBlogGroup): Int

    @PUT("langbloggroups/{id}")
    suspend fun update(@Path("id") id: Int, @Body item: MLangBlogGroup): Int

    @DELETE("langbloggroups/{id}")
    suspend fun delete(@Path("id") id: Int): Int
}