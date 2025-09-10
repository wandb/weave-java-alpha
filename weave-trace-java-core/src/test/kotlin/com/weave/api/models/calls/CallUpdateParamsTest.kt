// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.calls

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CallUpdateParamsTest {

    @Test
    fun create() {
        CallUpdateParams.builder()
            .callId("call_id")
            .projectId("project_id")
            .displayName("display_name")
            .wbUserId("wb_user_id")
            .build()
    }

    @Test
    fun body() {
        val params =
            CallUpdateParams.builder()
                .callId("call_id")
                .projectId("project_id")
                .displayName("display_name")
                .wbUserId("wb_user_id")
                .build()

        val body = params._body()

        assertThat(body.callId()).isEqualTo("call_id")
        assertThat(body.projectId()).isEqualTo("project_id")
        assertThat(body.displayName()).contains("display_name")
        assertThat(body.wbUserId()).contains("wb_user_id")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = CallUpdateParams.builder().callId("call_id").projectId("project_id").build()

        val body = params._body()

        assertThat(body.callId()).isEqualTo("call_id")
        assertThat(body.projectId()).isEqualTo("project_id")
    }
}
