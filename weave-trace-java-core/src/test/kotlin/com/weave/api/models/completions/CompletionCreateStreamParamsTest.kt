// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.completions

import com.weave.api.core.JsonValue
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CompletionCreateStreamParamsTest {

    @Test
    fun create() {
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
                        CompletionCreateStreamParams.Inputs.ResponseFormat.UnionMember0.builder()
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
    }

    @Test
    fun body() {
        val params =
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

        val body = params._body()

        assertThat(body.inputs())
            .isEqualTo(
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
                        CompletionCreateStreamParams.Inputs.ResponseFormat.UnionMember0.builder()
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
        assertThat(body.projectId()).isEqualTo("project_id")
        assertThat(body.trackLlmCall()).contains(true)
        assertThat(body.wbUserId()).contains("wb_user_id")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            CompletionCreateStreamParams.builder()
                .inputs(CompletionCreateStreamParams.Inputs.builder().model("model").build())
                .projectId("project_id")
                .build()

        val body = params._body()

        assertThat(body.inputs())
            .isEqualTo(CompletionCreateStreamParams.Inputs.builder().model("model").build())
        assertThat(body.projectId()).isEqualTo("project_id")
    }
}
