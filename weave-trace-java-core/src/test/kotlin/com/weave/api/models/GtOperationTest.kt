// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class GtOperationTest {

    @Test
    fun create() {
        val gtOperation =
            GtOperation.builder()
                .addGt(LiteralOperation.builder().literal("string").build())
                .addGt(LiteralOperation.builder().literal("string").build())
                .build()

        assertThat(gtOperation.gt())
            .containsExactly(
                Operation.ofLiteral(LiteralOperation.builder().literal("string").build()),
                Operation.ofLiteral(LiteralOperation.builder().literal("string").build()),
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val gtOperation =
            GtOperation.builder()
                .addGt(LiteralOperation.builder().literal("string").build())
                .addGt(LiteralOperation.builder().literal("string").build())
                .build()

        val roundtrippedGtOperation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(gtOperation),
                jacksonTypeRef<GtOperation>(),
            )

        assertThat(roundtrippedGtOperation).isEqualTo(gtOperation)
    }
}
