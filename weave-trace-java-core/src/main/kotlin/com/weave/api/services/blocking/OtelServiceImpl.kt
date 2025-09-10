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
import com.weave.api.models.otel.OtelExportParams
import com.weave.api.models.otel.OtelExportResponse
import java.util.function.Consumer

class OtelServiceImpl internal constructor(private val clientOptions: ClientOptions) : OtelService {

    private val withRawResponse: OtelService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): OtelService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): OtelService =
        OtelServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun export(
        params: OtelExportParams,
        requestOptions: RequestOptions,
    ): OtelExportResponse =
        // post /otel/v1/trace
        withRawResponse().export(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        OtelService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): OtelService.WithRawResponse =
            OtelServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val exportHandler: Handler<OtelExportResponse> =
            jsonHandler<OtelExportResponse>(clientOptions.jsonMapper)

        override fun export(
            params: OtelExportParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OtelExportResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("otel", "v1", "trace")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { exportHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
