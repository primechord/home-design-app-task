package com.github.primechord.api.steps.project

import com.github.primechord.api.endpoint.project.ProjectResponse
import kotlinx.coroutines.runBlocking
import org.junit.jupiter.api.Assertions.assertEquals
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds

object ProjectApiAssertions {
    private fun findNonRoomItems(projectHash: String, delay: Duration): List<ProjectResponse.Data.Item.Item> {
        val project = runBlocking {
            ProjectClient().getProject(projectHash = projectHash, delay = delay).body() ?: error("Can't parse project")
        }
        val items = project.data
            .items.first()
            .items.filterNot { it.className == "Room" }
        return items
    }

    fun assertNonRoomItemsCount(projectHash: String, expectedCount: Int, delay: Duration = 0.seconds) {
        val nonRoomItems = findNonRoomItems(projectHash, delay)
        assertEquals(expectedCount, nonRoomItems.size, "Expected collection size")
    }
}
