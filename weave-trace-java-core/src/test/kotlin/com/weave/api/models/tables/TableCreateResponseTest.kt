// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.tables

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TableCreateResponseTest {

    @Test
    fun create() {
        val tableCreateResponse =
            TableCreateResponse.builder().digest("digest").addRowDigest("string").build()

        assertThat(tableCreateResponse.digest()).isEqualTo("digest")
        assertThat(tableCreateResponse.rowDigests().getOrNull()).containsExactly("string")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val tableCreateResponse =
            TableCreateResponse.builder().digest("digest").addRowDigest("string").build()

        val roundtrippedTableCreateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(tableCreateResponse),
                jacksonTypeRef<TableCreateResponse>(),
            )

        assertThat(roundtrippedTableCreateResponse).isEqualTo(tableCreateResponse)
    }
}
