// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.async

import com.weave.api.TestServerExtension
import com.weave.api.client.okhttp.WeaveTraceOkHttpClientAsync
import com.weave.api.core.JsonValue
import com.weave.api.models.otel.OtelExportParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class OtelServiceAsyncTest {

    @Test
    fun export() {
        val client =
            WeaveTraceOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val otelServiceAsync = client.otel()

        val responseFuture =
            otelServiceAsync.export(
                OtelExportParams.builder()
                    .projectId("project_id")
                    .traces(JsonValue.from(mapOf<String, Any>()))
                    .wbUserId("wb_user_id")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }
}
