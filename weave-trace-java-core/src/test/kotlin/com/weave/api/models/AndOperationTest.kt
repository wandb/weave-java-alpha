// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AndOperationTest {

    @Test
    fun create() {
        val andOperation = AndOperation.builder().and(listOf()).build()

        assertThat(andOperation.and()).containsExactly()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val andOperation = AndOperation.builder().and(listOf()).build()

        val roundtrippedAndOperation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(andOperation),
                jacksonTypeRef<AndOperation>(),
            )

        assertThat(roundtrippedAndOperation).isEqualTo(andOperation)
    }
}
