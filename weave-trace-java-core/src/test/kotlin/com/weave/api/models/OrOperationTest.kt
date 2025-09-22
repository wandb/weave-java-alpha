// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class OrOperationTest {

    @Test
    fun create() {
        val orOperation =
            OrOperation.builder()
                .addOr(LiteralOperation.builder().literal("string").build())
                .build()

        assertThat(orOperation.or())
            .containsExactly(
                Operation.ofLiteral(LiteralOperation.builder().literal("string").build())
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val orOperation =
            OrOperation.builder()
                .addOr(LiteralOperation.builder().literal("string").build())
                .build()

        val roundtrippedOrOperation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(orOperation),
                jacksonTypeRef<OrOperation>(),
            )

        assertThat(roundtrippedOrOperation).isEqualTo(orOperation)
    }
}
