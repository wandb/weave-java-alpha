// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.async

import com.weave.api.TestServerExtension
import com.weave.api.client.okhttp.WeaveTraceOkHttpClientAsync
import com.weave.api.models.refs.RefReadBatchParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class RefServiceAsyncTest {

    @Test
    fun readBatch() {
        val client =
            WeaveTraceOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val refServiceAsync = client.refs()

        val responseFuture =
            refServiceAsync.readBatch(RefReadBatchParams.builder().addRef("string").build())

        val response = responseFuture.get()
        response.validate()
    }
}
