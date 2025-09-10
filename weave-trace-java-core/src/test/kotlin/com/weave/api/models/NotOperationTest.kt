// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class NotOperationTest {

    @Test
    fun create() {
        val notOperation = NotOperation.builder().not(listOf()).build()

        assertThat(notOperation.not()).containsExactly()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val notOperation = NotOperation.builder().not(listOf()).build()

        val roundtrippedNotOperation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(notOperation),
                jacksonTypeRef<NotOperation>(),
            )

        assertThat(roundtrippedNotOperation).isEqualTo(notOperation)
    }
}
