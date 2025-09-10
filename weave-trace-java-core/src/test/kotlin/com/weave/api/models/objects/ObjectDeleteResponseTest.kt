// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.objects

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ObjectDeleteResponseTest {

    @Test
    fun create() {
        val objectDeleteResponse = ObjectDeleteResponse.builder().numDeleted(0L).build()

        assertThat(objectDeleteResponse.numDeleted()).isEqualTo(0L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val objectDeleteResponse = ObjectDeleteResponse.builder().numDeleted(0L).build()

        val roundtrippedObjectDeleteResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(objectDeleteResponse),
                jacksonTypeRef<ObjectDeleteResponse>(),
            )

        assertThat(roundtrippedObjectDeleteResponse).isEqualTo(objectDeleteResponse)
    }
}
