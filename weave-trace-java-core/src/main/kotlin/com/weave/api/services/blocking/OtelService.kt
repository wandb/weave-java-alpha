// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.weave.api.core.ClientOptions
import com.weave.api.core.RequestOptions
import com.weave.api.core.http.HttpResponseFor
import com.weave.api.models.otel.OtelExportParams
import com.weave.api.models.otel.OtelExportResponse
import java.util.function.Consumer

interface OtelService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): OtelService

    /** Export Trace */
    fun export(params: OtelExportParams): OtelExportResponse = export(params, RequestOptions.none())

    /** @see export */
    fun export(
        params: OtelExportParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OtelExportResponse

    /** A view of [OtelService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): OtelService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /otel/v1/trace`, but is otherwise the same as
         * [OtelService.export].
         */
        @MustBeClosed
        fun export(params: OtelExportParams): HttpResponseFor<OtelExportResponse> =
            export(params, RequestOptions.none())

        /** @see export */
        @MustBeClosed
        fun export(
            params: OtelExportParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OtelExportResponse>
    }
}
