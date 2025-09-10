// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ConvertOperationTest {

    @Test
    fun create() {
        val convertOperation =
            ConvertOperation.builder()
                .convert(
                    ConvertSpec.builder()
                        .input(LiteralOperation.builder().literal("string").build())
                        .to(ConvertSpec.To.DOUBLE)
                        .build()
                )
                .build()

        assertThat(convertOperation.convert())
            .isEqualTo(
                ConvertSpec.builder()
                    .input(LiteralOperation.builder().literal("string").build())
                    .to(ConvertSpec.To.DOUBLE)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val convertOperation =
            ConvertOperation.builder()
                .convert(
                    ConvertSpec.builder()
                        .input(LiteralOperation.builder().literal("string").build())
                        .to(ConvertSpec.To.DOUBLE)
                        .build()
                )
                .build()

        val roundtrippedConvertOperation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(convertOperation),
                jacksonTypeRef<ConvertOperation>(),
            )

        assertThat(roundtrippedConvertOperation).isEqualTo(convertOperation)
    }
}
