// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.tables

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.JsonValue
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TableQueryResponseTest {

    @Test
    fun create() {
        val tableQueryResponse =
            TableQueryResponse.builder()
                .addRow(
                    TableQueryResponse.Row.builder()
                        .digest("digest")
                        .val_(JsonValue.from(mapOf<String, Any>()))
                        .originalIndex(0L)
                        .build()
                )
                .build()

        assertThat(tableQueryResponse.rows())
            .containsExactly(
                TableQueryResponse.Row.builder()
                    .digest("digest")
                    .val_(JsonValue.from(mapOf<String, Any>()))
                    .originalIndex(0L)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val tableQueryResponse =
            TableQueryResponse.builder()
                .addRow(
                    TableQueryResponse.Row.builder()
                        .digest("digest")
                        .val_(JsonValue.from(mapOf<String, Any>()))
                        .originalIndex(0L)
                        .build()
                )
                .build()

        val roundtrippedTableQueryResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(tableQueryResponse),
                jacksonTypeRef<TableQueryResponse>(),
            )

        assertThat(roundtrippedTableQueryResponse).isEqualTo(tableQueryResponse)
    }
}
