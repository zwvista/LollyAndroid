package com.zwstudio.lolly.restapi.blogs

import com.zwstudio.lolly.models.blogs.MLangBlogGPs
import com.zwstudio.lolly.models.blogs.MLangBlogPost
import com.zwstudio.lolly.models.blogs.MLangBlogPosts
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface RestLangBlogPost {
    @GET("langblogposts")
    suspend fun getDataByLang(@Query("filter") filter: String): MLangBlogPosts

    @GET("vlangbloggp?order=title")
    suspend fun getDataByLangGroup(@Query("filter") vararg filters: String): MLangBlogGPs

    @PUT("langblogposts/{id}")
    suspend fun update(@Path("id") id: Int, @Body item: MLangBlogPost): Int

    @POST("langblogposts")
    suspend fun create(@Body item: MLangBlogPost): Int

    @DELETE("langblogposts/{id}")
    suspend fun delete(@Path("id") id: Int): Int
}
