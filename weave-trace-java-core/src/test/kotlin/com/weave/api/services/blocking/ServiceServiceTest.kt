// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.blocking

import com.weave.api.TestServerExtension
import com.weave.api.client.okhttp.WeaveTraceOkHttpClient
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class ServiceServiceTest {

    @Test
    fun healthCheck() {
        val client =
            WeaveTraceOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val serviceService = client.services()

        val response = serviceService.healthCheck()

        response.validate()
    }

    @Test
    fun serverInfo() {
        val client =
            WeaveTraceOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val serviceService = client.services()

        val serverInfoRes = serviceService.serverInfo()

        serverInfoRes.validate()
    }
}
