// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services

import com.github.tomakehurst.wiremock.client.WireMock.anyUrl
import com.github.tomakehurst.wiremock.client.WireMock.post
import com.github.tomakehurst.wiremock.client.WireMock.status
import com.github.tomakehurst.wiremock.client.WireMock.stubFor
import com.github.tomakehurst.wiremock.junit5.WireMockRuntimeInfo
import com.github.tomakehurst.wiremock.junit5.WireMockTest
import com.weave.api.client.WeaveTraceClient
import com.weave.api.client.okhttp.WeaveTraceOkHttpClient
import com.weave.api.core.JsonValue
import com.weave.api.core.http.Headers
import com.weave.api.core.jsonMapper
import com.weave.api.errors.BadRequestException
import com.weave.api.errors.InternalServerException
import com.weave.api.errors.NotFoundException
import com.weave.api.errors.PermissionDeniedException
import com.weave.api.errors.RateLimitException
import com.weave.api.errors.UnauthorizedException
import com.weave.api.errors.UnexpectedStatusCodeException
import com.weave.api.errors.UnprocessableEntityException
import com.weave.api.errors.WeaveTraceException
import com.weave.api.models.objects.ObjectCreateParams
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.entry
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.parallel.ResourceLock

@WireMockTest
@ResourceLock("https://github.com/wiremock/wiremock/issues/169")
internal class ErrorHandlingTest {

    companion object {

        private val ERROR_JSON: JsonValue = JsonValue.from(mapOf("errorProperty" to "42"))

        private val ERROR_JSON_BYTES: ByteArray = jsonMapper().writeValueAsBytes(ERROR_JSON)

        private const val HEADER_NAME: String = "Error-Header"

        private const val HEADER_VALUE: String = "42"

        private const val NOT_JSON: String = "Not JSON"
    }

    private lateinit var client: WeaveTraceClient

    @BeforeEach
    fun beforeEach(wmRuntimeInfo: WireMockRuntimeInfo) {
        client =
            WeaveTraceOkHttpClient.builder()
                .baseUrl(wmRuntimeInfo.httpBaseUrl)
                .username("My Username")
                .password("My Password")
                .build()
    }

    @Test
    fun objectsCreate400() {
        val objectService = client.objects()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(400).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<BadRequestException> {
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
            }

        assertThat(e.statusCode()).isEqualTo(400)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun objectsCreate400WithRawResponse() {
        val objectService = client.objects().withRawResponse()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(400).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<BadRequestException> {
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
            }

        assertThat(e.statusCode()).isEqualTo(400)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun objectsCreate401() {
        val objectService = client.objects()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(401).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<UnauthorizedException> {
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
            }

        assertThat(e.statusCode()).isEqualTo(401)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun objectsCreate401WithRawResponse() {
        val objectService = client.objects().withRawResponse()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(401).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<UnauthorizedException> {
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
            }

        assertThat(e.statusCode()).isEqualTo(401)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun objectsCreate403() {
        val objectService = client.objects()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(403).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<PermissionDeniedException> {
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
            }

        assertThat(e.statusCode()).isEqualTo(403)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun objectsCreate403WithRawResponse() {
        val objectService = client.objects().withRawResponse()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(403).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<PermissionDeniedException> {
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
            }

        assertThat(e.statusCode()).isEqualTo(403)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun objectsCreate404() {
        val objectService = client.objects()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(404).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<NotFoundException> {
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
            }

        assertThat(e.statusCode()).isEqualTo(404)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun objectsCreate404WithRawResponse() {
        val objectService = client.objects().withRawResponse()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(404).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<NotFoundException> {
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
            }

        assertThat(e.statusCode()).isEqualTo(404)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun objectsCreate422() {
        val objectService = client.objects()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(422).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<UnprocessableEntityException> {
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
            }

        assertThat(e.statusCode()).isEqualTo(422)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun objectsCreate422WithRawResponse() {
        val objectService = client.objects().withRawResponse()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(422).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<UnprocessableEntityException> {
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
            }

        assertThat(e.statusCode()).isEqualTo(422)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun objectsCreate429() {
        val objectService = client.objects()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(429).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<RateLimitException> {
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
            }

        assertThat(e.statusCode()).isEqualTo(429)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun objectsCreate429WithRawResponse() {
        val objectService = client.objects().withRawResponse()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(429).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<RateLimitException> {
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
            }

        assertThat(e.statusCode()).isEqualTo(429)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun objectsCreate500() {
        val objectService = client.objects()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(500).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<InternalServerException> {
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
            }

        assertThat(e.statusCode()).isEqualTo(500)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun objectsCreate500WithRawResponse() {
        val objectService = client.objects().withRawResponse()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(500).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<InternalServerException> {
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
            }

        assertThat(e.statusCode()).isEqualTo(500)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun objectsCreate999() {
        val objectService = client.objects()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(999).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<UnexpectedStatusCodeException> {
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
            }

        assertThat(e.statusCode()).isEqualTo(999)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun objectsCreate999WithRawResponse() {
        val objectService = client.objects().withRawResponse()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(999).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<UnexpectedStatusCodeException> {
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
            }

        assertThat(e.statusCode()).isEqualTo(999)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun objectsCreateInvalidJsonBody() {
        val objectService = client.objects()
        stubFor(
            post(anyUrl())
                .willReturn(status(200).withHeader(HEADER_NAME, HEADER_VALUE).withBody(NOT_JSON))
        )

        val e =
            assertThrows<WeaveTraceException> {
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
            }

        assertThat(e).hasMessage("Error reading response")
    }

    private fun Headers.toMap(): Map<String, List<String>> =
        mutableMapOf<String, List<String>>().also { map ->
            names().forEach { map[it] = values(it) }
        }
}
