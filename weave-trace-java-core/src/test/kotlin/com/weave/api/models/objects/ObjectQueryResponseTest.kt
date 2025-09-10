// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.objects

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.JsonValue
import com.weave.api.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ObjectQueryResponseTest {

    @Test
    fun create() {
        val objectQueryResponse =
            ObjectQueryResponse.builder()
                .addObj(
                    ObjectQueryResponse.Obj.builder()
                        .baseObjectClass("base_object_class")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .digest("digest")
                        .isLatest(0L)
                        .kind("kind")
                        .objectId("object_id")
                        .projectId("project_id")
                        .val_(JsonValue.from(mapOf<String, Any>()))
                        .versionIndex(0L)
                        .deletedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .leafObjectClass("leaf_object_class")
                        .sizeBytes(0L)
                        .wbUserId("wb_user_id")
                        .build()
                )
                .build()

        assertThat(objectQueryResponse.objs())
            .containsExactly(
                ObjectQueryResponse.Obj.builder()
                    .baseObjectClass("base_object_class")
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .digest("digest")
                    .isLatest(0L)
                    .kind("kind")
                    .objectId("object_id")
                    .projectId("project_id")
                    .val_(JsonValue.from(mapOf<String, Any>()))
                    .versionIndex(0L)
                    .deletedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .leafObjectClass("leaf_object_class")
                    .sizeBytes(0L)
                    .wbUserId("wb_user_id")
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val objectQueryResponse =
            ObjectQueryResponse.builder()
                .addObj(
                    ObjectQueryResponse.Obj.builder()
                        .baseObjectClass("base_object_class")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .digest("digest")
                        .isLatest(0L)
                        .kind("kind")
                        .objectId("object_id")
                        .projectId("project_id")
                        .val_(JsonValue.from(mapOf<String, Any>()))
                        .versionIndex(0L)
                        .deletedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .leafObjectClass("leaf_object_class")
                        .sizeBytes(0L)
                        .wbUserId("wb_user_id")
                        .build()
                )
                .build()

        val roundtrippedObjectQueryResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(objectQueryResponse),
                jacksonTypeRef<ObjectQueryResponse>(),
            )

        assertThat(roundtrippedObjectQueryResponse).isEqualTo(objectQueryResponse)
    }
}
