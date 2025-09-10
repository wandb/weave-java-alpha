// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.async

import com.weave.api.core.ClientOptions
import com.weave.api.core.RequestOptions
import com.weave.api.core.http.HttpResponseFor
import com.weave.api.models.refs.RefReadBatchParams
import com.weave.api.models.refs.RefReadBatchResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface RefServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): RefServiceAsync

    /** Refs Read Batch */
    fun readBatch(params: RefReadBatchParams): CompletableFuture<RefReadBatchResponse> =
        readBatch(params, RequestOptions.none())

    /** @see readBatch */
    fun readBatch(
        params: RefReadBatchParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RefReadBatchResponse>

    /** A view of [RefServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): RefServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /refs/read_batch`, but is otherwise the same as
         * [RefServiceAsync.readBatch].
         */
        fun readBatch(
            params: RefReadBatchParams
        ): CompletableFuture<HttpResponseFor<RefReadBatchResponse>> =
            readBatch(params, RequestOptions.none())

        /** @see readBatch */
        fun readBatch(
            params: RefReadBatchParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RefReadBatchResponse>>
    }
}
