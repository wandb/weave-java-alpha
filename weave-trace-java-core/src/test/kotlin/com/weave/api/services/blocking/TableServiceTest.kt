// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.blocking

import com.weave.api.TestServerExtension
import com.weave.api.client.okhttp.WeaveTraceOkHttpClient
import com.weave.api.core.JsonValue
import com.weave.api.models.tables.TableCreateParams
import com.weave.api.models.tables.TableQueryParams
import com.weave.api.models.tables.TableQueryStatsParams
import com.weave.api.models.tables.TableUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class TableServiceTest {

    @Test
    fun create() {
        val client =
            WeaveTraceOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val tableService = client.tables()

        val table =
            tableService.create(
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
            )

        table.validate()
    }

    @Test
    fun update() {
        val client =
            WeaveTraceOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val tableService = client.tables()

        val table =
            tableService.update(
                TableUpdateParams.builder()
                    .baseDigest("base_digest")
                    .projectId("project_id")
                    .addUpdate(
                        TableUpdateParams.Update.TableAppendSpec.builder()
                            .append(
                                TableUpdateParams.Update.TableAppendSpec.Append.builder()
                                    .row(
                                        TableUpdateParams.Update.TableAppendSpec.Append.Row
                                            .builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .build()
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )

        table.validate()
    }

    @Test
    fun query() {
        val client =
            WeaveTraceOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val tableService = client.tables()

        val response =
            tableService.query(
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
            )

        response.validate()
    }

    @Test
    fun queryStats() {
        val client =
            WeaveTraceOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val tableService = client.tables()

        val response =
            tableService.queryStats(
                TableQueryStatsParams.builder()
                    .digest("digest")
                    .projectId("my_entity/my_project")
                    .build()
            )

        response.validate()
    }
}
