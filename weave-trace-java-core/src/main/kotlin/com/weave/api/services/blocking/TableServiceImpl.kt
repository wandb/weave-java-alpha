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
import com.weave.api.models.tables.TableCreateParams
import com.weave.api.models.tables.TableCreateResponse
import com.weave.api.models.tables.TableQueryParams
import com.weave.api.models.tables.TableQueryResponse
import com.weave.api.models.tables.TableQueryStatsParams
import com.weave.api.models.tables.TableQueryStatsResponse
import com.weave.api.models.tables.TableUpdateParams
import com.weave.api.models.tables.TableUpdateResponse
import java.util.function.Consumer

class TableServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    TableService {

    private val withRawResponse: TableService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): TableService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): TableService =
        TableServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: TableCreateParams,
        requestOptions: RequestOptions,
    ): TableCreateResponse =
        // post /table/create
        withRawResponse().create(params, requestOptions).parse()

    override fun update(
        params: TableUpdateParams,
        requestOptions: RequestOptions,
    ): TableUpdateResponse =
        // post /table/update
        withRawResponse().update(params, requestOptions).parse()

    override fun query(
        params: TableQueryParams,
        requestOptions: RequestOptions,
    ): TableQueryResponse =
        // post /table/query
        withRawResponse().query(params, requestOptions).parse()

    override fun queryStats(
        params: TableQueryStatsParams,
        requestOptions: RequestOptions,
    ): TableQueryStatsResponse =
        // post /table/query_stats
        withRawResponse().queryStats(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        TableService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): TableService.WithRawResponse =
            TableServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<TableCreateResponse> =
            jsonHandler<TableCreateResponse>(clientOptions.jsonMapper)

        override fun create(
            params: TableCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<TableCreateResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("table", "create")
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

        private val updateHandler: Handler<TableUpdateResponse> =
            jsonHandler<TableUpdateResponse>(clientOptions.jsonMapper)

        override fun update(
            params: TableUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<TableUpdateResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("table", "update")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { updateHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val queryHandler: Handler<TableQueryResponse> =
            jsonHandler<TableQueryResponse>(clientOptions.jsonMapper)

        override fun query(
            params: TableQueryParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<TableQueryResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("table", "query")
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

        private val queryStatsHandler: Handler<TableQueryStatsResponse> =
            jsonHandler<TableQueryStatsResponse>(clientOptions.jsonMapper)

        override fun queryStats(
            params: TableQueryStatsParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<TableQueryStatsResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("table", "query_stats")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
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
