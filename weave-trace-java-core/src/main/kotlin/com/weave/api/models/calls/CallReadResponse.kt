// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.calls

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.weave.api.core.ExcludeMissing
import com.weave.api.core.JsonField
import com.weave.api.core.JsonMissing
import com.weave.api.core.JsonValue
import com.weave.api.core.checkRequired
import com.weave.api.core.toImmutable
import com.weave.api.errors.WeaveTraceInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class CallReadResponse
private constructor(
    private val call: JsonField<Call>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("call") @ExcludeMissing call: JsonField<Call> = JsonMissing.of()
    ) : this(call, mutableMapOf())

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun call(): Optional<Call> = call.getOptional("call")

    /**
     * Returns the raw JSON value of [call].
     *
     * Unlike [call], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("call") @ExcludeMissing fun _call(): JsonField<Call> = call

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
         * Returns a mutable builder for constructing an instance of [CallReadResponse].
         *
         * The following fields are required:
         * ```java
         * .call()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [CallReadResponse]. */
    class Builder internal constructor() {

        private var call: JsonField<Call>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(callReadResponse: CallReadResponse) = apply {
            call = callReadResponse.call
            additionalProperties = callReadResponse.additionalProperties.toMutableMap()
        }

        fun call(call: Call?) = call(JsonField.ofNullable(call))

        /** Alias for calling [Builder.call] with `call.orElse(null)`. */
        fun call(call: Optional<Call>) = call(call.getOrNull())

        /**
         * Sets [Builder.call] to an arbitrary JSON value.
         *
         * You should usually call [Builder.call] with a well-typed [Call] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun call(call: JsonField<Call>) = apply { this.call = call }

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
         * Returns an immutable instance of [CallReadResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .call()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): CallReadResponse =
            CallReadResponse(checkRequired("call", call), additionalProperties.toMutableMap())
    }

    private var validated: Boolean = false

    fun validate(): CallReadResponse = apply {
        if (validated) {
            return@apply
        }

        call().ifPresent { it.validate() }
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic internal fun validity(): Int = (call.asKnown().getOrNull()?.validity() ?: 0)

    class Call
    private constructor(
        private val id: JsonField<String>,
        private val attributes: JsonField<Attributes>,
        private val inputs: JsonField<Inputs>,
        private val opName: JsonField<String>,
        private val projectId: JsonField<String>,
        private val startedAt: JsonField<OffsetDateTime>,
        private val traceId: JsonField<String>,
        private val deletedAt: JsonField<OffsetDateTime>,
        private val displayName: JsonField<String>,
        private val endedAt: JsonField<OffsetDateTime>,
        private val exception: JsonField<String>,
        private val output: JsonValue,
        private val parentId: JsonField<String>,
        private val storageSizeBytes: JsonField<Long>,
        private val summary: JsonField<Summary>,
        private val threadId: JsonField<String>,
        private val totalStorageSizeBytes: JsonField<Long>,
        private val turnId: JsonField<String>,
        private val wbRunId: JsonField<String>,
        private val wbRunStep: JsonField<Long>,
        private val wbUserId: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
            @JsonProperty("attributes")
            @ExcludeMissing
            attributes: JsonField<Attributes> = JsonMissing.of(),
            @JsonProperty("inputs") @ExcludeMissing inputs: JsonField<Inputs> = JsonMissing.of(),
            @JsonProperty("op_name") @ExcludeMissing opName: JsonField<String> = JsonMissing.of(),
            @JsonProperty("project_id")
            @ExcludeMissing
            projectId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("started_at")
            @ExcludeMissing
            startedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("trace_id") @ExcludeMissing traceId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("deleted_at")
            @ExcludeMissing
            deletedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("display_name")
            @ExcludeMissing
            displayName: JsonField<String> = JsonMissing.of(),
            @JsonProperty("ended_at")
            @ExcludeMissing
            endedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("exception")
            @ExcludeMissing
            exception: JsonField<String> = JsonMissing.of(),
            @JsonProperty("output") @ExcludeMissing output: JsonValue = JsonMissing.of(),
            @JsonProperty("parent_id")
            @ExcludeMissing
            parentId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("storage_size_bytes")
            @ExcludeMissing
            storageSizeBytes: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("summary") @ExcludeMissing summary: JsonField<Summary> = JsonMissing.of(),
            @JsonProperty("thread_id")
            @ExcludeMissing
            threadId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("total_storage_size_bytes")
            @ExcludeMissing
            totalStorageSizeBytes: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("turn_id") @ExcludeMissing turnId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("wb_run_id")
            @ExcludeMissing
            wbRunId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("wb_run_step")
            @ExcludeMissing
            wbRunStep: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("wb_user_id")
            @ExcludeMissing
            wbUserId: JsonField<String> = JsonMissing.of(),
        ) : this(
            id,
            attributes,
            inputs,
            opName,
            projectId,
            startedAt,
            traceId,
            deletedAt,
            displayName,
            endedAt,
            exception,
            output,
            parentId,
            storageSizeBytes,
            summary,
            threadId,
            totalStorageSizeBytes,
            turnId,
            wbRunId,
            wbRunStep,
            wbUserId,
            mutableMapOf(),
        )

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun id(): String = id.getRequired("id")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun attributes(): Attributes = attributes.getRequired("attributes")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun inputs(): Inputs = inputs.getRequired("inputs")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun opName(): String = opName.getRequired("op_name")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun projectId(): String = projectId.getRequired("project_id")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun startedAt(): OffsetDateTime = startedAt.getRequired("started_at")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun traceId(): String = traceId.getRequired("trace_id")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun deletedAt(): Optional<OffsetDateTime> = deletedAt.getOptional("deleted_at")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun displayName(): Optional<String> = displayName.getOptional("display_name")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun endedAt(): Optional<OffsetDateTime> = endedAt.getOptional("ended_at")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun exception(): Optional<String> = exception.getOptional("exception")

        @JsonProperty("output") @ExcludeMissing fun _output(): JsonValue = output

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun parentId(): Optional<String> = parentId.getOptional("parent_id")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun storageSizeBytes(): Optional<Long> = storageSizeBytes.getOptional("storage_size_bytes")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun summary(): Optional<Summary> = summary.getOptional("summary")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun threadId(): Optional<String> = threadId.getOptional("thread_id")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun totalStorageSizeBytes(): Optional<Long> =
            totalStorageSizeBytes.getOptional("total_storage_size_bytes")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun turnId(): Optional<String> = turnId.getOptional("turn_id")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun wbRunId(): Optional<String> = wbRunId.getOptional("wb_run_id")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun wbRunStep(): Optional<Long> = wbRunStep.getOptional("wb_run_step")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun wbUserId(): Optional<String> = wbUserId.getOptional("wb_user_id")

        /**
         * Returns the raw JSON value of [id].
         *
         * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

        /**
         * Returns the raw JSON value of [attributes].
         *
         * Unlike [attributes], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("attributes")
        @ExcludeMissing
        fun _attributes(): JsonField<Attributes> = attributes

        /**
         * Returns the raw JSON value of [inputs].
         *
         * Unlike [inputs], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("inputs") @ExcludeMissing fun _inputs(): JsonField<Inputs> = inputs

        /**
         * Returns the raw JSON value of [opName].
         *
         * Unlike [opName], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("op_name") @ExcludeMissing fun _opName(): JsonField<String> = opName

        /**
         * Returns the raw JSON value of [projectId].
         *
         * Unlike [projectId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("project_id") @ExcludeMissing fun _projectId(): JsonField<String> = projectId

        /**
         * Returns the raw JSON value of [startedAt].
         *
         * Unlike [startedAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("started_at")
        @ExcludeMissing
        fun _startedAt(): JsonField<OffsetDateTime> = startedAt

        /**
         * Returns the raw JSON value of [traceId].
         *
         * Unlike [traceId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("trace_id") @ExcludeMissing fun _traceId(): JsonField<String> = traceId

        /**
         * Returns the raw JSON value of [deletedAt].
         *
         * Unlike [deletedAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("deleted_at")
        @ExcludeMissing
        fun _deletedAt(): JsonField<OffsetDateTime> = deletedAt

        /**
         * Returns the raw JSON value of [displayName].
         *
         * Unlike [displayName], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("display_name")
        @ExcludeMissing
        fun _displayName(): JsonField<String> = displayName

        /**
         * Returns the raw JSON value of [endedAt].
         *
         * Unlike [endedAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("ended_at")
        @ExcludeMissing
        fun _endedAt(): JsonField<OffsetDateTime> = endedAt

        /**
         * Returns the raw JSON value of [exception].
         *
         * Unlike [exception], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("exception") @ExcludeMissing fun _exception(): JsonField<String> = exception

        /**
         * Returns the raw JSON value of [parentId].
         *
         * Unlike [parentId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("parent_id") @ExcludeMissing fun _parentId(): JsonField<String> = parentId

        /**
         * Returns the raw JSON value of [storageSizeBytes].
         *
         * Unlike [storageSizeBytes], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("storage_size_bytes")
        @ExcludeMissing
        fun _storageSizeBytes(): JsonField<Long> = storageSizeBytes

        /**
         * Returns the raw JSON value of [summary].
         *
         * Unlike [summary], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("summary") @ExcludeMissing fun _summary(): JsonField<Summary> = summary

        /**
         * Returns the raw JSON value of [threadId].
         *
         * Unlike [threadId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("thread_id") @ExcludeMissing fun _threadId(): JsonField<String> = threadId

        /**
         * Returns the raw JSON value of [totalStorageSizeBytes].
         *
         * Unlike [totalStorageSizeBytes], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("total_storage_size_bytes")
        @ExcludeMissing
        fun _totalStorageSizeBytes(): JsonField<Long> = totalStorageSizeBytes

        /**
         * Returns the raw JSON value of [turnId].
         *
         * Unlike [turnId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("turn_id") @ExcludeMissing fun _turnId(): JsonField<String> = turnId

        /**
         * Returns the raw JSON value of [wbRunId].
         *
         * Unlike [wbRunId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("wb_run_id") @ExcludeMissing fun _wbRunId(): JsonField<String> = wbRunId

        /**
         * Returns the raw JSON value of [wbRunStep].
         *
         * Unlike [wbRunStep], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("wb_run_step") @ExcludeMissing fun _wbRunStep(): JsonField<Long> = wbRunStep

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
             * Returns a mutable builder for constructing an instance of [Call].
             *
             * The following fields are required:
             * ```java
             * .id()
             * .attributes()
             * .inputs()
             * .opName()
             * .projectId()
             * .startedAt()
             * .traceId()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Call]. */
        class Builder internal constructor() {

            private var id: JsonField<String>? = null
            private var attributes: JsonField<Attributes>? = null
            private var inputs: JsonField<Inputs>? = null
            private var opName: JsonField<String>? = null
            private var projectId: JsonField<String>? = null
            private var startedAt: JsonField<OffsetDateTime>? = null
            private var traceId: JsonField<String>? = null
            private var deletedAt: JsonField<OffsetDateTime> = JsonMissing.of()
            private var displayName: JsonField<String> = JsonMissing.of()
            private var endedAt: JsonField<OffsetDateTime> = JsonMissing.of()
            private var exception: JsonField<String> = JsonMissing.of()
            private var output: JsonValue = JsonMissing.of()
            private var parentId: JsonField<String> = JsonMissing.of()
            private var storageSizeBytes: JsonField<Long> = JsonMissing.of()
            private var summary: JsonField<Summary> = JsonMissing.of()
            private var threadId: JsonField<String> = JsonMissing.of()
            private var totalStorageSizeBytes: JsonField<Long> = JsonMissing.of()
            private var turnId: JsonField<String> = JsonMissing.of()
            private var wbRunId: JsonField<String> = JsonMissing.of()
            private var wbRunStep: JsonField<Long> = JsonMissing.of()
            private var wbUserId: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(call: Call) = apply {
                id = call.id
                attributes = call.attributes
                inputs = call.inputs
                opName = call.opName
                projectId = call.projectId
                startedAt = call.startedAt
                traceId = call.traceId
                deletedAt = call.deletedAt
                displayName = call.displayName
                endedAt = call.endedAt
                exception = call.exception
                output = call.output
                parentId = call.parentId
                storageSizeBytes = call.storageSizeBytes
                summary = call.summary
                threadId = call.threadId
                totalStorageSizeBytes = call.totalStorageSizeBytes
                turnId = call.turnId
                wbRunId = call.wbRunId
                wbRunStep = call.wbRunStep
                wbUserId = call.wbUserId
                additionalProperties = call.additionalProperties.toMutableMap()
            }

            fun id(id: String) = id(JsonField.of(id))

            /**
             * Sets [Builder.id] to an arbitrary JSON value.
             *
             * You should usually call [Builder.id] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun id(id: JsonField<String>) = apply { this.id = id }

            fun attributes(attributes: Attributes) = attributes(JsonField.of(attributes))

            /**
             * Sets [Builder.attributes] to an arbitrary JSON value.
             *
             * You should usually call [Builder.attributes] with a well-typed [Attributes] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun attributes(attributes: JsonField<Attributes>) = apply {
                this.attributes = attributes
            }

            fun inputs(inputs: Inputs) = inputs(JsonField.of(inputs))

            /**
             * Sets [Builder.inputs] to an arbitrary JSON value.
             *
             * You should usually call [Builder.inputs] with a well-typed [Inputs] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun inputs(inputs: JsonField<Inputs>) = apply { this.inputs = inputs }

            fun opName(opName: String) = opName(JsonField.of(opName))

            /**
             * Sets [Builder.opName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.opName] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun opName(opName: JsonField<String>) = apply { this.opName = opName }

            fun projectId(projectId: String) = projectId(JsonField.of(projectId))

            /**
             * Sets [Builder.projectId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.projectId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun projectId(projectId: JsonField<String>) = apply { this.projectId = projectId }

            fun startedAt(startedAt: OffsetDateTime) = startedAt(JsonField.of(startedAt))

            /**
             * Sets [Builder.startedAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.startedAt] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun startedAt(startedAt: JsonField<OffsetDateTime>) = apply {
                this.startedAt = startedAt
            }

            fun traceId(traceId: String) = traceId(JsonField.of(traceId))

            /**
             * Sets [Builder.traceId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.traceId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun traceId(traceId: JsonField<String>) = apply { this.traceId = traceId }

            fun deletedAt(deletedAt: OffsetDateTime?) = deletedAt(JsonField.ofNullable(deletedAt))

            /** Alias for calling [Builder.deletedAt] with `deletedAt.orElse(null)`. */
            fun deletedAt(deletedAt: Optional<OffsetDateTime>) = deletedAt(deletedAt.getOrNull())

            /**
             * Sets [Builder.deletedAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.deletedAt] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun deletedAt(deletedAt: JsonField<OffsetDateTime>) = apply {
                this.deletedAt = deletedAt
            }

            fun displayName(displayName: String?) = displayName(JsonField.ofNullable(displayName))

            /** Alias for calling [Builder.displayName] with `displayName.orElse(null)`. */
            fun displayName(displayName: Optional<String>) = displayName(displayName.getOrNull())

            /**
             * Sets [Builder.displayName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.displayName] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun displayName(displayName: JsonField<String>) = apply {
                this.displayName = displayName
            }

            fun endedAt(endedAt: OffsetDateTime?) = endedAt(JsonField.ofNullable(endedAt))

            /** Alias for calling [Builder.endedAt] with `endedAt.orElse(null)`. */
            fun endedAt(endedAt: Optional<OffsetDateTime>) = endedAt(endedAt.getOrNull())

            /**
             * Sets [Builder.endedAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.endedAt] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun endedAt(endedAt: JsonField<OffsetDateTime>) = apply { this.endedAt = endedAt }

            fun exception(exception: String?) = exception(JsonField.ofNullable(exception))

            /** Alias for calling [Builder.exception] with `exception.orElse(null)`. */
            fun exception(exception: Optional<String>) = exception(exception.getOrNull())

            /**
             * Sets [Builder.exception] to an arbitrary JSON value.
             *
             * You should usually call [Builder.exception] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun exception(exception: JsonField<String>) = apply { this.exception = exception }

            fun output(output: JsonValue) = apply { this.output = output }

            fun parentId(parentId: String?) = parentId(JsonField.ofNullable(parentId))

            /** Alias for calling [Builder.parentId] with `parentId.orElse(null)`. */
            fun parentId(parentId: Optional<String>) = parentId(parentId.getOrNull())

            /**
             * Sets [Builder.parentId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.parentId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun parentId(parentId: JsonField<String>) = apply { this.parentId = parentId }

            fun storageSizeBytes(storageSizeBytes: Long?) =
                storageSizeBytes(JsonField.ofNullable(storageSizeBytes))

            /**
             * Alias for [Builder.storageSizeBytes].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun storageSizeBytes(storageSizeBytes: Long) =
                storageSizeBytes(storageSizeBytes as Long?)

            /**
             * Alias for calling [Builder.storageSizeBytes] with `storageSizeBytes.orElse(null)`.
             */
            fun storageSizeBytes(storageSizeBytes: Optional<Long>) =
                storageSizeBytes(storageSizeBytes.getOrNull())

            /**
             * Sets [Builder.storageSizeBytes] to an arbitrary JSON value.
             *
             * You should usually call [Builder.storageSizeBytes] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun storageSizeBytes(storageSizeBytes: JsonField<Long>) = apply {
                this.storageSizeBytes = storageSizeBytes
            }

            fun summary(summary: Summary) = summary(JsonField.of(summary))

            /**
             * Sets [Builder.summary] to an arbitrary JSON value.
             *
             * You should usually call [Builder.summary] with a well-typed [Summary] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun summary(summary: JsonField<Summary>) = apply { this.summary = summary }

            fun threadId(threadId: String?) = threadId(JsonField.ofNullable(threadId))

            /** Alias for calling [Builder.threadId] with `threadId.orElse(null)`. */
            fun threadId(threadId: Optional<String>) = threadId(threadId.getOrNull())

            /**
             * Sets [Builder.threadId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.threadId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun threadId(threadId: JsonField<String>) = apply { this.threadId = threadId }

            fun totalStorageSizeBytes(totalStorageSizeBytes: Long?) =
                totalStorageSizeBytes(JsonField.ofNullable(totalStorageSizeBytes))

            /**
             * Alias for [Builder.totalStorageSizeBytes].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun totalStorageSizeBytes(totalStorageSizeBytes: Long) =
                totalStorageSizeBytes(totalStorageSizeBytes as Long?)

            /**
             * Alias for calling [Builder.totalStorageSizeBytes] with
             * `totalStorageSizeBytes.orElse(null)`.
             */
            fun totalStorageSizeBytes(totalStorageSizeBytes: Optional<Long>) =
                totalStorageSizeBytes(totalStorageSizeBytes.getOrNull())

            /**
             * Sets [Builder.totalStorageSizeBytes] to an arbitrary JSON value.
             *
             * You should usually call [Builder.totalStorageSizeBytes] with a well-typed [Long]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun totalStorageSizeBytes(totalStorageSizeBytes: JsonField<Long>) = apply {
                this.totalStorageSizeBytes = totalStorageSizeBytes
            }

            fun turnId(turnId: String?) = turnId(JsonField.ofNullable(turnId))

            /** Alias for calling [Builder.turnId] with `turnId.orElse(null)`. */
            fun turnId(turnId: Optional<String>) = turnId(turnId.getOrNull())

            /**
             * Sets [Builder.turnId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.turnId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun turnId(turnId: JsonField<String>) = apply { this.turnId = turnId }

            fun wbRunId(wbRunId: String?) = wbRunId(JsonField.ofNullable(wbRunId))

            /** Alias for calling [Builder.wbRunId] with `wbRunId.orElse(null)`. */
            fun wbRunId(wbRunId: Optional<String>) = wbRunId(wbRunId.getOrNull())

            /**
             * Sets [Builder.wbRunId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.wbRunId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun wbRunId(wbRunId: JsonField<String>) = apply { this.wbRunId = wbRunId }

            fun wbRunStep(wbRunStep: Long?) = wbRunStep(JsonField.ofNullable(wbRunStep))

            /**
             * Alias for [Builder.wbRunStep].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun wbRunStep(wbRunStep: Long) = wbRunStep(wbRunStep as Long?)

            /** Alias for calling [Builder.wbRunStep] with `wbRunStep.orElse(null)`. */
            fun wbRunStep(wbRunStep: Optional<Long>) = wbRunStep(wbRunStep.getOrNull())

            /**
             * Sets [Builder.wbRunStep] to an arbitrary JSON value.
             *
             * You should usually call [Builder.wbRunStep] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun wbRunStep(wbRunStep: JsonField<Long>) = apply { this.wbRunStep = wbRunStep }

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
             * Returns an immutable instance of [Call].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .id()
             * .attributes()
             * .inputs()
             * .opName()
             * .projectId()
             * .startedAt()
             * .traceId()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Call =
                Call(
                    checkRequired("id", id),
                    checkRequired("attributes", attributes),
                    checkRequired("inputs", inputs),
                    checkRequired("opName", opName),
                    checkRequired("projectId", projectId),
                    checkRequired("startedAt", startedAt),
                    checkRequired("traceId", traceId),
                    deletedAt,
                    displayName,
                    endedAt,
                    exception,
                    output,
                    parentId,
                    storageSizeBytes,
                    summary,
                    threadId,
                    totalStorageSizeBytes,
                    turnId,
                    wbRunId,
                    wbRunStep,
                    wbUserId,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        fun validate(): Call = apply {
            if (validated) {
                return@apply
            }

            id()
            attributes().validate()
            inputs().validate()
            opName()
            projectId()
            startedAt()
            traceId()
            deletedAt()
            displayName()
            endedAt()
            exception()
            parentId()
            storageSizeBytes()
            summary().ifPresent { it.validate() }
            threadId()
            totalStorageSizeBytes()
            turnId()
            wbRunId()
            wbRunStep()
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
            (if (id.asKnown().isPresent) 1 else 0) +
                (attributes.asKnown().getOrNull()?.validity() ?: 0) +
                (inputs.asKnown().getOrNull()?.validity() ?: 0) +
                (if (opName.asKnown().isPresent) 1 else 0) +
                (if (projectId.asKnown().isPresent) 1 else 0) +
                (if (startedAt.asKnown().isPresent) 1 else 0) +
                (if (traceId.asKnown().isPresent) 1 else 0) +
                (if (deletedAt.asKnown().isPresent) 1 else 0) +
                (if (displayName.asKnown().isPresent) 1 else 0) +
                (if (endedAt.asKnown().isPresent) 1 else 0) +
                (if (exception.asKnown().isPresent) 1 else 0) +
                (if (parentId.asKnown().isPresent) 1 else 0) +
                (if (storageSizeBytes.asKnown().isPresent) 1 else 0) +
                (summary.asKnown().getOrNull()?.validity() ?: 0) +
                (if (threadId.asKnown().isPresent) 1 else 0) +
                (if (totalStorageSizeBytes.asKnown().isPresent) 1 else 0) +
                (if (turnId.asKnown().isPresent) 1 else 0) +
                (if (wbRunId.asKnown().isPresent) 1 else 0) +
                (if (wbRunStep.asKnown().isPresent) 1 else 0) +
                (if (wbUserId.asKnown().isPresent) 1 else 0)

        class Attributes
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

                /** Returns a mutable builder for constructing an instance of [Attributes]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Attributes]. */
            class Builder internal constructor() {

                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(attributes: Attributes) = apply {
                    additionalProperties = attributes.additionalProperties.toMutableMap()
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Attributes].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Attributes = Attributes(additionalProperties.toImmutable())
            }

            private var validated: Boolean = false

            fun validate(): Attributes = apply {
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

                return other is Attributes && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "Attributes{additionalProperties=$additionalProperties}"
        }

        class Inputs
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

                /** Returns a mutable builder for constructing an instance of [Inputs]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Inputs]. */
            class Builder internal constructor() {

                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(inputs: Inputs) = apply {
                    additionalProperties = inputs.additionalProperties.toMutableMap()
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Inputs].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Inputs = Inputs(additionalProperties.toImmutable())
            }

            private var validated: Boolean = false

            fun validate(): Inputs = apply {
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

                return other is Inputs && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "Inputs{additionalProperties=$additionalProperties}"
        }

        class Summary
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

                /** Returns a mutable builder for constructing an instance of [Summary]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Summary]. */
            class Builder internal constructor() {

                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(summary: Summary) = apply {
                    additionalProperties = summary.additionalProperties.toMutableMap()
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Summary].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Summary = Summary(additionalProperties.toImmutable())
            }

            private var validated: Boolean = false

            fun validate(): Summary = apply {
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

                return other is Summary && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "Summary{additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Call &&
                id == other.id &&
                attributes == other.attributes &&
                inputs == other.inputs &&
                opName == other.opName &&
                projectId == other.projectId &&
                startedAt == other.startedAt &&
                traceId == other.traceId &&
                deletedAt == other.deletedAt &&
                displayName == other.displayName &&
                endedAt == other.endedAt &&
                exception == other.exception &&
                output == other.output &&
                parentId == other.parentId &&
                storageSizeBytes == other.storageSizeBytes &&
                summary == other.summary &&
                threadId == other.threadId &&
                totalStorageSizeBytes == other.totalStorageSizeBytes &&
                turnId == other.turnId &&
                wbRunId == other.wbRunId &&
                wbRunStep == other.wbRunStep &&
                wbUserId == other.wbUserId &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                id,
                attributes,
                inputs,
                opName,
                projectId,
                startedAt,
                traceId,
                deletedAt,
                displayName,
                endedAt,
                exception,
                output,
                parentId,
                storageSizeBytes,
                summary,
                threadId,
                totalStorageSizeBytes,
                turnId,
                wbRunId,
                wbRunStep,
                wbUserId,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Call{id=$id, attributes=$attributes, inputs=$inputs, opName=$opName, projectId=$projectId, startedAt=$startedAt, traceId=$traceId, deletedAt=$deletedAt, displayName=$displayName, endedAt=$endedAt, exception=$exception, output=$output, parentId=$parentId, storageSizeBytes=$storageSizeBytes, summary=$summary, threadId=$threadId, totalStorageSizeBytes=$totalStorageSizeBytes, turnId=$turnId, wbRunId=$wbRunId, wbRunStep=$wbRunStep, wbUserId=$wbUserId, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CallReadResponse &&
            call == other.call &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(call, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "CallReadResponse{call=$call, additionalProperties=$additionalProperties}"
}
