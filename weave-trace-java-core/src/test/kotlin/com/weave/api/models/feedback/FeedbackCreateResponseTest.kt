// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.feedback

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.JsonValue
import com.weave.api.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class FeedbackCreateResponseTest {

    @Test
    fun create() {
        val feedbackCreateResponse =
            FeedbackCreateResponse.builder()
                .id("id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .payload(
                    FeedbackCreateResponse.Payload.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .wbUserId("wb_user_id")
                .build()

        assertThat(feedbackCreateResponse.id()).isEqualTo("id")
        assertThat(feedbackCreateResponse.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(feedbackCreateResponse.payload())
            .isEqualTo(
                FeedbackCreateResponse.Payload.builder()
                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                    .build()
            )
        assertThat(feedbackCreateResponse.wbUserId()).isEqualTo("wb_user_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val feedbackCreateResponse =
            FeedbackCreateResponse.builder()
                .id("id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .payload(
                    FeedbackCreateResponse.Payload.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .wbUserId("wb_user_id")
                .build()

        val roundtrippedFeedbackCreateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(feedbackCreateResponse),
                jacksonTypeRef<FeedbackCreateResponse>(),
            )

        assertThat(roundtrippedFeedbackCreateResponse).isEqualTo(feedbackCreateResponse)
    }
}
