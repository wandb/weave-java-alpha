// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.tables

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TableQueryStatsResponseTest {

    @Test
    fun create() {
        val tableQueryStatsResponse = TableQueryStatsResponse.builder().count(0L).build()

        assertThat(tableQueryStatsResponse.count()).isEqualTo(0L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val tableQueryStatsResponse = TableQueryStatsResponse.builder().count(0L).build()

        val roundtrippedTableQueryStatsResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(tableQueryStatsResponse),
                jacksonTypeRef<TableQueryStatsResponse>(),
            )

        assertThat(roundtrippedTableQueryStatsResponse).isEqualTo(tableQueryStatsResponse)
    }
}
