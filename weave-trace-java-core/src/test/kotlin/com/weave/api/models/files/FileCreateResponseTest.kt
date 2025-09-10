// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.files

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class FileCreateResponseTest {

    @Test
    fun create() {
        val fileCreateResponse = FileCreateResponse.builder().digest("digest").build()

        assertThat(fileCreateResponse.digest()).isEqualTo("digest")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val fileCreateResponse = FileCreateResponse.builder().digest("digest").build()

        val roundtrippedFileCreateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(fileCreateResponse),
                jacksonTypeRef<FileCreateResponse>(),
            )

        assertThat(roundtrippedFileCreateResponse).isEqualTo(fileCreateResponse)
    }
}
