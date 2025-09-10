// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.weave.api.core.ClientOptions
import com.weave.api.core.RequestOptions
import com.weave.api.core.http.HttpResponseFor
import com.weave.api.core.http.StreamResponse
import com.weave.api.models.completions.CompletionCreateParams
import com.weave.api.models.completions.CompletionCreateResponse
import com.weave.api.models.completions.CompletionCreateStreamParams
import com.weave.api.models.completions.CompletionCreateStreamResponse
import java.util.function.Consumer

interface CompletionService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): CompletionService

    /** Completions Create */
    fun create(params: CompletionCreateParams): CompletionCreateResponse =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: CompletionCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletionCreateResponse

    /** Completions Create Stream */
    @MustBeClosed
    fun createStreamStreaming(
        params: CompletionCreateStreamParams
    ): StreamResponse<List<CompletionCreateStreamResponse>> =
        createStreamStreaming(params, RequestOptions.none())

    /** @see createStreamStreaming */
    @MustBeClosed
    fun createStreamStreaming(
        params: CompletionCreateStreamParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): StreamResponse<List<CompletionCreateStreamResponse>>

    /** A view of [CompletionService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): CompletionService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /completions/create`, but is otherwise the same as
         * [CompletionService.create].
         */
        @MustBeClosed
        fun create(params: CompletionCreateParams): HttpResponseFor<CompletionCreateResponse> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: CompletionCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CompletionCreateResponse>

        /**
         * Returns a raw HTTP response for `post /completions/create_stream`, but is otherwise the
         * same as [CompletionService.createStreamStreaming].
         */
        @MustBeClosed
        fun createStreamStreaming(
            params: CompletionCreateStreamParams
        ): HttpResponseFor<StreamResponse<List<CompletionCreateStreamResponse>>> =
            createStreamStreaming(params, RequestOptions.none())

        /** @see createStreamStreaming */
        @MustBeClosed
        fun createStreamStreaming(
            params: CompletionCreateStreamParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<StreamResponse<List<CompletionCreateStreamResponse>>>
    }
}
