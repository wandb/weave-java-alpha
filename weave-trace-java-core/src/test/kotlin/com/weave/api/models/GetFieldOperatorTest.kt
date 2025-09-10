// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class GetFieldOperatorTest {

    @Test
    fun create() {
        val getFieldOperator = GetFieldOperator.builder().getField("\$getField").build()

        assertThat(getFieldOperator.getField()).isEqualTo("\$getField")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val getFieldOperator = GetFieldOperator.builder().getField("\$getField").build()

        val roundtrippedGetFieldOperator =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(getFieldOperator),
                jacksonTypeRef<GetFieldOperator>(),
            )

        assertThat(roundtrippedGetFieldOperator).isEqualTo(getFieldOperator)
    }
}
