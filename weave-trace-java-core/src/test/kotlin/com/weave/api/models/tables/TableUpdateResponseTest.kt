// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.tables

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TableUpdateResponseTest {

    @Test
    fun create() {
        val tableUpdateResponse =
            TableUpdateResponse.builder().digest("digest").addUpdatedRowDigest("string").build()

        assertThat(tableUpdateResponse.digest()).isEqualTo("digest")
        assertThat(tableUpdateResponse.updatedRowDigests().getOrNull()).containsExactly("string")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val tableUpdateResponse =
            TableUpdateResponse.builder().digest("digest").addUpdatedRowDigest("string").build()

        val roundtrippedTableUpdateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(tableUpdateResponse),
                jacksonTypeRef<TableUpdateResponse>(),
            )

        assertThat(roundtrippedTableUpdateResponse).isEqualTo(tableUpdateResponse)
    }
}
