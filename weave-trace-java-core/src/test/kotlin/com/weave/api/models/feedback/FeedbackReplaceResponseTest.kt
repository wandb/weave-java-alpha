// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.feedback

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.JsonValue
import com.weave.api.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class FeedbackReplaceResponseTest {

    @Test
    fun create() {
        val feedbackReplaceResponse =
            FeedbackReplaceResponse.builder()
                .id("id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .payload(
                    FeedbackReplaceResponse.Payload.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .wbUserId("wb_user_id")
                .build()

        assertThat(feedbackReplaceResponse.id()).isEqualTo("id")
        assertThat(feedbackReplaceResponse.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(feedbackReplaceResponse.payload())
            .isEqualTo(
                FeedbackReplaceResponse.Payload.builder()
                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                    .build()
            )
        assertThat(feedbackReplaceResponse.wbUserId()).isEqualTo("wb_user_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val feedbackReplaceResponse =
            FeedbackReplaceResponse.builder()
                .id("id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .payload(
                    FeedbackReplaceResponse.Payload.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .wbUserId("wb_user_id")
                .build()

        val roundtrippedFeedbackReplaceResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(feedbackReplaceResponse),
                jacksonTypeRef<FeedbackReplaceResponse>(),
            )

        assertThat(roundtrippedFeedbackReplaceResponse).isEqualTo(feedbackReplaceResponse)
    }
}
