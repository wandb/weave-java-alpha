// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.feedback

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.JsonValue
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class FeedbackQueryResponseTest {

    @Test
    fun create() {
        val feedbackQueryResponse =
            FeedbackQueryResponse.builder()
                .addResult(
                    FeedbackQueryResponse.Result.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .build()

        assertThat(feedbackQueryResponse.result())
            .containsExactly(
                FeedbackQueryResponse.Result.builder()
                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val feedbackQueryResponse =
            FeedbackQueryResponse.builder()
                .addResult(
                    FeedbackQueryResponse.Result.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .build()

        val roundtrippedFeedbackQueryResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(feedbackQueryResponse),
                jacksonTypeRef<FeedbackQueryResponse>(),
            )

        assertThat(roundtrippedFeedbackQueryResponse).isEqualTo(feedbackQueryResponse)
    }
}
