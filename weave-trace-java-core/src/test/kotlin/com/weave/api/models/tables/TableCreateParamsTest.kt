// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.tables

import com.weave.api.core.JsonValue
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TableCreateParamsTest {

    @Test
    fun create() {
        TableCreateParams.builder()
            .table(
                TableCreateParams.Table.builder()
                    .projectId("project_id")
                    .addRow(
                        TableCreateParams.Table.Row.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .build()
            )
            .build()
    }

    @Test
    fun body() {
        val params =
            TableCreateParams.builder()
                .table(
                    TableCreateParams.Table.builder()
                        .projectId("project_id")
                        .addRow(
                            TableCreateParams.Table.Row.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.table())
            .isEqualTo(
                TableCreateParams.Table.builder()
                    .projectId("project_id")
                    .addRow(
                        TableCreateParams.Table.Row.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .build()
            )
    }
}
