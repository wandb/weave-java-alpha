// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.calls

import com.weave.api.core.JsonValue
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CallEndParamsTest {

    @Test
    fun create() {
        CallEndParams.builder()
            .end(
                CallEndParams.End.builder()
                    .id("id")
                    .endedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .projectId("project_id")
                    .summary(
                        CallEndParams.End.Summary.builder()
                            .statusCounts(
                                CallEndParams.End.Summary.StatusCounts.builder()
                                    .putAdditionalProperty("success", JsonValue.from(0))
                                    .build()
                            )
                            .usage(
                                CallEndParams.End.Summary.Usage.builder()
                                    .putAdditionalProperty(
                                        "foo",
                                        JsonValue.from(
                                            mapOf(
                                                "completion_tokens" to 0,
                                                "input_tokens" to 0,
                                                "output_tokens" to 0,
                                                "prompt_tokens" to 0,
                                                "requests" to 0,
                                                "total_tokens" to 0,
                                            )
                                        ),
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .exception("exception")
                    .output(JsonValue.from(mapOf<String, Any>()))
                    .build()
            )
            .build()
    }

    @Test
    fun body() {
        val params =
            CallEndParams.builder()
                .end(
                    CallEndParams.End.builder()
                        .id("id")
                        .endedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .projectId("project_id")
                        .summary(
                            CallEndParams.End.Summary.builder()
                                .statusCounts(
                                    CallEndParams.End.Summary.StatusCounts.builder()
                                        .putAdditionalProperty("success", JsonValue.from(0))
                                        .build()
                                )
                                .usage(
                                    CallEndParams.End.Summary.Usage.builder()
                                        .putAdditionalProperty(
                                            "foo",
                                            JsonValue.from(
                                                mapOf(
                                                    "completion_tokens" to 0,
                                                    "input_tokens" to 0,
                                                    "output_tokens" to 0,
                                                    "prompt_tokens" to 0,
                                                    "requests" to 0,
                                                    "total_tokens" to 0,
                                                )
                                            ),
                                        )
                                        .build()
                                )
                                .build()
                        )
                        .exception("exception")
                        .output(JsonValue.from(mapOf<String, Any>()))
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.end())
            .isEqualTo(
                CallEndParams.End.builder()
                    .id("id")
                    .endedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .projectId("project_id")
                    .summary(
                        CallEndParams.End.Summary.builder()
                            .statusCounts(
                                CallEndParams.End.Summary.StatusCounts.builder()
                                    .putAdditionalProperty("success", JsonValue.from(0))
                                    .build()
                            )
                            .usage(
                                CallEndParams.End.Summary.Usage.builder()
                                    .putAdditionalProperty(
                                        "foo",
                                        JsonValue.from(
                                            mapOf(
                                                "completion_tokens" to 0,
                                                "input_tokens" to 0,
                                                "output_tokens" to 0,
                                                "prompt_tokens" to 0,
                                                "requests" to 0,
                                                "total_tokens" to 0,
                                            )
                                        ),
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .exception("exception")
                    .output(JsonValue.from(mapOf<String, Any>()))
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            CallEndParams.builder()
                .end(
                    CallEndParams.End.builder()
                        .id("id")
                        .endedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .projectId("project_id")
                        .summary(CallEndParams.End.Summary.builder().build())
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.end())
            .isEqualTo(
                CallEndParams.End.builder()
                    .id("id")
                    .endedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .projectId("project_id")
                    .summary(CallEndParams.End.Summary.builder().build())
                    .build()
            )
    }
}
