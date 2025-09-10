// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.otel

import com.weave.api.core.JsonValue
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class OtelExportParamsTest {

    @Test
    fun create() {
        OtelExportParams.builder()
            .projectId("project_id")
            .traces(JsonValue.from(mapOf<String, Any>()))
            .wbUserId("wb_user_id")
            .build()
    }

    @Test
    fun body() {
        val params =
            OtelExportParams.builder()
                .projectId("project_id")
                .traces(JsonValue.from(mapOf<String, Any>()))
                .wbUserId("wb_user_id")
                .build()

        val body = params._body()

        assertThat(body.projectId()).isEqualTo("project_id")
        assertThat(body._traces()).isEqualTo(JsonValue.from(mapOf<String, Any>()))
        assertThat(body.wbUserId()).contains("wb_user_id")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            OtelExportParams.builder()
                .projectId("project_id")
                .traces(JsonValue.from(mapOf<String, Any>()))
                .build()

        val body = params._body()

        assertThat(body.projectId()).isEqualTo("project_id")
        assertThat(body._traces()).isEqualTo(JsonValue.from(mapOf<String, Any>()))
    }
}
