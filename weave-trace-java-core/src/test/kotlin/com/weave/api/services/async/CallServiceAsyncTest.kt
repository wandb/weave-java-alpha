// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.async

import com.weave.api.TestServerExtension
import com.weave.api.client.okhttp.WeaveTraceOkHttpClientAsync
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
internal class CallServiceAsyncTest {

    @Test
    fun update() {
        val client =
            WeaveTraceOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val callServiceAsync = client.calls()

        val callFuture =
            callServiceAsync.update(
                CallUpdateParams.builder()
                    .callId("call_id")
                    .projectId("project_id")
                    .displayName("display_name")
                    .wbUserId("wb_user_id")
                    .build()
            )

        val call = callFuture.get()
        call.validate()
    }

    @Test
    fun delete() {
        val client =
            WeaveTraceOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val callServiceAsync = client.calls()

        val callFuture =
            callServiceAsync.delete(
                CallDeleteParams.builder()
                    .addCallId("string")
                    .projectId("project_id")
                    .wbUserId("wb_user_id")
                    .build()
            )

        val call = callFuture.get()
        call.validate()
    }

    @Test
    fun end() {
        val client =
            WeaveTraceOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val callServiceAsync = client.calls()

        val responseFuture =
            callServiceAsync.end(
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

        val response = responseFuture.get()
        response.validate()
    }

    @Test
    fun queryStats() {
        val client =
            WeaveTraceOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val callServiceAsync = client.calls()

        val responseFuture =
            callServiceAsync.queryStats(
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

        val response = responseFuture.get()
        response.validate()
    }

    @Test
    fun read() {
        val client =
            WeaveTraceOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val callServiceAsync = client.calls()

        val responseFuture =
            callServiceAsync.read(
                CallReadParams.builder()
                    .id("id")
                    .projectId("project_id")
                    .includeCosts(true)
                    .includeStorageSize(true)
                    .includeTotalStorageSize(true)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Test
    fun start() {
        val client =
            WeaveTraceOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val callServiceAsync = client.calls()

        val responseFuture =
            callServiceAsync.start(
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

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("prism")
    @Test
    fun streamQueryStreaming() {
        val client =
            WeaveTraceOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val callServiceAsync = client.calls()

        val responseStreamResponse =
            callServiceAsync.streamQueryStreaming(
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

        val onCompleteFuture =
            responseStreamResponse
                .subscribe { response -> response.forEach { it.validate() } }
                .onCompleteFuture()
        onCompleteFuture.get()
    }

    @Test
    fun upsertBatch() {
        val client =
            WeaveTraceOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val callServiceAsync = client.calls()

        val responseFuture =
            callServiceAsync.upsertBatch(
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

        val response = responseFuture.get()
        response.validate()
    }
}
