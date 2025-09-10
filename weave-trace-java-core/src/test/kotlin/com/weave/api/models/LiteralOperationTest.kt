// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class LiteralOperationTest {

    @Test
    fun create() {
        val literalOperation = LiteralOperation.builder().literal("string").build()

        assertThat(literalOperation.literal()).contains(LiteralOperation.Literal.ofString("string"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val literalOperation = LiteralOperation.builder().literal("string").build()

        val roundtrippedLiteralOperation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(literalOperation),
                jacksonTypeRef<LiteralOperation>(),
            )

        assertThat(roundtrippedLiteralOperation).isEqualTo(literalOperation)
    }
}
