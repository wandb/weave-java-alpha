// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.blocking

import com.weave.api.TestServerExtension
import com.weave.api.client.okhttp.WeaveTraceOkHttpClient
import com.weave.api.core.JsonValue
import com.weave.api.models.AndOperation
import com.weave.api.models.LiteralOperation
import com.weave.api.models.calls.CallDeleteParams
import com.weave.api.models.calls.CallEndParams
import com.weave.api.models.calls.CallQueryStatsParams
import com.weave.api.models.calls.CallReadParams
import com.weave.api.models.calls.CallStartParams
import com.weave.api.models.calls.CallStreamQueryParams
import com.weave.api.models.calls.CallUpdateParams
import com.weave.api.models.calls.CallUpsertBatchParams
import java.time.OffsetDateTime
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class CallServiceTest {

    @Test
    fun update() {
        val client =
            WeaveTraceOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val callService = client.calls()

        val call =
            callService.update(
                CallUpdateParams.builder()
                    .callId("call_id")
                    .projectId("project_id")
                    .displayName("display_name")
                    .wbUserId("wb_user_id")
                    .build()
            )

        call.validate()
    }

    @Test
    fun delete() {
        val client =
            WeaveTraceOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val callService = client.calls()

        val call =
            callService.delete(
                CallDeleteParams.builder()
                    .addCallId("string")
                    .projectId("project_id")
                    .wbUserId("wb_user_id")
                    .build()
            )

        call.validate()
    }

    @Test
    fun end() {
        val client =
            WeaveTraceOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val callService = client.calls()

        val response =
            callService.end(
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
        val callService = client.calls()

        val response =
            callService.queryStats(
                CallQueryStatsParams.builder()
                    .projectId("project_id")
                    .addExpandColumn("inputs.self.message")
                    .addExpandColumn("inputs.model.prompt")
                    .filter(
                        CallQueryStatsParams.Filter.builder()
                            .addCallId("string")
                            .addInputRef("string")
                            .addOpName("string")
                            .addOutputRef("string")
                            .addParentId("string")
                            .addThreadId("string")
                            .addTraceId("string")
                            .traceRootsOnly(true)
                            .addTurnId("string")
                            .addWbRunId("string")
                            .addWbUserId("string")
                            .build()
                    )
                    .includeTotalStorageSize(true)
                    .limit(0L)
                    .query(
                        CallQueryStatsParams.Query.builder()
                            .expr(
                                AndOperation.builder()
                                    .addAnd(LiteralOperation.builder().literal("string").build())
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )

        response.validate()
    }

    @Test
    fun read() {
        val client =
            WeaveTraceOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val callService = client.calls()

        val response =
            callService.read(
                CallReadParams.builder()
                    .id("id")
                    .projectId("project_id")
                    .includeCosts(true)
                    .includeStorageSize(true)
                    .includeTotalStorageSize(true)
                    .build()
            )

        response.validate()
    }

    @Test
    fun start() {
        val client =
            WeaveTraceOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val callService = client.calls()

        val response =
            callService.start(
                CallStartParams.builder()
                    .start(
                        CallStartParams.Start.builder()
                            .attributes(
                                CallStartParams.Start.Attributes.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
                            .inputs(
                                CallStartParams.Start.Inputs.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
                            .opName("op_name")
                            .projectId("project_id")
                            .startedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .id("id")
                            .displayName("display_name")
                            .parentId("parent_id")
                            .threadId("thread_id")
                            .traceId("trace_id")
                            .turnId("turn_id")
                            .wbRunId("wb_run_id")
                            .wbRunStep(0L)
                            .wbUserId("wb_user_id")
                            .build()
                    )
                    .build()
            )

        response.validate()
    }

    @Disabled("prism")
    @Test
    fun streamQueryStreaming() {
        val client =
            WeaveTraceOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val callService = client.calls()

        val responseStreamResponse =
            callService.streamQueryStreaming(
                CallStreamQueryParams.builder()
                    .accept("accept")
                    .projectId("project_id")
                    .addColumn("string")
                    .addExpandColumn("inputs.self.message")
                    .addExpandColumn("inputs.model.prompt")
                    .filter(
                        CallStreamQueryParams.Filter.builder()
                            .addCallId("string")
                            .addInputRef("string")
                            .addOpName("string")
                            .addOutputRef("string")
                            .addParentId("string")
                            .addThreadId("string")
                            .addTraceId("string")
                            .traceRootsOnly(true)
                            .addTurnId("string")
                            .addWbRunId("string")
                            .addWbUserId("string")
                            .build()
                    )
                    .includeCosts(true)
                    .includeFeedback(true)
                    .includeStorageSize(true)
                    .includeTotalStorageSize(true)
                    .limit(0L)
                    .offset(0L)
                    .query(
                        CallStreamQueryParams.Query.builder()
                            .expr(
                                AndOperation.builder()
                                    .addAnd(LiteralOperation.builder().literal("string").build())
                                    .build()
                            )
                            .build()
                    )
                    .returnExpandedColumnValues(true)
                    .addSortBy(
                        CallStreamQueryParams.SortBy.builder()
                            .direction(CallStreamQueryParams.SortBy.Direction.ASC)
                            .field("field")
                            .build()
                    )
                    .build()
            )

        responseStreamResponse.use {
            responseStreamResponse.stream().forEach { response ->
                response.forEach { it.validate() }
            }
        }
    }

    @Test
    fun upsertBatch() {
        val client =
            WeaveTraceOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val callService = client.calls()

        val response =
            callService.upsertBatch(
                CallUpsertBatchParams.builder()
                    .addBatch(
                        CallUpsertBatchParams.Batch.CallBatchStartMode.builder()
                            .req(
                                CallUpsertBatchParams.Batch.CallBatchStartMode.Req.builder()
                                    .start(
                                        CallUpsertBatchParams.Batch.CallBatchStartMode.Req.Start
                                            .builder()
                                            .attributes(
                                                CallUpsertBatchParams.Batch.CallBatchStartMode.Req
                                                    .Start
                                                    .Attributes
                                                    .builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from("bar"),
                                                    )
                                                    .build()
                                            )
                                            .inputs(
                                                CallUpsertBatchParams.Batch.CallBatchStartMode.Req
                                                    .Start
                                                    .Inputs
                                                    .builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from("bar"),
                                                    )
                                                    .build()
                                            )
                                            .opName("op_name")
                                            .projectId("project_id")
                                            .startedAt(
                                                OffsetDateTime.parse("2019-12-27T18:11:19.117Z")
                                            )
                                            .id("id")
                                            .displayName("display_name")
                                            .parentId("parent_id")
                                            .threadId("thread_id")
                                            .traceId("trace_id")
                                            .turnId("turn_id")
                                            .wbRunId("wb_run_id")
                                            .wbRunStep(0L)
                                            .wbUserId("wb_user_id")
                                            .build()
                                    )
                                    .build()
                            )
                            .mode("mode")
                            .build()
                    )
                    .build()
            )

        response.validate()
    }
}
