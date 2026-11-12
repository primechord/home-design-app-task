package com.github.primechord.api.endpoint.project

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface ProjectEndpoint {

    @GET("public/projects/{projectHash}/document")
    suspend fun getProject(
        @Path("projectHash") projectHash: String,
    ): Response<ProjectResponse>
}
