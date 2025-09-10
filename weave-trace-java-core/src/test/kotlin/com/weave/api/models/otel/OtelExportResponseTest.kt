// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.otel

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class OtelExportResponseTest {

    @Test
    fun create() {
        val otelExportResponse =
            OtelExportResponse.builder()
                .partialSuccess(
                    OtelExportResponse.PartialSuccess.builder()
                        .errorMessage("error_message")
                        .rejectedSpans(0L)
                        .build()
                )
                .build()

        assertThat(otelExportResponse.partialSuccess())
            .contains(
                OtelExportResponse.PartialSuccess.builder()
                    .errorMessage("error_message")
                    .rejectedSpans(0L)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val otelExportResponse =
            OtelExportResponse.builder()
                .partialSuccess(
                    OtelExportResponse.PartialSuccess.builder()
                        .errorMessage("error_message")
                        .rejectedSpans(0L)
                        .build()
                )
                .build()

        val roundtrippedOtelExportResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(otelExportResponse),
                jacksonTypeRef<OtelExportResponse>(),
            )

        assertThat(roundtrippedOtelExportResponse).isEqualTo(otelExportResponse)
    }
}
