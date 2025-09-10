// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.weave.api.core.ClientOptions
import com.weave.api.core.RequestOptions
import com.weave.api.core.http.HttpResponseFor
import com.weave.api.models.refs.RefReadBatchParams
import com.weave.api.models.refs.RefReadBatchResponse
import java.util.function.Consumer

interface RefService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): RefService

    /** Refs Read Batch */
    fun readBatch(params: RefReadBatchParams): RefReadBatchResponse =
        readBatch(params, RequestOptions.none())

    /** @see readBatch */
    fun readBatch(
        params: RefReadBatchParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RefReadBatchResponse

    /** A view of [RefService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): RefService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /refs/read_batch`, but is otherwise the same as
         * [RefService.readBatch].
         */
        @MustBeClosed
        fun readBatch(params: RefReadBatchParams): HttpResponseFor<RefReadBatchResponse> =
            readBatch(params, RequestOptions.none())

        /** @see readBatch */
        @MustBeClosed
        fun readBatch(
            params: RefReadBatchParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RefReadBatchResponse>
    }
}
