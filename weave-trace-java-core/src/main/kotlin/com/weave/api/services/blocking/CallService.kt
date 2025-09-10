// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.weave.api.core.ClientOptions
import com.weave.api.core.RequestOptions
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
import java.util.function.Consumer

interface CallService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): CallService

    /** Call Update */
    fun update(params: CallUpdateParams): CallUpdateResponse = update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: CallUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CallUpdateResponse

    /** Calls Delete */
    fun delete(params: CallDeleteParams): CallDeleteResponse = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: CallDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CallDeleteResponse

    /** Call End */
    fun end(params: CallEndParams): CallEndResponse = end(params, RequestOptions.none())

    /** @see end */
    fun end(
        params: CallEndParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CallEndResponse

    /** Calls Query Stats */
    fun queryStats(params: CallQueryStatsParams): CallQueryStatsResponse =
        queryStats(params, RequestOptions.none())

    /** @see queryStats */
    fun queryStats(
        params: CallQueryStatsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CallQueryStatsResponse

    /** Call Read */
    fun read(params: CallReadParams): CallReadResponse = read(params, RequestOptions.none())

    /** @see read */
    fun read(
        params: CallReadParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CallReadResponse

    /** Call Start */
    fun start(params: CallStartParams): CallStartResponse = start(params, RequestOptions.none())

    /** @see start */
    fun start(
        params: CallStartParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CallStartResponse

    /** Calls Query Stream */
    @MustBeClosed
    fun streamQueryStreaming(
        params: CallStreamQueryParams
    ): StreamResponse<List<CallStreamQueryResponse>> =
        streamQueryStreaming(params, RequestOptions.none())

    /** @see streamQueryStreaming */
    @MustBeClosed
    fun streamQueryStreaming(
        params: CallStreamQueryParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): StreamResponse<List<CallStreamQueryResponse>>

    /** Call Start Batch */
    fun upsertBatch(params: CallUpsertBatchParams): CallUpsertBatchResponse =
        upsertBatch(params, RequestOptions.none())

    /** @see upsertBatch */
    fun upsertBatch(
        params: CallUpsertBatchParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CallUpsertBatchResponse

    /** A view of [CallService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): CallService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /call/update`, but is otherwise the same as
         * [CallService.update].
         */
        @MustBeClosed
        fun update(params: CallUpdateParams): HttpResponseFor<CallUpdateResponse> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: CallUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CallUpdateResponse>

        /**
         * Returns a raw HTTP response for `post /calls/delete`, but is otherwise the same as
         * [CallService.delete].
         */
        @MustBeClosed
        fun delete(params: CallDeleteParams): HttpResponseFor<CallDeleteResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: CallDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CallDeleteResponse>

        /**
         * Returns a raw HTTP response for `post /call/end`, but is otherwise the same as
         * [CallService.end].
         */
        @MustBeClosed
        fun end(params: CallEndParams): HttpResponseFor<CallEndResponse> =
            end(params, RequestOptions.none())

        /** @see end */
        @MustBeClosed
        fun end(
            params: CallEndParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CallEndResponse>

        /**
         * Returns a raw HTTP response for `post /calls/query_stats`, but is otherwise the same as
         * [CallService.queryStats].
         */
        @MustBeClosed
        fun queryStats(params: CallQueryStatsParams): HttpResponseFor<CallQueryStatsResponse> =
            queryStats(params, RequestOptions.none())

        /** @see queryStats */
        @MustBeClosed
        fun queryStats(
            params: CallQueryStatsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CallQueryStatsResponse>

        /**
         * Returns a raw HTTP response for `post /call/read`, but is otherwise the same as
         * [CallService.read].
         */
        @MustBeClosed
        fun read(params: CallReadParams): HttpResponseFor<CallReadResponse> =
            read(params, RequestOptions.none())

        /** @see read */
        @MustBeClosed
        fun read(
            params: CallReadParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CallReadResponse>

        /**
         * Returns a raw HTTP response for `post /call/start`, but is otherwise the same as
         * [CallService.start].
         */
        @MustBeClosed
        fun start(params: CallStartParams): HttpResponseFor<CallStartResponse> =
            start(params, RequestOptions.none())

        /** @see start */
        @MustBeClosed
        fun start(
            params: CallStartParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CallStartResponse>

        /**
         * Returns a raw HTTP response for `post /calls/stream_query`, but is otherwise the same as
         * [CallService.streamQueryStreaming].
         */
        @MustBeClosed
        fun streamQueryStreaming(
            params: CallStreamQueryParams
        ): HttpResponseFor<StreamResponse<List<CallStreamQueryResponse>>> =
            streamQueryStreaming(params, RequestOptions.none())

        /** @see streamQueryStreaming */
        @MustBeClosed
        fun streamQueryStreaming(
            params: CallStreamQueryParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<StreamResponse<List<CallStreamQueryResponse>>>

        /**
         * Returns a raw HTTP response for `post /call/upsert_batch`, but is otherwise the same as
         * [CallService.upsertBatch].
         */
        @MustBeClosed
        fun upsertBatch(params: CallUpsertBatchParams): HttpResponseFor<CallUpsertBatchResponse> =
            upsertBatch(params, RequestOptions.none())

        /** @see upsertBatch */
        @MustBeClosed
        fun upsertBatch(
            params: CallUpsertBatchParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CallUpsertBatchResponse>
    }
}
