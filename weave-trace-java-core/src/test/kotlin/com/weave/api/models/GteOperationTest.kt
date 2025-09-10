// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class GteOperationTest {

    @Test
    fun create() {
        val gteOperation = GteOperation.builder().gte(listOf()).build()

        assertThat(gteOperation.gte()).containsExactly()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val gteOperation = GteOperation.builder().gte(listOf()).build()

        val roundtrippedGteOperation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(gteOperation),
                jacksonTypeRef<GteOperation>(),
            )

        assertThat(roundtrippedGteOperation).isEqualTo(gteOperation)
    }
}
