package com.zwstudio.lolly.restapi.blogs

import com.zwstudio.lolly.models.blogs.MUnitBlogPost
import com.zwstudio.lolly.models.blogs.MUnitBlogPosts
import io.reactivex.rxjava3.core.Single
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface RestUnitBlogPost {
    @GET("unitblogposts")
    fun getDataByTextbook(@Query("filter") vararg filters: String): Single<MUnitBlogPosts>

    @PUT("unitblogposts/{id}")
    fun update(@Path("id") id: Int, @Body item: MUnitBlogPost): Single<Int>

    @POST("unitblogposts")
    fun create(@Body item: MUnitBlogPost): Single<Int>
}
