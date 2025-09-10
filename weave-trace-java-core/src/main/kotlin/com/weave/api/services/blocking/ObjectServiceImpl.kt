// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.blocking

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
import com.weave.api.core.prepare
import com.weave.api.models.objects.ObjectCreateParams
import com.weave.api.models.objects.ObjectCreateResponse
import com.weave.api.models.objects.ObjectDeleteParams
import com.weave.api.models.objects.ObjectDeleteResponse
import com.weave.api.models.objects.ObjectQueryParams
import com.weave.api.models.objects.ObjectQueryResponse
import com.weave.api.models.objects.ObjectReadParams
import com.weave.api.models.objects.ObjectReadResponse
import java.util.function.Consumer

class ObjectServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    ObjectService {

    private val withRawResponse: ObjectService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): ObjectService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ObjectService =
        ObjectServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: ObjectCreateParams,
        requestOptions: RequestOptions,
    ): ObjectCreateResponse =
        // post /obj/create
        withRawResponse().create(params, requestOptions).parse()

    override fun delete(
        params: ObjectDeleteParams,
        requestOptions: RequestOptions,
    ): ObjectDeleteResponse =
        // post /obj/delete
        withRawResponse().delete(params, requestOptions).parse()

    override fun query(
        params: ObjectQueryParams,
        requestOptions: RequestOptions,
    ): ObjectQueryResponse =
        // post /objs/query
        withRawResponse().query(params, requestOptions).parse()

    override fun read(
        params: ObjectReadParams,
        requestOptions: RequestOptions,
    ): ObjectReadResponse =
        // post /obj/read
        withRawResponse().read(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ObjectService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ObjectService.WithRawResponse =
            ObjectServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<ObjectCreateResponse> =
            jsonHandler<ObjectCreateResponse>(clientOptions.jsonMapper)

        override fun create(
            params: ObjectCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ObjectCreateResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("obj", "create")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { createHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val deleteHandler: Handler<ObjectDeleteResponse> =
            jsonHandler<ObjectDeleteResponse>(clientOptions.jsonMapper)

        override fun delete(
            params: ObjectDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ObjectDeleteResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("obj", "delete")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { deleteHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val queryHandler: Handler<ObjectQueryResponse> =
            jsonHandler<ObjectQueryResponse>(clientOptions.jsonMapper)

        override fun query(
            params: ObjectQueryParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ObjectQueryResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("objs", "query")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { queryHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val readHandler: Handler<ObjectReadResponse> =
            jsonHandler<ObjectReadResponse>(clientOptions.jsonMapper)

        override fun read(
            params: ObjectReadParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ObjectReadResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("obj", "read")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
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
