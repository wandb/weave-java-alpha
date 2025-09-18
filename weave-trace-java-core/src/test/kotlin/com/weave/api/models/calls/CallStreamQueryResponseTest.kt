// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.calls

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.JsonValue
import com.weave.api.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CallStreamQueryResponseTest {

    @Test
    fun create() {
        val callStreamQueryResponse =
            CallStreamQueryResponse.builder()
                .id("id")
                .attributes(
                    CallStreamQueryResponse.Attributes.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .inputs(
                    CallStreamQueryResponse.Inputs.builder()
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
                    CallStreamQueryResponse.Summary.builder()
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

        assertThat(callStreamQueryResponse.id()).isEqualTo("id")
        assertThat(callStreamQueryResponse.attributes())
            .isEqualTo(
                CallStreamQueryResponse.Attributes.builder()
                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                    .build()
            )
        assertThat(callStreamQueryResponse.inputs())
            .isEqualTo(
                CallStreamQueryResponse.Inputs.builder()
                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                    .build()
            )
        assertThat(callStreamQueryResponse.opName()).isEqualTo("op_name")
        assertThat(callStreamQueryResponse.projectId()).isEqualTo("project_id")
        assertThat(callStreamQueryResponse.startedAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(callStreamQueryResponse.traceId()).isEqualTo("trace_id")
        assertThat(callStreamQueryResponse.deletedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(callStreamQueryResponse.displayName()).contains("display_name")
        assertThat(callStreamQueryResponse.endedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(callStreamQueryResponse.exception()).contains("exception")
        assertThat(callStreamQueryResponse._output())
            .isEqualTo(JsonValue.from(mapOf<String, Any>()))
        assertThat(callStreamQueryResponse.parentId()).contains("parent_id")
        assertThat(callStreamQueryResponse.storageSizeBytes()).contains(0L)
        assertThat(callStreamQueryResponse.summary())
            .contains(
                CallStreamQueryResponse.Summary.builder()
                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                    .build()
            )
        assertThat(callStreamQueryResponse.threadId()).contains("thread_id")
        assertThat(callStreamQueryResponse.totalStorageSizeBytes()).contains(0L)
        assertThat(callStreamQueryResponse.turnId()).contains("turn_id")
        assertThat(callStreamQueryResponse.wbRunId()).contains("wb_run_id")
        assertThat(callStreamQueryResponse.wbRunStep()).contains(0L)
        assertThat(callStreamQueryResponse.wbUserId()).contains("wb_user_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val callStreamQueryResponse =
            CallStreamQueryResponse.builder()
                .id("id")
                .attributes(
                    CallStreamQueryResponse.Attributes.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .inputs(
                    CallStreamQueryResponse.Inputs.builder()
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
                    CallStreamQueryResponse.Summary.builder()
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

        val roundtrippedCallStreamQueryResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(callStreamQueryResponse),
                jacksonTypeRef<CallStreamQueryResponse>(),
            )

        assertThat(roundtrippedCallStreamQueryResponse).isEqualTo(callStreamQueryResponse)
    }
}
