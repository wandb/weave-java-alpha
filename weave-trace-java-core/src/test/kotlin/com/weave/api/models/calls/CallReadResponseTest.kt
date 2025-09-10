// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.calls

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.JsonValue
import com.weave.api.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CallReadResponseTest {

    @Test
    fun create() {
        val callReadResponse =
            CallReadResponse.builder()
                .call(
                    CallReadResponse.Call.builder()
                        .id("id")
                        .attributes(
                            CallReadResponse.Call.Attributes.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .inputs(
                            CallReadResponse.Call.Inputs.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .opName("op_name")
                        .projectId("project_id")
                        .startedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .traceId("trace_id")
                        .deletedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .displayName("display_name")
                        .endedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .exception("exception")
                        .output(JsonValue.from(mapOf<String, Any>()))
                        .parentId("parent_id")
                        .storageSizeBytes(0L)
                        .summary(
                            CallReadResponse.Call.Summary.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .threadId("thread_id")
                        .totalStorageSizeBytes(0L)
                        .turnId("turn_id")
                        .wbRunId("wb_run_id")
                        .wbRunStep(0L)
                        .wbUserId("wb_user_id")
                        .build()
                )
                .build()

        assertThat(callReadResponse.call())
            .contains(
                CallReadResponse.Call.builder()
                    .id("id")
                    .attributes(
                        CallReadResponse.Call.Attributes.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .inputs(
                        CallReadResponse.Call.Inputs.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .opName("op_name")
                    .projectId("project_id")
                    .startedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .traceId("trace_id")
                    .deletedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .displayName("display_name")
                    .endedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .exception("exception")
                    .output(JsonValue.from(mapOf<String, Any>()))
                    .parentId("parent_id")
                    .storageSizeBytes(0L)
                    .summary(
                        CallReadResponse.Call.Summary.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .threadId("thread_id")
                    .totalStorageSizeBytes(0L)
                    .turnId("turn_id")
                    .wbRunId("wb_run_id")
                    .wbRunStep(0L)
                    .wbUserId("wb_user_id")
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val callReadResponse =
            CallReadResponse.builder()
                .call(
                    CallReadResponse.Call.builder()
                        .id("id")
                        .attributes(
                            CallReadResponse.Call.Attributes.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .inputs(
                            CallReadResponse.Call.Inputs.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .opName("op_name")
                        .projectId("project_id")
                        .startedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .traceId("trace_id")
                        .deletedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .displayName("display_name")
                        .endedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .exception("exception")
                        .output(JsonValue.from(mapOf<String, Any>()))
                        .parentId("parent_id")
                        .storageSizeBytes(0L)
                        .summary(
                            CallReadResponse.Call.Summary.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .threadId("thread_id")
                        .totalStorageSizeBytes(0L)
                        .turnId("turn_id")
                        .wbRunId("wb_run_id")
                        .wbRunStep(0L)
                        .wbUserId("wb_user_id")
                        .build()
                )
                .build()

        val roundtrippedCallReadResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(callReadResponse),
                jacksonTypeRef<CallReadResponse>(),
            )

        assertThat(roundtrippedCallReadResponse).isEqualTo(callReadResponse)
    }
}
