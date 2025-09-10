// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.feedback

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.weave.api.core.ExcludeMissing
import com.weave.api.core.JsonField
import com.weave.api.core.JsonMissing
import com.weave.api.core.JsonValue
import com.weave.api.core.Params
import com.weave.api.core.checkRequired
import com.weave.api.core.http.Headers
import com.weave.api.core.http.QueryParams
import com.weave.api.core.toImmutable
import com.weave.api.errors.WeaveTraceInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Feedback Replace */
class FeedbackReplaceParams
private constructor(
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun feedbackId(): String = body.feedbackId()

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun feedbackType(): String = body.feedbackType()

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun payload(): Payload = body.payload()

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun projectId(): String = body.projectId()

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun weaveRef(): String = body.weaveRef()

    /**
     * If provided by the client, this ID will be used for the feedback row instead of a
     * server-generated one.
     *
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun id(): Optional<String> = body.id()

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun annotationRef(): Optional<String> = body.annotationRef()

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun callRef(): Optional<String> = body.callRef()

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun creator(): Optional<String> = body.creator()

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun runnableRef(): Optional<String> = body.runnableRef()

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun triggerRef(): Optional<String> = body.triggerRef()

    /**
     * Do not set directly. Server will automatically populate this field.
     *
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun wbUserId(): Optional<String> = body.wbUserId()

    /**
     * Returns the raw JSON value of [feedbackId].
     *
     * Unlike [feedbackId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _feedbackId(): JsonField<String> = body._feedbackId()

    /**
     * Returns the raw JSON value of [feedbackType].
     *
     * Unlike [feedbackType], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _feedbackType(): JsonField<String> = body._feedbackType()

    /**
     * Returns the raw JSON value of [payload].
     *
     * Unlike [payload], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _payload(): JsonField<Payload> = body._payload()

    /**
     * Returns the raw JSON value of [projectId].
     *
     * Unlike [projectId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _projectId(): JsonField<String> = body._projectId()

    /**
     * Returns the raw JSON value of [weaveRef].
     *
     * Unlike [weaveRef], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _weaveRef(): JsonField<String> = body._weaveRef()

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _id(): JsonField<String> = body._id()

    /**
     * Returns the raw JSON value of [annotationRef].
     *
     * Unlike [annotationRef], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _annotationRef(): JsonField<String> = body._annotationRef()

    /**
     * Returns the raw JSON value of [callRef].
     *
     * Unlike [callRef], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _callRef(): JsonField<String> = body._callRef()

    /**
     * Returns the raw JSON value of [creator].
     *
     * Unlike [creator], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _creator(): JsonField<String> = body._creator()

    /**
     * Returns the raw JSON value of [runnableRef].
     *
     * Unlike [runnableRef], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _runnableRef(): JsonField<String> = body._runnableRef()

    /**
     * Returns the raw JSON value of [triggerRef].
     *
     * Unlike [triggerRef], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _triggerRef(): JsonField<String> = body._triggerRef()

    /**
     * Returns the raw JSON value of [wbUserId].
     *
     * Unlike [wbUserId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _wbUserId(): JsonField<String> = body._wbUserId()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [FeedbackReplaceParams].
         *
         * The following fields are required:
         * ```java
         * .feedbackId()
         * .feedbackType()
         * .payload()
         * .projectId()
         * .weaveRef()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [FeedbackReplaceParams]. */
    class Builder internal constructor() {

        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(feedbackReplaceParams: FeedbackReplaceParams) = apply {
            body = feedbackReplaceParams.body.toBuilder()
            additionalHeaders = feedbackReplaceParams.additionalHeaders.toBuilder()
            additionalQueryParams = feedbackReplaceParams.additionalQueryParams.toBuilder()
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [feedbackId]
         * - [feedbackType]
         * - [payload]
         * - [projectId]
         * - [weaveRef]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        fun feedbackId(feedbackId: String) = apply { body.feedbackId(feedbackId) }

        /**
         * Sets [Builder.feedbackId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.feedbackId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun feedbackId(feedbackId: JsonField<String>) = apply { body.feedbackId(feedbackId) }

        fun feedbackType(feedbackType: String) = apply { body.feedbackType(feedbackType) }

        /**
         * Sets [Builder.feedbackType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.feedbackType] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun feedbackType(feedbackType: JsonField<String>) = apply {
            body.feedbackType(feedbackType)
        }

        fun payload(payload: Payload) = apply { body.payload(payload) }

        /**
         * Sets [Builder.payload] to an arbitrary JSON value.
         *
         * You should usually call [Builder.payload] with a well-typed [Payload] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun payload(payload: JsonField<Payload>) = apply { body.payload(payload) }

        fun projectId(projectId: String) = apply { body.projectId(projectId) }

        /**
         * Sets [Builder.projectId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.projectId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun projectId(projectId: JsonField<String>) = apply { body.projectId(projectId) }

        fun weaveRef(weaveRef: String) = apply { body.weaveRef(weaveRef) }

        /**
         * Sets [Builder.weaveRef] to an arbitrary JSON value.
         *
         * You should usually call [Builder.weaveRef] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun weaveRef(weaveRef: JsonField<String>) = apply { body.weaveRef(weaveRef) }

        /**
         * If provided by the client, this ID will be used for the feedback row instead of a
         * server-generated one.
         */
        fun id(id: String?) = apply { body.id(id) }

        /** Alias for calling [Builder.id] with `id.orElse(null)`. */
        fun id(id: Optional<String>) = id(id.getOrNull())

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { body.id(id) }

        fun annotationRef(annotationRef: String?) = apply { body.annotationRef(annotationRef) }

        /** Alias for calling [Builder.annotationRef] with `annotationRef.orElse(null)`. */
        fun annotationRef(annotationRef: Optional<String>) =
            annotationRef(annotationRef.getOrNull())

        /**
         * Sets [Builder.annotationRef] to an arbitrary JSON value.
         *
         * You should usually call [Builder.annotationRef] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun annotationRef(annotationRef: JsonField<String>) = apply {
            body.annotationRef(annotationRef)
        }

        fun callRef(callRef: String?) = apply { body.callRef(callRef) }

        /** Alias for calling [Builder.callRef] with `callRef.orElse(null)`. */
        fun callRef(callRef: Optional<String>) = callRef(callRef.getOrNull())

        /**
         * Sets [Builder.callRef] to an arbitrary JSON value.
         *
         * You should usually call [Builder.callRef] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun callRef(callRef: JsonField<String>) = apply { body.callRef(callRef) }

        fun creator(creator: String?) = apply { body.creator(creator) }

        /** Alias for calling [Builder.creator] with `creator.orElse(null)`. */
        fun creator(creator: Optional<String>) = creator(creator.getOrNull())

        /**
         * Sets [Builder.creator] to an arbitrary JSON value.
         *
         * You should usually call [Builder.creator] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun creator(creator: JsonField<String>) = apply { body.creator(creator) }

        fun runnableRef(runnableRef: String?) = apply { body.runnableRef(runnableRef) }

        /** Alias for calling [Builder.runnableRef] with `runnableRef.orElse(null)`. */
        fun runnableRef(runnableRef: Optional<String>) = runnableRef(runnableRef.getOrNull())

        /**
         * Sets [Builder.runnableRef] to an arbitrary JSON value.
         *
         * You should usually call [Builder.runnableRef] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun runnableRef(runnableRef: JsonField<String>) = apply { body.runnableRef(runnableRef) }

        fun triggerRef(triggerRef: String?) = apply { body.triggerRef(triggerRef) }

        /** Alias for calling [Builder.triggerRef] with `triggerRef.orElse(null)`. */
        fun triggerRef(triggerRef: Optional<String>) = triggerRef(triggerRef.getOrNull())

        /**
         * Sets [Builder.triggerRef] to an arbitrary JSON value.
         *
         * You should usually call [Builder.triggerRef] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun triggerRef(triggerRef: JsonField<String>) = apply { body.triggerRef(triggerRef) }

        /** Do not set directly. Server will automatically populate this field. */
        fun wbUserId(wbUserId: String?) = apply { body.wbUserId(wbUserId) }

        /** Alias for calling [Builder.wbUserId] with `wbUserId.orElse(null)`. */
        fun wbUserId(wbUserId: Optional<String>) = wbUserId(wbUserId.getOrNull())

        /**
         * Sets [Builder.wbUserId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.wbUserId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun wbUserId(wbUserId: JsonField<String>) = apply { body.wbUserId(wbUserId) }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
        }

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [FeedbackReplaceParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .feedbackId()
         * .feedbackType()
         * .payload()
         * .projectId()
         * .weaveRef()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): FeedbackReplaceParams =
            FeedbackReplaceParams(
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    private constructor(
        private val feedbackId: JsonField<String>,
        private val feedbackType: JsonField<String>,
        private val payload: JsonField<Payload>,
        private val projectId: JsonField<String>,
        private val weaveRef: JsonField<String>,
        private val id: JsonField<String>,
        private val annotationRef: JsonField<String>,
        private val callRef: JsonField<String>,
        private val creator: JsonField<String>,
        private val runnableRef: JsonField<String>,
        private val triggerRef: JsonField<String>,
        private val wbUserId: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("feedback_id")
            @ExcludeMissing
            feedbackId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("feedback_type")
            @ExcludeMissing
            feedbackType: JsonField<String> = JsonMissing.of(),
            @JsonProperty("payload") @ExcludeMissing payload: JsonField<Payload> = JsonMissing.of(),
            @JsonProperty("project_id")
            @ExcludeMissing
            projectId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("weave_ref")
            @ExcludeMissing
            weaveRef: JsonField<String> = JsonMissing.of(),
            @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
            @JsonProperty("annotation_ref")
            @ExcludeMissing
            annotationRef: JsonField<String> = JsonMissing.of(),
            @JsonProperty("call_ref") @ExcludeMissing callRef: JsonField<String> = JsonMissing.of(),
            @JsonProperty("creator") @ExcludeMissing creator: JsonField<String> = JsonMissing.of(),
            @JsonProperty("runnable_ref")
            @ExcludeMissing
            runnableRef: JsonField<String> = JsonMissing.of(),
            @JsonProperty("trigger_ref")
            @ExcludeMissing
            triggerRef: JsonField<String> = JsonMissing.of(),
            @JsonProperty("wb_user_id")
            @ExcludeMissing
            wbUserId: JsonField<String> = JsonMissing.of(),
        ) : this(
            feedbackId,
            feedbackType,
            payload,
            projectId,
            weaveRef,
            id,
            annotationRef,
            callRef,
            creator,
            runnableRef,
            triggerRef,
            wbUserId,
            mutableMapOf(),
        )

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun feedbackId(): String = feedbackId.getRequired("feedback_id")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun feedbackType(): String = feedbackType.getRequired("feedback_type")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun payload(): Payload = payload.getRequired("payload")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun projectId(): String = projectId.getRequired("project_id")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun weaveRef(): String = weaveRef.getRequired("weave_ref")

        /**
         * If provided by the client, this ID will be used for the feedback row instead of a
         * server-generated one.
         *
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun id(): Optional<String> = id.getOptional("id")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun annotationRef(): Optional<String> = annotationRef.getOptional("annotation_ref")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun callRef(): Optional<String> = callRef.getOptional("call_ref")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun creator(): Optional<String> = creator.getOptional("creator")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun runnableRef(): Optional<String> = runnableRef.getOptional("runnable_ref")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun triggerRef(): Optional<String> = triggerRef.getOptional("trigger_ref")

        /**
         * Do not set directly. Server will automatically populate this field.
         *
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun wbUserId(): Optional<String> = wbUserId.getOptional("wb_user_id")

        /**
         * Returns the raw JSON value of [feedbackId].
         *
         * Unlike [feedbackId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("feedback_id")
        @ExcludeMissing
        fun _feedbackId(): JsonField<String> = feedbackId

        /**
         * Returns the raw JSON value of [feedbackType].
         *
         * Unlike [feedbackType], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("feedback_type")
        @ExcludeMissing
        fun _feedbackType(): JsonField<String> = feedbackType

        /**
         * Returns the raw JSON value of [payload].
         *
         * Unlike [payload], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("payload") @ExcludeMissing fun _payload(): JsonField<Payload> = payload

        /**
         * Returns the raw JSON value of [projectId].
         *
         * Unlike [projectId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("project_id") @ExcludeMissing fun _projectId(): JsonField<String> = projectId

        /**
         * Returns the raw JSON value of [weaveRef].
         *
         * Unlike [weaveRef], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("weave_ref") @ExcludeMissing fun _weaveRef(): JsonField<String> = weaveRef

        /**
         * Returns the raw JSON value of [id].
         *
         * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

        /**
         * Returns the raw JSON value of [annotationRef].
         *
         * Unlike [annotationRef], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("annotation_ref")
        @ExcludeMissing
        fun _annotationRef(): JsonField<String> = annotationRef

        /**
         * Returns the raw JSON value of [callRef].
         *
         * Unlike [callRef], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("call_ref") @ExcludeMissing fun _callRef(): JsonField<String> = callRef

        /**
         * Returns the raw JSON value of [creator].
         *
         * Unlike [creator], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("creator") @ExcludeMissing fun _creator(): JsonField<String> = creator

        /**
         * Returns the raw JSON value of [runnableRef].
         *
         * Unlike [runnableRef], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("runnable_ref")
        @ExcludeMissing
        fun _runnableRef(): JsonField<String> = runnableRef

        /**
         * Returns the raw JSON value of [triggerRef].
         *
         * Unlike [triggerRef], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("trigger_ref")
        @ExcludeMissing
        fun _triggerRef(): JsonField<String> = triggerRef

        /**
         * Returns the raw JSON value of [wbUserId].
         *
         * Unlike [wbUserId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("wb_user_id") @ExcludeMissing fun _wbUserId(): JsonField<String> = wbUserId

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [Body].
             *
             * The following fields are required:
             * ```java
             * .feedbackId()
             * .feedbackType()
             * .payload()
             * .projectId()
             * .weaveRef()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var feedbackId: JsonField<String>? = null
            private var feedbackType: JsonField<String>? = null
            private var payload: JsonField<Payload>? = null
            private var projectId: JsonField<String>? = null
            private var weaveRef: JsonField<String>? = null
            private var id: JsonField<String> = JsonMissing.of()
            private var annotationRef: JsonField<String> = JsonMissing.of()
            private var callRef: JsonField<String> = JsonMissing.of()
            private var creator: JsonField<String> = JsonMissing.of()
            private var runnableRef: JsonField<String> = JsonMissing.of()
            private var triggerRef: JsonField<String> = JsonMissing.of()
            private var wbUserId: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                feedbackId = body.feedbackId
                feedbackType = body.feedbackType
                payload = body.payload
                projectId = body.projectId
                weaveRef = body.weaveRef
                id = body.id
                annotationRef = body.annotationRef
                callRef = body.callRef
                creator = body.creator
                runnableRef = body.runnableRef
                triggerRef = body.triggerRef
                wbUserId = body.wbUserId
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            fun feedbackId(feedbackId: String) = feedbackId(JsonField.of(feedbackId))

            /**
             * Sets [Builder.feedbackId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.feedbackId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun feedbackId(feedbackId: JsonField<String>) = apply { this.feedbackId = feedbackId }

            fun feedbackType(feedbackType: String) = feedbackType(JsonField.of(feedbackType))

            /**
             * Sets [Builder.feedbackType] to an arbitrary JSON value.
             *
             * You should usually call [Builder.feedbackType] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun feedbackType(feedbackType: JsonField<String>) = apply {
                this.feedbackType = feedbackType
            }

            fun payload(payload: Payload) = payload(JsonField.of(payload))

            /**
             * Sets [Builder.payload] to an arbitrary JSON value.
             *
             * You should usually call [Builder.payload] with a well-typed [Payload] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun payload(payload: JsonField<Payload>) = apply { this.payload = payload }

            fun projectId(projectId: String) = projectId(JsonField.of(projectId))

            /**
             * Sets [Builder.projectId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.projectId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun projectId(projectId: JsonField<String>) = apply { this.projectId = projectId }

            fun weaveRef(weaveRef: String) = weaveRef(JsonField.of(weaveRef))

            /**
             * Sets [Builder.weaveRef] to an arbitrary JSON value.
             *
             * You should usually call [Builder.weaveRef] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun weaveRef(weaveRef: JsonField<String>) = apply { this.weaveRef = weaveRef }

            /**
             * If provided by the client, this ID will be used for the feedback row instead of a
             * server-generated one.
             */
            fun id(id: String?) = id(JsonField.ofNullable(id))

            /** Alias for calling [Builder.id] with `id.orElse(null)`. */
            fun id(id: Optional<String>) = id(id.getOrNull())

            /**
             * Sets [Builder.id] to an arbitrary JSON value.
             *
             * You should usually call [Builder.id] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun id(id: JsonField<String>) = apply { this.id = id }

            fun annotationRef(annotationRef: String?) =
                annotationRef(JsonField.ofNullable(annotationRef))

            /** Alias for calling [Builder.annotationRef] with `annotationRef.orElse(null)`. */
            fun annotationRef(annotationRef: Optional<String>) =
                annotationRef(annotationRef.getOrNull())

            /**
             * Sets [Builder.annotationRef] to an arbitrary JSON value.
             *
             * You should usually call [Builder.annotationRef] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun annotationRef(annotationRef: JsonField<String>) = apply {
                this.annotationRef = annotationRef
            }

            fun callRef(callRef: String?) = callRef(JsonField.ofNullable(callRef))

            /** Alias for calling [Builder.callRef] with `callRef.orElse(null)`. */
            fun callRef(callRef: Optional<String>) = callRef(callRef.getOrNull())

            /**
             * Sets [Builder.callRef] to an arbitrary JSON value.
             *
             * You should usually call [Builder.callRef] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun callRef(callRef: JsonField<String>) = apply { this.callRef = callRef }

            fun creator(creator: String?) = creator(JsonField.ofNullable(creator))

            /** Alias for calling [Builder.creator] with `creator.orElse(null)`. */
            fun creator(creator: Optional<String>) = creator(creator.getOrNull())

            /**
             * Sets [Builder.creator] to an arbitrary JSON value.
             *
             * You should usually call [Builder.creator] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun creator(creator: JsonField<String>) = apply { this.creator = creator }

            fun runnableRef(runnableRef: String?) = runnableRef(JsonField.ofNullable(runnableRef))

            /** Alias for calling [Builder.runnableRef] with `runnableRef.orElse(null)`. */
            fun runnableRef(runnableRef: Optional<String>) = runnableRef(runnableRef.getOrNull())

            /**
             * Sets [Builder.runnableRef] to an arbitrary JSON value.
             *
             * You should usually call [Builder.runnableRef] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun runnableRef(runnableRef: JsonField<String>) = apply {
                this.runnableRef = runnableRef
            }

            fun triggerRef(triggerRef: String?) = triggerRef(JsonField.ofNullable(triggerRef))

            /** Alias for calling [Builder.triggerRef] with `triggerRef.orElse(null)`. */
            fun triggerRef(triggerRef: Optional<String>) = triggerRef(triggerRef.getOrNull())

            /**
             * Sets [Builder.triggerRef] to an arbitrary JSON value.
             *
             * You should usually call [Builder.triggerRef] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun triggerRef(triggerRef: JsonField<String>) = apply { this.triggerRef = triggerRef }

            /** Do not set directly. Server will automatically populate this field. */
            fun wbUserId(wbUserId: String?) = wbUserId(JsonField.ofNullable(wbUserId))

            /** Alias for calling [Builder.wbUserId] with `wbUserId.orElse(null)`. */
            fun wbUserId(wbUserId: Optional<String>) = wbUserId(wbUserId.getOrNull())

            /**
             * Sets [Builder.wbUserId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.wbUserId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun wbUserId(wbUserId: JsonField<String>) = apply { this.wbUserId = wbUserId }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .feedbackId()
             * .feedbackType()
             * .payload()
             * .projectId()
             * .weaveRef()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("feedbackId", feedbackId),
                    checkRequired("feedbackType", feedbackType),
                    checkRequired("payload", payload),
                    checkRequired("projectId", projectId),
                    checkRequired("weaveRef", weaveRef),
                    id,
                    annotationRef,
                    callRef,
                    creator,
                    runnableRef,
                    triggerRef,
                    wbUserId,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            feedbackId()
            feedbackType()
            payload().validate()
            projectId()
            weaveRef()
            id()
            annotationRef()
            callRef()
            creator()
            runnableRef()
            triggerRef()
            wbUserId()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: WeaveTraceInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (feedbackId.asKnown().isPresent) 1 else 0) +
                (if (feedbackType.asKnown().isPresent) 1 else 0) +
                (payload.asKnown().getOrNull()?.validity() ?: 0) +
                (if (projectId.asKnown().isPresent) 1 else 0) +
                (if (weaveRef.asKnown().isPresent) 1 else 0) +
                (if (id.asKnown().isPresent) 1 else 0) +
                (if (annotationRef.asKnown().isPresent) 1 else 0) +
                (if (callRef.asKnown().isPresent) 1 else 0) +
                (if (creator.asKnown().isPresent) 1 else 0) +
                (if (runnableRef.asKnown().isPresent) 1 else 0) +
                (if (triggerRef.asKnown().isPresent) 1 else 0) +
                (if (wbUserId.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                feedbackId == other.feedbackId &&
                feedbackType == other.feedbackType &&
                payload == other.payload &&
                projectId == other.projectId &&
                weaveRef == other.weaveRef &&
                id == other.id &&
                annotationRef == other.annotationRef &&
                callRef == other.callRef &&
                creator == other.creator &&
                runnableRef == other.runnableRef &&
                triggerRef == other.triggerRef &&
                wbUserId == other.wbUserId &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                feedbackId,
                feedbackType,
                payload,
                projectId,
                weaveRef,
                id,
                annotationRef,
                callRef,
                creator,
                runnableRef,
                triggerRef,
                wbUserId,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{feedbackId=$feedbackId, feedbackType=$feedbackType, payload=$payload, projectId=$projectId, weaveRef=$weaveRef, id=$id, annotationRef=$annotationRef, callRef=$callRef, creator=$creator, runnableRef=$runnableRef, triggerRef=$triggerRef, wbUserId=$wbUserId, additionalProperties=$additionalProperties}"
    }

    class Payload
    @JsonCreator
    private constructor(
        @com.fasterxml.jackson.annotation.JsonValue
        private val additionalProperties: Map<String, JsonValue>
    ) {

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Payload]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Payload]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(payload: Payload) = apply {
                additionalProperties = payload.additionalProperties.toMutableMap()
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [Payload].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Payload = Payload(additionalProperties.toImmutable())
        }

        private var validated: Boolean = false

        fun validate(): Payload = apply {
            if (validated) {
                return@apply
            }

            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: WeaveTraceInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            additionalProperties.count { (_, value) -> !value.isNull() && !value.isMissing() }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Payload && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Payload{additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is FeedbackReplaceParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "FeedbackReplaceParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
