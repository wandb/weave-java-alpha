// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.async

import com.google.errorprone.annotations.MustBeClosed
import com.weave.api.core.ClientOptions
import com.weave.api.core.RequestOptions
import com.weave.api.core.http.AsyncStreamResponse
import com.weave.api.core.http.HttpResponseFor
import com.weave.api.core.http.StreamResponse
import com.weave.api.models.calls.CallDeleteParams
import com.weave.api.models.calls.CallDeleteResponse
import com.weave.api.models.calls.CallEndParams
import com.weave.api.models.calls.CallEndResponse
import com.weave.api.models.calls.CallQueryStatsParams
import com.weave.api.models.calls.CallQueryStatsResponse
import com.weave.api.models.calls.CallReadParams
import com.weave.api.models.calls.CallReadResponse
import com.weave.api.models.calls.CallStartParams
import com.weave.api.models.calls.CallStartResponse
import com.weave.api.models.calls.CallStreamQueryParams
import com.weave.api.models.calls.CallStreamQueryResponse
import com.weave.api.models.calls.CallUpdateParams
import com.weave.api.models.calls.CallUpdateResponse
import com.weave.api.models.calls.CallUpsertBatchParams
import com.weave.api.models.calls.CallUpsertBatchResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface CallServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): CallServiceAsync

    /** Call Update */
    fun update(params: CallUpdateParams): CompletableFuture<CallUpdateResponse> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: CallUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CallUpdateResponse>

    /** Calls Delete */
    fun delete(params: CallDeleteParams): CompletableFuture<CallDeleteResponse> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: CallDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CallDeleteResponse>

    /** Call End */
    fun end(params: CallEndParams): CompletableFuture<CallEndResponse> =
        end(params, RequestOptions.none())

    /** @see end */
    fun end(
        params: CallEndParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CallEndResponse>

    /** Calls Query Stats */
    fun queryStats(params: CallQueryStatsParams): CompletableFuture<CallQueryStatsResponse> =
        queryStats(params, RequestOptions.none())

    /** @see queryStats */
    fun queryStats(
        params: CallQueryStatsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CallQueryStatsResponse>

    /** Call Read */
    fun read(params: CallReadParams): CompletableFuture<CallReadResponse> =
        read(params, RequestOptions.none())

    /** @see read */
    fun read(
        params: CallReadParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CallReadResponse>

    /** Call Start */
    fun start(params: CallStartParams): CompletableFuture<CallStartResponse> =
        start(params, RequestOptions.none())

    /** @see start */
    fun start(
        params: CallStartParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CallStartResponse>

    /** Calls Query Stream */
    fun streamQueryStreaming(
        params: CallStreamQueryParams
    ): AsyncStreamResponse<List<CallStreamQueryResponse>> =
        streamQueryStreaming(params, RequestOptions.none())

    /** @see streamQueryStreaming */
    fun streamQueryStreaming(
        params: CallStreamQueryParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AsyncStreamResponse<List<CallStreamQueryResponse>>

    /** Call Start Batch */
    fun upsertBatch(params: CallUpsertBatchParams): CompletableFuture<CallUpsertBatchResponse> =
        upsertBatch(params, RequestOptions.none())

    /** @see upsertBatch */
    fun upsertBatch(
        params: CallUpsertBatchParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CallUpsertBatchResponse>

    /** A view of [CallServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): CallServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /call/update`, but is otherwise the same as
         * [CallServiceAsync.update].
         */
        fun update(
            params: CallUpdateParams
        ): CompletableFuture<HttpResponseFor<CallUpdateResponse>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: CallUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CallUpdateResponse>>

        /**
         * Returns a raw HTTP response for `post /calls/delete`, but is otherwise the same as
         * [CallServiceAsync.delete].
         */
        fun delete(
            params: CallDeleteParams
        ): CompletableFuture<HttpResponseFor<CallDeleteResponse>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: CallDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CallDeleteResponse>>

        /**
         * Returns a raw HTTP response for `post /call/end`, but is otherwise the same as
         * [CallServiceAsync.end].
         */
        fun end(params: CallEndParams): CompletableFuture<HttpResponseFor<CallEndResponse>> =
            end(params, RequestOptions.none())

        /** @see end */
        fun end(
            params: CallEndParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CallEndResponse>>

        /**
         * Returns a raw HTTP response for `post /calls/query_stats`, but is otherwise the same as
         * [CallServiceAsync.queryStats].
         */
        fun queryStats(
            params: CallQueryStatsParams
        ): CompletableFuture<HttpResponseFor<CallQueryStatsResponse>> =
            queryStats(params, RequestOptions.none())

        /** @see queryStats */
        fun queryStats(
            params: CallQueryStatsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CallQueryStatsResponse>>

        /**
         * Returns a raw HTTP response for `post /call/read`, but is otherwise the same as
         * [CallServiceAsync.read].
         */
        fun read(params: CallReadParams): CompletableFuture<HttpResponseFor<CallReadResponse>> =
            read(params, RequestOptions.none())

        /** @see read */
        fun read(
            params: CallReadParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CallReadResponse>>

        /**
         * Returns a raw HTTP response for `post /call/start`, but is otherwise the same as
         * [CallServiceAsync.start].
         */
        fun start(params: CallStartParams): CompletableFuture<HttpResponseFor<CallStartResponse>> =
            start(params, RequestOptions.none())

        /** @see start */
        fun start(
            params: CallStartParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CallStartResponse>>

        /**
         * Returns a raw HTTP response for `post /calls/stream_query`, but is otherwise the same as
         * [CallServiceAsync.streamQueryStreaming].
         */
        @MustBeClosed
        fun streamQueryStreaming(
            params: CallStreamQueryParams
        ): CompletableFuture<HttpResponseFor<StreamResponse<List<CallStreamQueryResponse>>>> =
            streamQueryStreaming(params, RequestOptions.none())

        /** @see streamQueryStreaming */
        @MustBeClosed
        fun streamQueryStreaming(
            params: CallStreamQueryParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<StreamResponse<List<CallStreamQueryResponse>>>>

        /**
         * Returns a raw HTTP response for `post /call/upsert_batch`, but is otherwise the same as
         * [CallServiceAsync.upsertBatch].
         */
        fun upsertBatch(
            params: CallUpsertBatchParams
        ): CompletableFuture<HttpResponseFor<CallUpsertBatchResponse>> =
            upsertBatch(params, RequestOptions.none())

        /** @see upsertBatch */
        fun upsertBatch(
            params: CallUpsertBatchParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CallUpsertBatchResponse>>
    }
}
