// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.async

import com.weave.api.TestServerExtension
import com.weave.api.client.okhttp.WeaveTraceOkHttpClientAsync
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class ServiceServiceAsyncTest {

    @Test
    fun healthCheck() {
        val client =
            WeaveTraceOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val serviceServiceAsync = client.services()

        val responseFuture = serviceServiceAsync.healthCheck()

        val response = responseFuture.get()
        response.validate()
    }

    @Test
    fun serverInfo() {
        val client =
            WeaveTraceOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val serviceServiceAsync = client.services()

        val serverInfoResFuture = serviceServiceAsync.serverInfo()

        val serverInfoRes = serverInfoResFuture.get()
        serverInfoRes.validate()
    }
}
