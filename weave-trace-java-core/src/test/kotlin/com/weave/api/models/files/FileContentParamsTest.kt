// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.files

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class FileContentParamsTest {

    @Test
    fun create() {
        FileContentParams.builder().digest("digest").projectId("project_id").build()
    }

    @Test
    fun body() {
        val params = FileContentParams.builder().digest("digest").projectId("project_id").build()

        val body = params._body()

        assertThat(body.digest()).isEqualTo("digest")
        assertThat(body.projectId()).isEqualTo("project_id")
    }
}
