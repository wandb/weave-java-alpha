// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.objects

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ObjectCreateResponseTest {

    @Test
    fun create() {
        val objectCreateResponse = ObjectCreateResponse.builder().digest("digest").build()

        assertThat(objectCreateResponse.digest()).isEqualTo("digest")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val objectCreateResponse = ObjectCreateResponse.builder().digest("digest").build()

        val roundtrippedObjectCreateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(objectCreateResponse),
                jacksonTypeRef<ObjectCreateResponse>(),
            )

        assertThat(roundtrippedObjectCreateResponse).isEqualTo(objectCreateResponse)
    }
}
