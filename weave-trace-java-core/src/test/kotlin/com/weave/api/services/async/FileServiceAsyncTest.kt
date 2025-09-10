// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.async

import com.github.tomakehurst.wiremock.client.WireMock.anyUrl
import com.github.tomakehurst.wiremock.client.WireMock.ok
import com.github.tomakehurst.wiremock.client.WireMock.post
import com.github.tomakehurst.wiremock.client.WireMock.stubFor
import com.github.tomakehurst.wiremock.junit5.WireMockRuntimeInfo
import com.github.tomakehurst.wiremock.junit5.WireMockTest
import com.weave.api.TestServerExtension
import com.weave.api.client.okhttp.WeaveTraceOkHttpClientAsync
import com.weave.api.models.files.FileContentParams
import com.weave.api.models.files.FileCreateParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.junit.jupiter.api.parallel.ResourceLock

@ExtendWith(TestServerExtension::class)
@WireMockTest
@ResourceLock("https://github.com/wiremock/wiremock/issues/169")
internal class FileServiceAsyncTest {

    @Test
    fun create() {
        val client =
            WeaveTraceOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val fileServiceAsync = client.files()

        val fileFuture =
            fileServiceAsync.create(
                FileCreateParams.builder()
                    .file("some content".byteInputStream())
                    .projectId("project_id")
                    .build()
            )

        val file = fileFuture.get()
        file.validate()
    }

    @Test
    fun content(wmRuntimeInfo: WireMockRuntimeInfo) {
        val client =
            WeaveTraceOkHttpClientAsync.builder()
                .baseUrl(wmRuntimeInfo.httpBaseUrl)
                .username("My Username")
                .password("My Password")
                .build()
        val fileServiceAsync = client.files()
        stubFor(post(anyUrl()).willReturn(ok().withBody("abc")))

        val responseFuture =
            fileServiceAsync.content(
                FileContentParams.builder().digest("digest").projectId("project_id").build()
            )

        val response = responseFuture.get()
        assertThat(response.body()).hasContent("abc")
    }
}
