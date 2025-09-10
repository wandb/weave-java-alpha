// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.objects

import com.weave.api.core.JsonValue
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ObjectCreateParamsTest {

    @Test
    fun create() {
        ObjectCreateParams.builder()
            .obj(
                ObjectCreateParams.Obj.builder()
                    .objectId("object_id")
                    .projectId("project_id")
                    .val_(JsonValue.from(mapOf<String, Any>()))
                    .builtinObjectClass("builtin_object_class")
                    .setBaseObjectClass("set_base_object_class")
                    .wbUserId("wb_user_id")
                    .build()
            )
            .build()
    }

    @Test
    fun body() {
        val params =
            ObjectCreateParams.builder()
                .obj(
                    ObjectCreateParams.Obj.builder()
                        .objectId("object_id")
                        .projectId("project_id")
                        .val_(JsonValue.from(mapOf<String, Any>()))
                        .builtinObjectClass("builtin_object_class")
                        .setBaseObjectClass("set_base_object_class")
                        .wbUserId("wb_user_id")
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.obj())
            .isEqualTo(
                ObjectCreateParams.Obj.builder()
                    .objectId("object_id")
                    .projectId("project_id")
                    .val_(JsonValue.from(mapOf<String, Any>()))
                    .builtinObjectClass("builtin_object_class")
                    .setBaseObjectClass("set_base_object_class")
                    .wbUserId("wb_user_id")
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            ObjectCreateParams.builder()
                .obj(
                    ObjectCreateParams.Obj.builder()
                        .objectId("object_id")
                        .projectId("project_id")
                        .val_(JsonValue.from(mapOf<String, Any>()))
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.obj())
            .isEqualTo(
                ObjectCreateParams.Obj.builder()
                    .objectId("object_id")
                    .projectId("project_id")
                    .val_(JsonValue.from(mapOf<String, Any>()))
                    .build()
            )
    }
}
