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
import com.weave.api.models.tables.TableCreateParams
import com.weave.api.models.tables.TableCreateResponse
import com.weave.api.models.tables.TableQueryParams
import com.weave.api.models.tables.TableQueryResponse
import com.weave.api.models.tables.TableQueryStatsParams
import com.weave.api.models.tables.TableQueryStatsResponse
import com.weave.api.models.tables.TableUpdateParams
import com.weave.api.models.tables.TableUpdateResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

class TableServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    TableServiceAsync {

    private val withRawResponse: TableServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): TableServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): TableServiceAsync =
        TableServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: TableCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<TableCreateResponse> =
        // post /table/create
        withRawResponse().create(params, requestOptions).thenApply { it.parse() }

    override fun update(
        params: TableUpdateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<TableUpdateResponse> =
        // post /table/update
        withRawResponse().update(params, requestOptions).thenApply { it.parse() }

    override fun query(
        params: TableQueryParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<TableQueryResponse> =
        // post /table/query
        withRawResponse().query(params, requestOptions).thenApply { it.parse() }

    override fun queryStats(
        params: TableQueryStatsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<TableQueryStatsResponse> =
        // post /table/query_stats
        withRawResponse().queryStats(params, requestOptions).thenApply { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        TableServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): TableServiceAsync.WithRawResponse =
            TableServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<TableCreateResponse> =
            jsonHandler<TableCreateResponse>(clientOptions.jsonMapper)

        override fun create(
            params: TableCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<TableCreateResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("table", "create")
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

        private val updateHandler: Handler<TableUpdateResponse> =
            jsonHandler<TableUpdateResponse>(clientOptions.jsonMapper)

        override fun update(
            params: TableUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<TableUpdateResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("table", "update")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { updateHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val queryHandler: Handler<TableQueryResponse> =
            jsonHandler<TableQueryResponse>(clientOptions.jsonMapper)

        override fun query(
            params: TableQueryParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<TableQueryResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("table", "query")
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

        private val queryStatsHandler: Handler<TableQueryStatsResponse> =
            jsonHandler<TableQueryStatsResponse>(clientOptions.jsonMapper)

        override fun queryStats(
            params: TableQueryStatsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<TableQueryStatsResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("table", "query_stats")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { queryStatsHandler.handle(it) }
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
