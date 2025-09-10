// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.async

import com.google.errorprone.annotations.MustBeClosed
import com.weave.api.core.ClientOptions
import com.weave.api.core.RequestOptions
import com.weave.api.core.http.AsyncStreamResponse
import com.weave.api.core.http.HttpResponseFor
import com.weave.api.core.http.StreamResponse
import com.weave.api.models.completions.CompletionCreateParams
import com.weave.api.models.completions.CompletionCreateResponse
import com.weave.api.models.completions.CompletionCreateStreamParams
import com.weave.api.models.completions.CompletionCreateStreamResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface CompletionServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): CompletionServiceAsync

    /** Completions Create */
    fun create(params: CompletionCreateParams): CompletableFuture<CompletionCreateResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: CompletionCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CompletionCreateResponse>

    /** Completions Create Stream */
    fun createStreamStreaming(
        params: CompletionCreateStreamParams
    ): AsyncStreamResponse<List<CompletionCreateStreamResponse>> =
        createStreamStreaming(params, RequestOptions.none())

    /** @see createStreamStreaming */
    fun createStreamStreaming(
        params: CompletionCreateStreamParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AsyncStreamResponse<List<CompletionCreateStreamResponse>>

    /**
     * A view of [CompletionServiceAsync] that provides access to raw HTTP responses for each
     * method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): CompletionServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /completions/create`, but is otherwise the same as
         * [CompletionServiceAsync.create].
         */
        fun create(
            params: CompletionCreateParams
        ): CompletableFuture<HttpResponseFor<CompletionCreateResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: CompletionCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CompletionCreateResponse>>

        /**
         * Returns a raw HTTP response for `post /completions/create_stream`, but is otherwise the
         * same as [CompletionServiceAsync.createStreamStreaming].
         */
        @MustBeClosed
        fun createStreamStreaming(
            params: CompletionCreateStreamParams
        ): CompletableFuture<
            HttpResponseFor<StreamResponse<List<CompletionCreateStreamResponse>>>
        > = createStreamStreaming(params, RequestOptions.none())

        /** @see createStreamStreaming */
        @MustBeClosed
        fun createStreamStreaming(
            params: CompletionCreateStreamParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<StreamResponse<List<CompletionCreateStreamResponse>>>>
    }
}
