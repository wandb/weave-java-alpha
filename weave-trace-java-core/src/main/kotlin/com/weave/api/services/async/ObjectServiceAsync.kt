// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.async

import com.weave.api.core.ClientOptions
import com.weave.api.core.RequestOptions
import com.weave.api.core.http.HttpResponseFor
import com.weave.api.models.objects.ObjectCreateParams
import com.weave.api.models.objects.ObjectCreateResponse
import com.weave.api.models.objects.ObjectDeleteParams
import com.weave.api.models.objects.ObjectDeleteResponse
import com.weave.api.models.objects.ObjectQueryParams
import com.weave.api.models.objects.ObjectQueryResponse
import com.weave.api.models.objects.ObjectReadParams
import com.weave.api.models.objects.ObjectReadResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface ObjectServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ObjectServiceAsync

    /** Obj Create */
    fun create(params: ObjectCreateParams): CompletableFuture<ObjectCreateResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: ObjectCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ObjectCreateResponse>

    /** Obj Delete */
    fun delete(params: ObjectDeleteParams): CompletableFuture<ObjectDeleteResponse> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: ObjectDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ObjectDeleteResponse>

    /** Objs Query */
    fun query(params: ObjectQueryParams): CompletableFuture<ObjectQueryResponse> =
        query(params, RequestOptions.none())

    /** @see query */
    fun query(
        params: ObjectQueryParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ObjectQueryResponse>

    /** Obj Read */
    fun read(params: ObjectReadParams): CompletableFuture<ObjectReadResponse> =
        read(params, RequestOptions.none())

    /** @see read */
    fun read(
        params: ObjectReadParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ObjectReadResponse>

    /**
     * A view of [ObjectServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ObjectServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /obj/create`, but is otherwise the same as
         * [ObjectServiceAsync.create].
         */
        fun create(
            params: ObjectCreateParams
        ): CompletableFuture<HttpResponseFor<ObjectCreateResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: ObjectCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ObjectCreateResponse>>

        /**
         * Returns a raw HTTP response for `post /obj/delete`, but is otherwise the same as
         * [ObjectServiceAsync.delete].
         */
        fun delete(
            params: ObjectDeleteParams
        ): CompletableFuture<HttpResponseFor<ObjectDeleteResponse>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: ObjectDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ObjectDeleteResponse>>

        /**
         * Returns a raw HTTP response for `post /objs/query`, but is otherwise the same as
         * [ObjectServiceAsync.query].
         */
        fun query(
            params: ObjectQueryParams
        ): CompletableFuture<HttpResponseFor<ObjectQueryResponse>> =
            query(params, RequestOptions.none())

        /** @see query */
        fun query(
            params: ObjectQueryParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ObjectQueryResponse>>

        /**
         * Returns a raw HTTP response for `post /obj/read`, but is otherwise the same as
         * [ObjectServiceAsync.read].
         */
        fun read(params: ObjectReadParams): CompletableFuture<HttpResponseFor<ObjectReadResponse>> =
            read(params, RequestOptions.none())

        /** @see read */
        fun read(
            params: ObjectReadParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ObjectReadResponse>>
    }
}
