package com.github.primechord.api.steps.project

import com.github.primechord.api.endpoint.project.ProjectEndpoint
import com.github.primechord.api.endpoint.project.ProjectResponse
import com.github.primechord.api.retrofit.RetrofitServiceFactory
import kotlinx.coroutines.delay
import retrofit2.Response
import kotlin.time.Duration

class ProjectClient {
    suspend fun getProject(projectHash: String, delay: Duration): Response<ProjectResponse> {
        delay(delay)
        return RetrofitServiceFactory.createService(ProjectEndpoint::class.java)
            .getProject(projectHash)
    }
}
