// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.threads

import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ThreadStreamQueryParamsTest {

    @Test
    fun create() {
        ThreadStreamQueryParams.builder()
            .projectId("my_entity/my_project")
            .filter(
                ThreadStreamQueryParams.Filter.builder()
                    .afterDatetime(OffsetDateTime.parse("2024-01-01T00:00:00Z"))
                    .beforeDatetime(OffsetDateTime.parse("2024-12-31T23:59:59Z"))
                    .threadIds(listOf("thread_1", "thread_2", "my_thread_id"))
                    .build()
            )
            .limit(0L)
            .offset(0L)
            .addSortBy(
                ThreadStreamQueryParams.SortBy.builder()
                    .direction(ThreadStreamQueryParams.SortBy.Direction.DESC)
                    .field("last_updated")
                    .build()
            )
            .build()
    }

    @Test
    fun body() {
        val params =
            ThreadStreamQueryParams.builder()
                .projectId("my_entity/my_project")
                .filter(
                    ThreadStreamQueryParams.Filter.builder()
                        .afterDatetime(OffsetDateTime.parse("2024-01-01T00:00:00Z"))
                        .beforeDatetime(OffsetDateTime.parse("2024-12-31T23:59:59Z"))
                        .threadIds(listOf("thread_1", "thread_2", "my_thread_id"))
                        .build()
                )
                .limit(0L)
                .offset(0L)
                .addSortBy(
                    ThreadStreamQueryParams.SortBy.builder()
                        .direction(ThreadStreamQueryParams.SortBy.Direction.DESC)
                        .field("last_updated")
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.projectId()).isEqualTo("my_entity/my_project")
        assertThat(body.filter())
            .contains(
                ThreadStreamQueryParams.Filter.builder()
                    .afterDatetime(OffsetDateTime.parse("2024-01-01T00:00:00Z"))
                    .beforeDatetime(OffsetDateTime.parse("2024-12-31T23:59:59Z"))
                    .threadIds(listOf("thread_1", "thread_2", "my_thread_id"))
                    .build()
            )
        assertThat(body.limit()).contains(0L)
        assertThat(body.offset()).contains(0L)
        assertThat(body.sortBy().getOrNull())
            .containsExactly(
                ThreadStreamQueryParams.SortBy.builder()
                    .direction(ThreadStreamQueryParams.SortBy.Direction.DESC)
                    .field("last_updated")
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = ThreadStreamQueryParams.builder().projectId("my_entity/my_project").build()

        val body = params._body()

        assertThat(body.projectId()).isEqualTo("my_entity/my_project")
    }
}
