// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class EqOperationTest {

    @Test
    fun create() {
        val eqOperation = EqOperation.builder().eq(listOf()).build()

        assertThat(eqOperation.eq()).containsExactly()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val eqOperation = EqOperation.builder().eq(listOf()).build()

        val roundtrippedEqOperation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(eqOperation),
                jacksonTypeRef<EqOperation>(),
            )

        assertThat(roundtrippedEqOperation).isEqualTo(eqOperation)
    }
}
