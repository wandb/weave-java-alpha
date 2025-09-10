// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.weave.api.core.ClientOptions
import com.weave.api.core.RequestOptions
import com.weave.api.core.http.HttpResponseFor
import com.weave.api.models.costs.CostCreateParams
import com.weave.api.models.costs.CostCreateResponse
import com.weave.api.models.costs.CostPurgeParams
import com.weave.api.models.costs.CostPurgeResponse
import com.weave.api.models.costs.CostQueryParams
import com.weave.api.models.costs.CostQueryResponse
import java.util.function.Consumer

interface CostService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): CostService

    /** Cost Create */
    fun create(params: CostCreateParams): CostCreateResponse = create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: CostCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CostCreateResponse

    /** Cost Purge */
    fun purge(params: CostPurgeParams): CostPurgeResponse = purge(params, RequestOptions.none())

    /** @see purge */
    fun purge(
        params: CostPurgeParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CostPurgeResponse

    /** Cost Query */
    fun query(params: CostQueryParams): CostQueryResponse = query(params, RequestOptions.none())

    /** @see query */
    fun query(
        params: CostQueryParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CostQueryResponse

    /** A view of [CostService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): CostService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /cost/create`, but is otherwise the same as
         * [CostService.create].
         */
        @MustBeClosed
        fun create(params: CostCreateParams): HttpResponseFor<CostCreateResponse> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: CostCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CostCreateResponse>

        /**
         * Returns a raw HTTP response for `post /cost/purge`, but is otherwise the same as
         * [CostService.purge].
         */
        @MustBeClosed
        fun purge(params: CostPurgeParams): HttpResponseFor<CostPurgeResponse> =
            purge(params, RequestOptions.none())

        /** @see purge */
        @MustBeClosed
        fun purge(
            params: CostPurgeParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CostPurgeResponse>

        /**
         * Returns a raw HTTP response for `post /cost/query`, but is otherwise the same as
         * [CostService.query].
         */
        @MustBeClosed
        fun query(params: CostQueryParams): HttpResponseFor<CostQueryResponse> =
            query(params, RequestOptions.none())

        /** @see query */
        @MustBeClosed
        fun query(
            params: CostQueryParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CostQueryResponse>
    }
}
