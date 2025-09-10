// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.async

import com.google.errorprone.annotations.MustBeClosed
import com.weave.api.core.ClientOptions
import com.weave.api.core.RequestOptions
import com.weave.api.core.http.AsyncStreamResponse
import com.weave.api.core.http.HttpResponseFor
import com.weave.api.core.http.StreamResponse
import com.weave.api.models.threads.ThreadStreamQueryParams
import com.weave.api.models.threads.ThreadStreamQueryResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface ThreadServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ThreadServiceAsync

    /** Threads Query Stream */
    fun streamQueryStreaming(
        params: ThreadStreamQueryParams
    ): AsyncStreamResponse<List<ThreadStreamQueryResponse>> =
        streamQueryStreaming(params, RequestOptions.none())

    /** @see streamQueryStreaming */
    fun streamQueryStreaming(
        params: ThreadStreamQueryParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AsyncStreamResponse<List<ThreadStreamQueryResponse>>

    /**
     * A view of [ThreadServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ThreadServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /threads/stream_query`, but is otherwise the same
         * as [ThreadServiceAsync.streamQueryStreaming].
         */
        @MustBeClosed
        fun streamQueryStreaming(
            params: ThreadStreamQueryParams
        ): CompletableFuture<HttpResponseFor<StreamResponse<List<ThreadStreamQueryResponse>>>> =
            streamQueryStreaming(params, RequestOptions.none())

        /** @see streamQueryStreaming */
        @MustBeClosed
        fun streamQueryStreaming(
            params: ThreadStreamQueryParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<StreamResponse<List<ThreadStreamQueryResponse>>>>
    }
}
