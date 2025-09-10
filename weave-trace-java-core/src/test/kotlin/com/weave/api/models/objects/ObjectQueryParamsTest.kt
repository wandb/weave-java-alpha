// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.objects

import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ObjectQueryParamsTest {

    @Test
    fun create() {
        ObjectQueryParams.builder()
            .projectId("user/project")
            .filter(
                ObjectQueryParams.Filter.builder()
                    .addBaseObjectClass("Model")
                    .isOp(true)
                    .latestOnly(true)
                    .addLeafObjectClass("Model")
                    .addObjectId("my_favorite_model")
                    .build()
            )
            .includeStorageSize(true)
            .limit(100L)
            .metadataOnly(true)
            .offset(0L)
            .addSortBy(
                ObjectQueryParams.SortBy.builder()
                    .direction(ObjectQueryParams.SortBy.Direction.DESC)
                    .field("created_at")
                    .build()
            )
            .build()
    }

    @Test
    fun body() {
        val params =
            ObjectQueryParams.builder()
                .projectId("user/project")
                .filter(
                    ObjectQueryParams.Filter.builder()
                        .addBaseObjectClass("Model")
                        .isOp(true)
                        .latestOnly(true)
                        .addLeafObjectClass("Model")
                        .addObjectId("my_favorite_model")
                        .build()
                )
                .includeStorageSize(true)
                .limit(100L)
                .metadataOnly(true)
                .offset(0L)
                .addSortBy(
                    ObjectQueryParams.SortBy.builder()
                        .direction(ObjectQueryParams.SortBy.Direction.DESC)
                        .field("created_at")
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.projectId()).isEqualTo("user/project")
        assertThat(body.filter())
            .contains(
                ObjectQueryParams.Filter.builder()
                    .addBaseObjectClass("Model")
                    .isOp(true)
                    .latestOnly(true)
                    .addLeafObjectClass("Model")
                    .addObjectId("my_favorite_model")
                    .build()
            )
        assertThat(body.includeStorageSize()).contains(true)
        assertThat(body.limit()).contains(100L)
        assertThat(body.metadataOnly()).contains(true)
        assertThat(body.offset()).contains(0L)
        assertThat(body.sortBy().getOrNull())
            .containsExactly(
                ObjectQueryParams.SortBy.builder()
                    .direction(ObjectQueryParams.SortBy.Direction.DESC)
                    .field("created_at")
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = ObjectQueryParams.builder().projectId("user/project").build()

        val body = params._body()

        assertThat(body.projectId()).isEqualTo("user/project")
    }
}
