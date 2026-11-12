package com.github.primechord.api.endpoint.project

import kotlinx.serialization.Serializable

@Serializable
data class ProjectResponse(
    val copyright: String,
    val data: Data,
    val error: Int,
    val hash: String,
    val udate: String
) {
    @Serializable
    data class Data(
        val items: List<Item>,
    ) {
        @Serializable
        data class Item(
            val items: List<Item>,
        ) {
            @Serializable
            data class Item(
                val className: String,
            )
        }
    }
}
