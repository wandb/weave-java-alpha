// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.calls

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CallReadParamsTest {

    @Test
    fun create() {
        CallReadParams.builder()
            .id("id")
            .projectId("project_id")
            .includeCosts(true)
            .includeStorageSize(true)
            .includeTotalStorageSize(true)
            .build()
    }

    @Test
    fun body() {
        val params =
            CallReadParams.builder()
                .id("id")
                .projectId("project_id")
                .includeCosts(true)
                .includeStorageSize(true)
                .includeTotalStorageSize(true)
                .build()

        val body = params._body()

        assertThat(body.id()).isEqualTo("id")
        assertThat(body.projectId()).isEqualTo("project_id")
        assertThat(body.includeCosts()).contains(true)
        assertThat(body.includeStorageSize()).contains(true)
        assertThat(body.includeTotalStorageSize()).contains(true)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = CallReadParams.builder().id("id").projectId("project_id").build()

        val body = params._body()

        assertThat(body.id()).isEqualTo("id")
        assertThat(body.projectId()).isEqualTo("project_id")
    }
}
