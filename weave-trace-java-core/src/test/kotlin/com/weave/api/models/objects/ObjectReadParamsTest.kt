// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.objects

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ObjectReadParamsTest {

    @Test
    fun create() {
        ObjectReadParams.builder()
            .digest("digest")
            .objectId("object_id")
            .projectId("project_id")
            .metadataOnly(true)
            .build()
    }

    @Test
    fun body() {
        val params =
            ObjectReadParams.builder()
                .digest("digest")
                .objectId("object_id")
                .projectId("project_id")
                .metadataOnly(true)
                .build()

        val body = params._body()

        assertThat(body.digest()).isEqualTo("digest")
        assertThat(body.objectId()).isEqualTo("object_id")
        assertThat(body.projectId()).isEqualTo("project_id")
        assertThat(body.metadataOnly()).contains(true)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            ObjectReadParams.builder()
                .digest("digest")
                .objectId("object_id")
                .projectId("project_id")
                .build()

        val body = params._body()

        assertThat(body.digest()).isEqualTo("digest")
        assertThat(body.objectId()).isEqualTo("object_id")
        assertThat(body.projectId()).isEqualTo("project_id")
    }
}
