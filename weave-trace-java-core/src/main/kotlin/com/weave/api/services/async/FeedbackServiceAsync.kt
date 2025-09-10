// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.async

import com.weave.api.core.ClientOptions
import com.weave.api.core.RequestOptions
import com.weave.api.core.http.HttpResponseFor
import com.weave.api.models.feedback.FeedbackCreateParams
import com.weave.api.models.feedback.FeedbackCreateResponse
import com.weave.api.models.feedback.FeedbackPurgeParams
import com.weave.api.models.feedback.FeedbackPurgeResponse
import com.weave.api.models.feedback.FeedbackQueryParams
import com.weave.api.models.feedback.FeedbackQueryResponse
import com.weave.api.models.feedback.FeedbackReplaceParams
import com.weave.api.models.feedback.FeedbackReplaceResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface FeedbackServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): FeedbackServiceAsync

    /** Add feedback to a call or object. */
    fun create(params: FeedbackCreateParams): CompletableFuture<FeedbackCreateResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: FeedbackCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<FeedbackCreateResponse>

    /** Permanently delete feedback. */
    fun purge(params: FeedbackPurgeParams): CompletableFuture<FeedbackPurgeResponse> =
        purge(params, RequestOptions.none())

    /** @see purge */
    fun purge(
        params: FeedbackPurgeParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<FeedbackPurgeResponse>

    /** Query for feedback. */
    fun query(params: FeedbackQueryParams): CompletableFuture<FeedbackQueryResponse> =
        query(params, RequestOptions.none())

    /** @see query */
    fun query(
        params: FeedbackQueryParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<FeedbackQueryResponse>

    /** Feedback Replace */
    fun replace(params: FeedbackReplaceParams): CompletableFuture<FeedbackReplaceResponse> =
        replace(params, RequestOptions.none())

    /** @see replace */
    fun replace(
        params: FeedbackReplaceParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<FeedbackReplaceResponse>

    /**
     * A view of [FeedbackServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): FeedbackServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /feedback/create`, but is otherwise the same as
         * [FeedbackServiceAsync.create].
         */
        fun create(
            params: FeedbackCreateParams
        ): CompletableFuture<HttpResponseFor<FeedbackCreateResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: FeedbackCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<FeedbackCreateResponse>>

        /**
         * Returns a raw HTTP response for `post /feedback/purge`, but is otherwise the same as
         * [FeedbackServiceAsync.purge].
         */
        fun purge(
            params: FeedbackPurgeParams
        ): CompletableFuture<HttpResponseFor<FeedbackPurgeResponse>> =
            purge(params, RequestOptions.none())

        /** @see purge */
        fun purge(
            params: FeedbackPurgeParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<FeedbackPurgeResponse>>

        /**
         * Returns a raw HTTP response for `post /feedback/query`, but is otherwise the same as
         * [FeedbackServiceAsync.query].
         */
        fun query(
            params: FeedbackQueryParams
        ): CompletableFuture<HttpResponseFor<FeedbackQueryResponse>> =
            query(params, RequestOptions.none())

        /** @see query */
        fun query(
            params: FeedbackQueryParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<FeedbackQueryResponse>>

        /**
         * Returns a raw HTTP response for `post /feedback/replace`, but is otherwise the same as
         * [FeedbackServiceAsync.replace].
         */
        fun replace(
            params: FeedbackReplaceParams
        ): CompletableFuture<HttpResponseFor<FeedbackReplaceResponse>> =
            replace(params, RequestOptions.none())

        /** @see replace */
        fun replace(
            params: FeedbackReplaceParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<FeedbackReplaceResponse>>
    }
}
