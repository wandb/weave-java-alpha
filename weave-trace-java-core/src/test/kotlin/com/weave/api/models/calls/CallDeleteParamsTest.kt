// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.calls

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CallDeleteParamsTest {

    @Test
    fun create() {
        CallDeleteParams.builder()
            .addCallId("string")
            .projectId("project_id")
            .wbUserId("wb_user_id")
            .build()
    }

    @Test
    fun body() {
        val params =
            CallDeleteParams.builder()
                .addCallId("string")
                .projectId("project_id")
                .wbUserId("wb_user_id")
                .build()

        val body = params._body()

        assertThat(body.callIds()).containsExactly("string")
        assertThat(body.projectId()).isEqualTo("project_id")
        assertThat(body.wbUserId()).contains("wb_user_id")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = CallDeleteParams.builder().addCallId("string").projectId("project_id").build()

        val body = params._body()

        assertThat(body.callIds()).containsExactly("string")
        assertThat(body.projectId()).isEqualTo("project_id")
    }
}
