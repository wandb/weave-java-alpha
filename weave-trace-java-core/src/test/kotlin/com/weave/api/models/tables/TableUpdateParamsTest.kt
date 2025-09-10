// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.tables

import com.weave.api.core.JsonValue
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TableUpdateParamsTest {

    @Test
    fun create() {
        TableUpdateParams.builder()
            .baseDigest("base_digest")
            .projectId("project_id")
            .addUpdate(
                TableUpdateParams.Update.TableAppendSpec.builder()
                    .append(
                        TableUpdateParams.Update.TableAppendSpec.Append.builder()
                            .row(
                                TableUpdateParams.Update.TableAppendSpec.Append.Row.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )
            .build()
    }

    @Test
    fun body() {
        val params =
            TableUpdateParams.builder()
                .baseDigest("base_digest")
                .projectId("project_id")
                .addUpdate(
                    TableUpdateParams.Update.TableAppendSpec.builder()
                        .append(
                            TableUpdateParams.Update.TableAppendSpec.Append.builder()
                                .row(
                                    TableUpdateParams.Update.TableAppendSpec.Append.Row.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                                        .build()
                                )
                                .build()
                        )
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.baseDigest()).isEqualTo("base_digest")
        assertThat(body.projectId()).isEqualTo("project_id")
        assertThat(body.updates())
            .containsExactly(
                TableUpdateParams.Update.ofTableAppendSpec(
                    TableUpdateParams.Update.TableAppendSpec.builder()
                        .append(
                            TableUpdateParams.Update.TableAppendSpec.Append.builder()
                                .row(
                                    TableUpdateParams.Update.TableAppendSpec.Append.Row.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                                        .build()
                                )
                                .build()
                        )
                        .build()
                )
            )
    }
}
