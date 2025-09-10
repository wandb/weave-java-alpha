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
import com.weave.api.models.refs.RefReadBatchParams
import com.weave.api.models.refs.RefReadBatchResponse
import java.util.function.Consumer

class RefServiceImpl internal constructor(private val clientOptions: ClientOptions) : RefService {

    private val withRawResponse: RefService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): RefService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): RefService =
        RefServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun readBatch(
        params: RefReadBatchParams,
        requestOptions: RequestOptions,
    ): RefReadBatchResponse =
        // post /refs/read_batch
        withRawResponse().readBatch(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        RefService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): RefService.WithRawResponse =
            RefServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val readBatchHandler: Handler<RefReadBatchResponse> =
            jsonHandler<RefReadBatchResponse>(clientOptions.jsonMapper)

        override fun readBatch(
            params: RefReadBatchParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RefReadBatchResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("refs", "read_batch")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { readBatchHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
