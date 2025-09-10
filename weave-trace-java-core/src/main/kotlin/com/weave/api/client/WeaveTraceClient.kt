// File generated from our OpenAPI spec by Stainless.

package com.weave.api.client

import com.weave.api.core.ClientOptions
import com.weave.api.services.blocking.CallService
import com.weave.api.services.blocking.CompletionService
import com.weave.api.services.blocking.CostService
import com.weave.api.services.blocking.FeedbackService
import com.weave.api.services.blocking.FileService
import com.weave.api.services.blocking.ObjectService
import com.weave.api.services.blocking.OtelService
import com.weave.api.services.blocking.RefService
import com.weave.api.services.blocking.ServiceService
import com.weave.api.services.blocking.TableService
import com.weave.api.services.blocking.ThreadService
import java.util.function.Consumer

/**
 * A client for interacting with the Weave Trace REST API synchronously. You can also switch to
 * asynchronous execution via the [async] method.
 *
 * This client performs best when you create a single instance and reuse it for all interactions
 * with the REST API. This is because each client holds its own connection pool and thread pools.
 * Reusing connections and threads reduces latency and saves memory. The client also handles rate
 * limiting per client. This means that creating and using multiple instances at the same time will
 * not respect rate limits.
 *
 * The threads and connections that are held will be released automatically if they remain idle. But
 * if you are writing an application that needs to aggressively release unused resources, then you
 * may call [close].
 */
interface WeaveTraceClient {

    /**
     * Returns a version of this client that uses asynchronous execution.
     *
     * The returned client shares its resources, like its connection pool and thread pools, with
     * this client.
     */
    fun async(): WeaveTraceClientAsync

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): WeaveTraceClient

    fun services(): ServiceService

    fun calls(): CallService

    fun objects(): ObjectService

    fun tables(): TableService

    fun refs(): RefService

    fun files(): FileService

    fun costs(): CostService

    fun feedback(): FeedbackService

    fun otel(): OtelService

    fun completions(): CompletionService

    fun threads(): ThreadService

    /**
     * Closes this client, relinquishing any underlying resources.
     *
     * This is purposefully not inherited from [AutoCloseable] because the client is long-lived and
     * usually should not be synchronously closed via try-with-resources.
     *
     * It's also usually not necessary to call this method at all. the default HTTP client
     * automatically releases threads and connections if they remain idle, but if you are writing an
     * application that needs to aggressively release unused resources, then you may call this
     * method.
     */
    fun close()

    /** A view of [WeaveTraceClient] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): WeaveTraceClient.WithRawResponse

        fun services(): ServiceService.WithRawResponse

        fun calls(): CallService.WithRawResponse

        fun objects(): ObjectService.WithRawResponse

        fun tables(): TableService.WithRawResponse

        fun refs(): RefService.WithRawResponse

        fun files(): FileService.WithRawResponse

        fun costs(): CostService.WithRawResponse

        fun feedback(): FeedbackService.WithRawResponse

        fun otel(): OtelService.WithRawResponse

        fun completions(): CompletionService.WithRawResponse

        fun threads(): ThreadService.WithRawResponse
    }
}
