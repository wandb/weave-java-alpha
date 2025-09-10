// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.async

import com.weave.api.TestServerExtension
import com.weave.api.client.okhttp.WeaveTraceOkHttpClientAsync
import com.weave.api.core.JsonValue
import com.weave.api.models.objects.ObjectCreateParams
import com.weave.api.models.objects.ObjectDeleteParams
import com.weave.api.models.objects.ObjectQueryParams
import com.weave.api.models.objects.ObjectReadParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class ObjectServiceAsyncTest {

    @Test
    fun create() {
        val client =
            WeaveTraceOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val objectServiceAsync = client.objects()

        val objectFuture =
            objectServiceAsync.create(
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

        val object_ = objectFuture.get()
        object_.validate()
    }

    @Test
    fun delete() {
        val client =
            WeaveTraceOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val objectServiceAsync = client.objects()

        val objectFuture =
            objectServiceAsync.delete(
                ObjectDeleteParams.builder()
                    .objectId("object_id")
                    .projectId("project_id")
                    .addDigest("string")
                    .build()
            )

        val object_ = objectFuture.get()
        object_.validate()
    }

    @Test
    fun query() {
        val client =
            WeaveTraceOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val objectServiceAsync = client.objects()

        val responseFuture =
            objectServiceAsync.query(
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

        val response = responseFuture.get()
        response.validate()
    }

    @Test
    fun read() {
        val client =
            WeaveTraceOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val objectServiceAsync = client.objects()

        val responseFuture =
            objectServiceAsync.read(
                ObjectReadParams.builder()
                    .digest("digest")
                    .objectId("object_id")
                    .projectId("project_id")
                    .metadataOnly(true)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }
}
