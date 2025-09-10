// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.costs

import com.weave.api.models.AndOperation
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CostPurgeParamsTest {

    @Test
    fun create() {
        CostPurgeParams.builder()
            .projectId("entity/project")
            .query(
                CostPurgeParams.Query.builder()
                    .expr(AndOperation.builder().and(listOf()).build())
                    .build()
            )
            .build()
    }

    @Test
    fun body() {
        val params =
            CostPurgeParams.builder()
                .projectId("entity/project")
                .query(
                    CostPurgeParams.Query.builder()
                        .expr(AndOperation.builder().and(listOf()).build())
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.projectId()).isEqualTo("entity/project")
        assertThat(body.query())
            .isEqualTo(
                CostPurgeParams.Query.builder()
                    .expr(AndOperation.builder().and(listOf()).build())
                    .build()
            )
    }
}
