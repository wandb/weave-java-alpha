// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class EqOperationTest {

    @Test
    fun create() {
        val eqOperation =
            EqOperation.builder()
                .addEq(LiteralOperation.builder().literal("string").build())
                .addEq(LiteralOperation.builder().literal("string").build())
                .build()

        assertThat(eqOperation.eq())
            .containsExactly(
                Operation.ofLiteral(LiteralOperation.builder().literal("string").build()),
                Operation.ofLiteral(LiteralOperation.builder().literal("string").build()),
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val eqOperation =
            EqOperation.builder()
                .addEq(LiteralOperation.builder().literal("string").build())
                .addEq(LiteralOperation.builder().literal("string").build())
                .build()

        val roundtrippedEqOperation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(eqOperation),
                jacksonTypeRef<EqOperation>(),
            )

        assertThat(roundtrippedEqOperation).isEqualTo(eqOperation)
    }
}
