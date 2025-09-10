// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.tables

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TableQueryStatsParamsTest {

    @Test
    fun create() {
        TableQueryStatsParams.builder().digest("digest").projectId("my_entity/my_project").build()
    }

    @Test
    fun body() {
        val params =
            TableQueryStatsParams.builder()
                .digest("digest")
                .projectId("my_entity/my_project")
                .build()

        val body = params._body()

        assertThat(body.digest()).isEqualTo("digest")
        assertThat(body.projectId()).isEqualTo("my_entity/my_project")
    }
}
