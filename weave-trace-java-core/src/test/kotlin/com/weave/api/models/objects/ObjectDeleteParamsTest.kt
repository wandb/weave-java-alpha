// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.objects

import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ObjectDeleteParamsTest {

    @Test
    fun create() {
        ObjectDeleteParams.builder()
            .objectId("object_id")
            .projectId("project_id")
            .addDigest("string")
            .build()
    }

    @Test
    fun body() {
        val params =
            ObjectDeleteParams.builder()
                .objectId("object_id")
                .projectId("project_id")
                .addDigest("string")
                .build()

        val body = params._body()

        assertThat(body.objectId()).isEqualTo("object_id")
        assertThat(body.projectId()).isEqualTo("project_id")
        assertThat(body.digests().getOrNull()).containsExactly("string")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            ObjectDeleteParams.builder().objectId("object_id").projectId("project_id").build()

        val body = params._body()

        assertThat(body.objectId()).isEqualTo("object_id")
        assertThat(body.projectId()).isEqualTo("project_id")
    }
}
