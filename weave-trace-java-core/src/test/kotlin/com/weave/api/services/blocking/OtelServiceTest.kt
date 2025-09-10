// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.blocking

import com.weave.api.TestServerExtension
import com.weave.api.client.okhttp.WeaveTraceOkHttpClient
import com.weave.api.core.JsonValue
import com.weave.api.models.otel.OtelExportParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class OtelServiceTest {

    @Test
    fun export() {
        val client =
            WeaveTraceOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val otelService = client.otel()

        val response =
            otelService.export(
                OtelExportParams.builder()
                    .projectId("project_id")
                    .traces(JsonValue.from(mapOf<String, Any>()))
                    .wbUserId("wb_user_id")
                    .build()
            )

        response.validate()
    }
}
