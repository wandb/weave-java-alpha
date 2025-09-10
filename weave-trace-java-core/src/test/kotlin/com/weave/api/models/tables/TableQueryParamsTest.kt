// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.tables

import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TableQueryParamsTest {

    @Test
    fun create() {
        TableQueryParams.builder()
            .digest("aonareimsvtl13apimtalpa4435rpmgnaemrpgmarltarstaorsnte134avrims")
            .projectId("my_entity/my_project")
            .filter(
                TableQueryParams.Filter.builder()
                    .addRowDigest("aonareimsvtl13apimtalpa4435rpmgnaemrpgmarltarstaorsnte134avrims")
                    .addRowDigest("aonareimsvtl13apimtalpa4435rpmgnaemrpgmarltarstaorsnte134avrims")
                    .build()
            )
            .limit(100L)
            .offset(10L)
            .addSortBy(
                TableQueryParams.SortBy.builder()
                    .direction(TableQueryParams.SortBy.Direction.ASC)
                    .field("col_a.prop_b")
                    .build()
            )
            .build()
    }

    @Test
    fun body() {
        val params =
            TableQueryParams.builder()
                .digest("aonareimsvtl13apimtalpa4435rpmgnaemrpgmarltarstaorsnte134avrims")
                .projectId("my_entity/my_project")
                .filter(
                    TableQueryParams.Filter.builder()
                        .addRowDigest(
                            "aonareimsvtl13apimtalpa4435rpmgnaemrpgmarltarstaorsnte134avrims"
                        )
                        .addRowDigest(
                            "aonareimsvtl13apimtalpa4435rpmgnaemrpgmarltarstaorsnte134avrims"
                        )
                        .build()
                )
                .limit(100L)
                .offset(10L)
                .addSortBy(
                    TableQueryParams.SortBy.builder()
                        .direction(TableQueryParams.SortBy.Direction.ASC)
                        .field("col_a.prop_b")
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.digest())
            .isEqualTo("aonareimsvtl13apimtalpa4435rpmgnaemrpgmarltarstaorsnte134avrims")
        assertThat(body.projectId()).isEqualTo("my_entity/my_project")
        assertThat(body.filter())
            .contains(
                TableQueryParams.Filter.builder()
                    .addRowDigest("aonareimsvtl13apimtalpa4435rpmgnaemrpgmarltarstaorsnte134avrims")
                    .addRowDigest("aonareimsvtl13apimtalpa4435rpmgnaemrpgmarltarstaorsnte134avrims")
                    .build()
            )
        assertThat(body.limit()).contains(100L)
        assertThat(body.offset()).contains(10L)
        assertThat(body.sortBy().getOrNull())
            .containsExactly(
                TableQueryParams.SortBy.builder()
                    .direction(TableQueryParams.SortBy.Direction.ASC)
                    .field("col_a.prop_b")
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            TableQueryParams.builder()
                .digest("aonareimsvtl13apimtalpa4435rpmgnaemrpgmarltarstaorsnte134avrims")
                .projectId("my_entity/my_project")
                .build()

        val body = params._body()

        assertThat(body.digest())
            .isEqualTo("aonareimsvtl13apimtalpa4435rpmgnaemrpgmarltarstaorsnte134avrims")
        assertThat(body.projectId()).isEqualTo("my_entity/my_project")
    }
}
