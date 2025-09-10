// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.async

import com.weave.api.TestServerExtension
import com.weave.api.client.okhttp.WeaveTraceOkHttpClientAsync
import com.weave.api.core.JsonValue
import com.weave.api.models.completions.CompletionCreateParams
import com.weave.api.models.completions.CompletionCreateStreamParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class CompletionServiceAsyncTest {

    @Test
    fun create() {
        val client =
            WeaveTraceOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val completionServiceAsync = client.completions()

        val completionFuture =
            completionServiceAsync.create(
                CompletionCreateParams.builder()
                    .inputs(
                        CompletionCreateParams.Inputs.builder()
                            .model("model")
                            .apiVersion("api_version")
                            .extraHeaders(
                                CompletionCreateParams.Inputs.ExtraHeaders.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
                            .frequencyPenalty(0.0)
                            .functionCall("function_call")
                            .addFunction(JsonValue.from(mapOf<String, Any>()))
                            .logitBias(
                                CompletionCreateParams.Inputs.LogitBias.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
                            .logprobs(true)
                            .maxCompletionTokens(0L)
                            .maxTokens(0L)
                            .addMessage(JsonValue.from(mapOf<String, Any>()))
                            .addModality(JsonValue.from(mapOf<String, Any>()))
                            .n(0L)
                            .parallelToolCalls(true)
                            .presencePenalty(0.0)
                            .responseFormat(
                                CompletionCreateParams.Inputs.ResponseFormat.UnionMember0.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
                            .seed(0L)
                            .stop("string")
                            .stream(true)
                            .temperature(0.0)
                            .timeout(0.0)
                            .toolChoice("string")
                            .addTool(JsonValue.from(mapOf<String, Any>()))
                            .topLogprobs(0L)
                            .topP(0.0)
                            .user("user")
                            .build()
                    )
                    .projectId("project_id")
                    .trackLlmCall(true)
                    .wbUserId("wb_user_id")
                    .build()
            )

        val completion = completionFuture.get()
        completion.validate()
    }

    @Disabled("Prism doesn't support application/jsonl responses")
    @Test
    fun createStreamStreaming() {
        val client =
            WeaveTraceOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val completionServiceAsync = client.completions()

        val responseStreamResponse =
            completionServiceAsync.createStreamStreaming(
                CompletionCreateStreamParams.builder()
                    .inputs(
                        CompletionCreateStreamParams.Inputs.builder()
                            .model("model")
                            .apiVersion("api_version")
                            .extraHeaders(
                                CompletionCreateStreamParams.Inputs.ExtraHeaders.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
                            .frequencyPenalty(0.0)
                            .functionCall("function_call")
                            .addFunction(JsonValue.from(mapOf<String, Any>()))
                            .logitBias(
                                CompletionCreateStreamParams.Inputs.LogitBias.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
                            .logprobs(true)
                            .maxCompletionTokens(0L)
                            .maxTokens(0L)
                            .addMessage(JsonValue.from(mapOf<String, Any>()))
                            .addModality(JsonValue.from(mapOf<String, Any>()))
                            .n(0L)
                            .parallelToolCalls(true)
                            .presencePenalty(0.0)
                            .responseFormat(
                                CompletionCreateStreamParams.Inputs.ResponseFormat.UnionMember0
                                    .builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
                            .seed(0L)
                            .stop("string")
                            .stream(true)
                            .temperature(0.0)
                            .timeout(0.0)
                            .toolChoice("string")
                            .addTool(JsonValue.from(mapOf<String, Any>()))
                            .topLogprobs(0L)
                            .topP(0.0)
                            .user("user")
                            .build()
                    )
                    .projectId("project_id")
                    .trackLlmCall(true)
                    .wbUserId("wb_user_id")
                    .build()
            )

        val onCompleteFuture =
            responseStreamResponse
                .subscribe { response -> response.forEach { it.validate() } }
                .onCompleteFuture()
        onCompleteFuture.get()
    }
}
