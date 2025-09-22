// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class GteOperationTest {

    @Test
    fun create() {
        val gteOperation =
            GteOperation.builder()
                .addGte(LiteralOperation.builder().literal("string").build())
                .addGte(LiteralOperation.builder().literal("string").build())
                .build()

        assertThat(gteOperation.gte())
            .containsExactly(
                Operation.ofLiteral(LiteralOperation.builder().literal("string").build()),
                Operation.ofLiteral(LiteralOperation.builder().literal("string").build()),
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val gteOperation =
            GteOperation.builder()
                .addGte(LiteralOperation.builder().literal("string").build())
                .addGte(LiteralOperation.builder().literal("string").build())
                .build()

        val roundtrippedGteOperation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(gteOperation),
                jacksonTypeRef<GteOperation>(),
            )

        assertThat(roundtrippedGteOperation).isEqualTo(gteOperation)
    }
}
