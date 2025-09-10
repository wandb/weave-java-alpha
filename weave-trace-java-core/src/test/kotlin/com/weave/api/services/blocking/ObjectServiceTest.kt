// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.blocking

import com.weave.api.TestServerExtension
import com.weave.api.client.okhttp.WeaveTraceOkHttpClient
import com.weave.api.core.JsonValue
import com.weave.api.models.objects.ObjectCreateParams
import com.weave.api.models.objects.ObjectDeleteParams
import com.weave.api.models.objects.ObjectQueryParams
import com.weave.api.models.objects.ObjectReadParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class ObjectServiceTest {

    @Test
    fun create() {
        val client =
            WeaveTraceOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val objectService = client.objects()

        val object_ =
            objectService.create(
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
            )

        object_.validate()
    }

    @Test
    fun delete() {
        val client =
            WeaveTraceOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val objectService = client.objects()

        val object_ =
            objectService.delete(
                ObjectDeleteParams.builder()
                    .objectId("object_id")
                    .projectId("project_id")
                    .addDigest("string")
                    .build()
            )

        object_.validate()
    }

    @Test
    fun query() {
        val client =
            WeaveTraceOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val objectService = client.objects()

        val response =
            objectService.query(
                ObjectQueryParams.builder()
                    .projectId("user/project")
                    .filter(
                        ObjectQueryParams.Filter.builder()
                            .addBaseObjectClass("Model")
                            .isOp(true)
                            .latestOnly(true)
                            .addLeafObjectClass("Model")
                            .addObjectId("my_favorite_model")
                            .build()
                    )
                    .includeStorageSize(true)
                    .limit(100L)
                    .metadataOnly(true)
                    .offset(0L)
                    .addSortBy(
                        ObjectQueryParams.SortBy.builder()
                            .direction(ObjectQueryParams.SortBy.Direction.DESC)
                            .field("created_at")
                            .build()
                    )
                    .build()
            )

        response.validate()
    }

    @Test
    fun read() {
        val client =
            WeaveTraceOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val objectService = client.objects()

        val response =
            objectService.read(
                ObjectReadParams.builder()
                    .digest("digest")
                    .objectId("object_id")
                    .projectId("project_id")
                    .metadataOnly(true)
                    .build()
            )

        response.validate()
    }
}
