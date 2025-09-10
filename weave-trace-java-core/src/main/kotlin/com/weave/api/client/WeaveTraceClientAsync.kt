// File generated from our OpenAPI spec by Stainless.

package com.weave.api.client

import com.weave.api.core.ClientOptions
import com.weave.api.services.async.CallServiceAsync
import com.weave.api.services.async.CompletionServiceAsync
import com.weave.api.services.async.CostServiceAsync
import com.weave.api.services.async.FeedbackServiceAsync
import com.weave.api.services.async.FileServiceAsync
import com.weave.api.services.async.ObjectServiceAsync
import com.weave.api.services.async.OtelServiceAsync
import com.weave.api.services.async.RefServiceAsync
import com.weave.api.services.async.ServiceServiceAsync
import com.weave.api.services.async.TableServiceAsync
import com.weave.api.services.async.ThreadServiceAsync
import java.util.function.Consumer

/**
 * A client for interacting with the Weave Trace REST API asynchronously. You can also switch to
 * synchronous execution via the [sync] method.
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
interface WeaveTraceClientAsync {

    /**
     * Returns a version of this client that uses synchronous execution.
     *
     * The returned client shares its resources, like its connection pool and thread pools, with
     * this client.
     */
    fun sync(): WeaveTraceClient

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): WeaveTraceClientAsync

    fun services(): ServiceServiceAsync

    fun calls(): CallServiceAsync

    fun objects(): ObjectServiceAsync

    fun tables(): TableServiceAsync

    fun refs(): RefServiceAsync

    fun files(): FileServiceAsync

    fun costs(): CostServiceAsync

    fun feedback(): FeedbackServiceAsync

    fun otel(): OtelServiceAsync

    fun completions(): CompletionServiceAsync

    fun threads(): ThreadServiceAsync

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

    /**
     * A view of [WeaveTraceClientAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): WeaveTraceClientAsync.WithRawResponse

        fun services(): ServiceServiceAsync.WithRawResponse

        fun calls(): CallServiceAsync.WithRawResponse

        fun objects(): ObjectServiceAsync.WithRawResponse

        fun tables(): TableServiceAsync.WithRawResponse

        fun refs(): RefServiceAsync.WithRawResponse

        fun files(): FileServiceAsync.WithRawResponse

        fun costs(): CostServiceAsync.WithRawResponse

        fun feedback(): FeedbackServiceAsync.WithRawResponse

        fun otel(): OtelServiceAsync.WithRawResponse

        fun completions(): CompletionServiceAsync.WithRawResponse

        fun threads(): ThreadServiceAsync.WithRawResponse
    }
}
