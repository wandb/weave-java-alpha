// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.services

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ServerInfoResTest {

    @Test
    fun create() {
        val serverInfoRes =
            ServerInfoRes.builder()
                .minRequiredWeavePythonVersion("min_required_weave_python_version")
                .build()

        assertThat(serverInfoRes.minRequiredWeavePythonVersion())
            .isEqualTo("min_required_weave_python_version")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val serverInfoRes =
            ServerInfoRes.builder()
                .minRequiredWeavePythonVersion("min_required_weave_python_version")
                .build()

        val roundtrippedServerInfoRes =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(serverInfoRes),
                jacksonTypeRef<ServerInfoRes>(),
            )

        assertThat(roundtrippedServerInfoRes).isEqualTo(serverInfoRes)
    }
}
