// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.services

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.JsonValue
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ServiceHealthCheckResponseTest {

    @Test
    fun create() {
        val serviceHealthCheckResponse =
            ServiceHealthCheckResponse.builder()
                .putAdditionalProperty("foo", JsonValue.from("string"))
                .build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val serviceHealthCheckResponse =
            ServiceHealthCheckResponse.builder()
                .putAdditionalProperty("foo", JsonValue.from("string"))
                .build()

        val roundtrippedServiceHealthCheckResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(serviceHealthCheckResponse),
                jacksonTypeRef<ServiceHealthCheckResponse>(),
            )

        assertThat(roundtrippedServiceHealthCheckResponse).isEqualTo(serviceHealthCheckResponse)
    }
}
