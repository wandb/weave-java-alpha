// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.async

import com.weave.api.TestServerExtension
import com.weave.api.client.okhttp.WeaveTraceOkHttpClientAsync
import com.weave.api.models.threads.ThreadStreamQueryParams
import java.time.OffsetDateTime
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class ThreadServiceAsyncTest {

    @Disabled("Prism doesn't support application/jsonl responses")
    @Test
    fun streamQueryStreaming() {
        val client =
            WeaveTraceOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .username("My Username")
                .password("My Password")
                .build()
        val threadServiceAsync = client.threads()

        val responseStreamResponse =
            threadServiceAsync.streamQueryStreaming(
                ThreadStreamQueryParams.builder()
                    .projectId("my_entity/my_project")
                    .filter(
                        ThreadStreamQueryParams.Filter.builder()
                            .afterDatetime(OffsetDateTime.parse("2024-01-01T00:00:00Z"))
                            .beforeDatetime(OffsetDateTime.parse("2024-12-31T23:59:59Z"))
                            .threadIds(listOf("thread_1", "thread_2", "my_thread_id"))
                            .build()
                    )
                    .limit(0L)
                    .offset(0L)
                    .addSortBy(
                        ThreadStreamQueryParams.SortBy.builder()
                            .direction(ThreadStreamQueryParams.SortBy.Direction.DESC)
                            .field("last_updated")
                            .build()
                    )
                    .build()
            )

        val onCompleteFuture =
            responseStreamResponse
                .subscribe { response -> response.forEach { it.validate() } }
                .onCompleteFuture()
        onCompleteFuture.get()
    }
}
