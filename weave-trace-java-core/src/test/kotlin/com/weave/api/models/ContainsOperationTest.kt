// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ContainsOperationTest {

    @Test
    fun create() {
        val containsOperation =
            ContainsOperation.builder()
                .contains(
                    ContainsSpec.builder()
                        .input(LiteralOperation.builder().literal("string").build())
                        .substr(LiteralOperation.builder().literal("string").build())
                        .caseInsensitive(true)
                        .build()
                )
                .build()

        assertThat(containsOperation.contains())
            .isEqualTo(
                ContainsSpec.builder()
                    .input(LiteralOperation.builder().literal("string").build())
                    .substr(LiteralOperation.builder().literal("string").build())
                    .caseInsensitive(true)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val containsOperation =
            ContainsOperation.builder()
                .contains(
                    ContainsSpec.builder()
                        .input(LiteralOperation.builder().literal("string").build())
                        .substr(LiteralOperation.builder().literal("string").build())
                        .caseInsensitive(true)
                        .build()
                )
                .build()

        val roundtrippedContainsOperation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(containsOperation),
                jacksonTypeRef<ContainsOperation>(),
            )

        assertThat(roundtrippedContainsOperation).isEqualTo(containsOperation)
    }
}
