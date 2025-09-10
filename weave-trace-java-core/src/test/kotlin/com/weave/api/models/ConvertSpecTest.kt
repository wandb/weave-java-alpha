// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ConvertSpecTest {

    @Test
    fun create() {
        val convertSpec =
            ConvertSpec.builder()
                .input(LiteralOperation.builder().literal("string").build())
                .to(ConvertSpec.To.DOUBLE)
                .build()

        assertThat(convertSpec.input())
            .isEqualTo(Operation.ofLiteral(LiteralOperation.builder().literal("string").build()))
        assertThat(convertSpec.to()).isEqualTo(ConvertSpec.To.DOUBLE)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val convertSpec =
            ConvertSpec.builder()
                .input(LiteralOperation.builder().literal("string").build())
                .to(ConvertSpec.To.DOUBLE)
                .build()

        val roundtrippedConvertSpec =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(convertSpec),
                jacksonTypeRef<ConvertSpec>(),
            )

        assertThat(roundtrippedConvertSpec).isEqualTo(convertSpec)
    }
}
