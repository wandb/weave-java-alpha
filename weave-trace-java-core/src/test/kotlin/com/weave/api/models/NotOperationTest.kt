// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class NotOperationTest {

    @Test
    fun create() {
        val notOperation =
            NotOperation.builder()
                .addNot(LiteralOperation.builder().literal("string").build())
                .build()

        assertThat(notOperation.not())
            .containsExactly(
                Operation.ofLiteral(LiteralOperation.builder().literal("string").build())
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val notOperation =
            NotOperation.builder()
                .addNot(LiteralOperation.builder().literal("string").build())
                .build()

        val roundtrippedNotOperation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(notOperation),
                jacksonTypeRef<NotOperation>(),
            )

        assertThat(roundtrippedNotOperation).isEqualTo(notOperation)
    }
}
