// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class InOperationTest {

    @Test
    fun create() {
        val inOperation =
            InOperation.builder()
                .addIn(LiteralOperation.builder().literal("string").build())
                .addIn(LiteralOperation.builder().literal("string").build())
                .build()

        assertThat(inOperation.in_())
            .containsExactly(
                Operation.ofLiteral(LiteralOperation.builder().literal("string").build()),
                Operation.ofLiteral(LiteralOperation.builder().literal("string").build()),
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val inOperation =
            InOperation.builder()
                .addIn(LiteralOperation.builder().literal("string").build())
                .addIn(LiteralOperation.builder().literal("string").build())
                .build()

        val roundtrippedInOperation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(inOperation),
                jacksonTypeRef<InOperation>(),
            )

        assertThat(roundtrippedInOperation).isEqualTo(inOperation)
    }
}
