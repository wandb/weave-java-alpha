// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.feedback

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class FeedbackPurgeResponseTest {

    @Test
    fun create() {
        val feedbackPurgeResponse = FeedbackPurgeResponse.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val feedbackPurgeResponse = FeedbackPurgeResponse.builder().build()

        val roundtrippedFeedbackPurgeResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(feedbackPurgeResponse),
                jacksonTypeRef<FeedbackPurgeResponse>(),
            )

        assertThat(roundtrippedFeedbackPurgeResponse).isEqualTo(feedbackPurgeResponse)
    }
}
