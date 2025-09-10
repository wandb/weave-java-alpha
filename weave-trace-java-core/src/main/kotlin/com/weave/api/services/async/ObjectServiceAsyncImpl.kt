// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.async

import com.weave.api.core.ClientOptions
import com.weave.api.core.RequestOptions
import com.weave.api.core.handlers.errorBodyHandler
import com.weave.api.core.handlers.errorHandler
import com.weave.api.core.handlers.jsonHandler
import com.weave.api.core.http.HttpMethod
import com.weave.api.core.http.HttpRequest
import com.weave.api.core.http.HttpResponse
import com.weave.api.core.http.HttpResponse.Handler
import com.weave.api.core.http.HttpResponseFor
import com.weave.api.core.http.json
import com.weave.api.core.http.parseable
import com.weave.api.core.prepareAsync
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

class ObjectServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    ObjectServiceAsync {

    private val withRawResponse: ObjectServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): ObjectServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ObjectServiceAsync =
        ObjectServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: ObjectCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ObjectCreateResponse> =
        // post /obj/create
        withRawResponse().create(params, requestOptions).thenApply { it.parse() }

    override fun delete(
        params: ObjectDeleteParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ObjectDeleteResponse> =
        // post /obj/delete
        withRawResponse().delete(params, requestOptions).thenApply { it.parse() }

    override fun query(
        params: ObjectQueryParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ObjectQueryResponse> =
        // post /objs/query
        withRawResponse().query(params, requestOptions).thenApply { it.parse() }

    override fun read(
        params: ObjectReadParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ObjectReadResponse> =
        // post /obj/read
        withRawResponse().read(params, requestOptions).thenApply { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ObjectServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ObjectServiceAsync.WithRawResponse =
            ObjectServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<ObjectCreateResponse> =
            jsonHandler<ObjectCreateResponse>(clientOptions.jsonMapper)

        override fun create(
            params: ObjectCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ObjectCreateResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("obj", "create")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { createHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val deleteHandler: Handler<ObjectDeleteResponse> =
            jsonHandler<ObjectDeleteResponse>(clientOptions.jsonMapper)

        override fun delete(
            params: ObjectDeleteParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ObjectDeleteResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("obj", "delete")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { deleteHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val queryHandler: Handler<ObjectQueryResponse> =
            jsonHandler<ObjectQueryResponse>(clientOptions.jsonMapper)

        override fun query(
            params: ObjectQueryParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ObjectQueryResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("objs", "query")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { queryHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val readHandler: Handler<ObjectReadResponse> =
            jsonHandler<ObjectReadResponse>(clientOptions.jsonMapper)

        override fun read(
            params: ObjectReadParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ObjectReadResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("obj", "read")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { readHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }
    }
}
