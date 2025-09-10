// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.blocking

import com.google.errorprone.annotations.MustBeClosed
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
import java.util.function.Consumer

interface FeedbackService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): FeedbackService

    /** Add feedback to a call or object. */
    fun create(params: FeedbackCreateParams): FeedbackCreateResponse =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: FeedbackCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): FeedbackCreateResponse

    /** Permanently delete feedback. */
    fun purge(params: FeedbackPurgeParams): FeedbackPurgeResponse =
        purge(params, RequestOptions.none())

    /** @see purge */
    fun purge(
        params: FeedbackPurgeParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): FeedbackPurgeResponse

    /** Query for feedback. */
    fun query(params: FeedbackQueryParams): FeedbackQueryResponse =
        query(params, RequestOptions.none())

    /** @see query */
    fun query(
        params: FeedbackQueryParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): FeedbackQueryResponse

    /** Feedback Replace */
    fun replace(params: FeedbackReplaceParams): FeedbackReplaceResponse =
        replace(params, RequestOptions.none())

    /** @see replace */
    fun replace(
        params: FeedbackReplaceParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): FeedbackReplaceResponse

    /** A view of [FeedbackService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): FeedbackService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /feedback/create`, but is otherwise the same as
         * [FeedbackService.create].
         */
        @MustBeClosed
        fun create(params: FeedbackCreateParams): HttpResponseFor<FeedbackCreateResponse> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: FeedbackCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<FeedbackCreateResponse>

        /**
         * Returns a raw HTTP response for `post /feedback/purge`, but is otherwise the same as
         * [FeedbackService.purge].
         */
        @MustBeClosed
        fun purge(params: FeedbackPurgeParams): HttpResponseFor<FeedbackPurgeResponse> =
            purge(params, RequestOptions.none())

        /** @see purge */
        @MustBeClosed
        fun purge(
            params: FeedbackPurgeParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<FeedbackPurgeResponse>

        /**
         * Returns a raw HTTP response for `post /feedback/query`, but is otherwise the same as
         * [FeedbackService.query].
         */
        @MustBeClosed
        fun query(params: FeedbackQueryParams): HttpResponseFor<FeedbackQueryResponse> =
            query(params, RequestOptions.none())

        /** @see query */
        @MustBeClosed
        fun query(
            params: FeedbackQueryParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<FeedbackQueryResponse>

        /**
         * Returns a raw HTTP response for `post /feedback/replace`, but is otherwise the same as
         * [FeedbackService.replace].
         */
        @MustBeClosed
        fun replace(params: FeedbackReplaceParams): HttpResponseFor<FeedbackReplaceResponse> =
            replace(params, RequestOptions.none())

        /** @see replace */
        @MustBeClosed
        fun replace(
            params: FeedbackReplaceParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<FeedbackReplaceResponse>
    }
}
