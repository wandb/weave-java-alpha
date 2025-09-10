// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.blocking

import com.google.errorprone.annotations.MustBeClosed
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
import java.util.function.Consumer

interface ObjectService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ObjectService

    /** Obj Create */
    fun create(params: ObjectCreateParams): ObjectCreateResponse =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: ObjectCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ObjectCreateResponse

    /** Obj Delete */
    fun delete(params: ObjectDeleteParams): ObjectDeleteResponse =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: ObjectDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ObjectDeleteResponse

    /** Objs Query */
    fun query(params: ObjectQueryParams): ObjectQueryResponse = query(params, RequestOptions.none())

    /** @see query */
    fun query(
        params: ObjectQueryParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ObjectQueryResponse

    /** Obj Read */
    fun read(params: ObjectReadParams): ObjectReadResponse = read(params, RequestOptions.none())

    /** @see read */
    fun read(
        params: ObjectReadParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ObjectReadResponse

    /** A view of [ObjectService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): ObjectService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /obj/create`, but is otherwise the same as
         * [ObjectService.create].
         */
        @MustBeClosed
        fun create(params: ObjectCreateParams): HttpResponseFor<ObjectCreateResponse> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: ObjectCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ObjectCreateResponse>

        /**
         * Returns a raw HTTP response for `post /obj/delete`, but is otherwise the same as
         * [ObjectService.delete].
         */
        @MustBeClosed
        fun delete(params: ObjectDeleteParams): HttpResponseFor<ObjectDeleteResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: ObjectDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ObjectDeleteResponse>

        /**
         * Returns a raw HTTP response for `post /objs/query`, but is otherwise the same as
         * [ObjectService.query].
         */
        @MustBeClosed
        fun query(params: ObjectQueryParams): HttpResponseFor<ObjectQueryResponse> =
            query(params, RequestOptions.none())

        /** @see query */
        @MustBeClosed
        fun query(
            params: ObjectQueryParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ObjectQueryResponse>

        /**
         * Returns a raw HTTP response for `post /obj/read`, but is otherwise the same as
         * [ObjectService.read].
         */
        @MustBeClosed
        fun read(params: ObjectReadParams): HttpResponseFor<ObjectReadResponse> =
            read(params, RequestOptions.none())

        /** @see read */
        @MustBeClosed
        fun read(
            params: ObjectReadParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ObjectReadResponse>
    }
}
