// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ContainsSpecTest {

    @Test
    fun create() {
        val containsSpec =
            ContainsSpec.builder()
                .input(LiteralOperation.builder().literal("string").build())
                .substr(LiteralOperation.builder().literal("string").build())
                .caseInsensitive(true)
                .build()

        assertThat(containsSpec.input())
            .isEqualTo(Operation.ofLiteral(LiteralOperation.builder().literal("string").build()))
        assertThat(containsSpec.substr())
            .isEqualTo(Operation.ofLiteral(LiteralOperation.builder().literal("string").build()))
        assertThat(containsSpec.caseInsensitive()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val containsSpec =
            ContainsSpec.builder()
                .input(LiteralOperation.builder().literal("string").build())
                .substr(LiteralOperation.builder().literal("string").build())
                .caseInsensitive(true)
                .build()

        val roundtrippedContainsSpec =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(containsSpec),
                jacksonTypeRef<ContainsSpec>(),
            )

        assertThat(roundtrippedContainsSpec).isEqualTo(containsSpec)
    }
}
