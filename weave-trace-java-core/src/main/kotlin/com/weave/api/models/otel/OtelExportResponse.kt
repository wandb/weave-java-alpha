// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.otel

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.weave.api.core.ExcludeMissing
import com.weave.api.core.JsonField
import com.weave.api.core.JsonMissing
import com.weave.api.core.JsonValue
import com.weave.api.core.checkRequired
import com.weave.api.errors.WeaveTraceInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class OtelExportResponse
private constructor(
    private val partialSuccess: JsonField<PartialSuccess>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("partial_success")
        @ExcludeMissing
        partialSuccess: JsonField<PartialSuccess> = JsonMissing.of()
    ) : this(partialSuccess, mutableMapOf())

    /**
     * The details of a partially successful export request. When None or rejected_spans is 0, the
     * request was fully accepted.
     *
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun partialSuccess(): Optional<PartialSuccess> = partialSuccess.getOptional("partial_success")

    /**
     * Returns the raw JSON value of [partialSuccess].
     *
     * Unlike [partialSuccess], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("partial_success")
    @ExcludeMissing
    fun _partialSuccess(): JsonField<PartialSuccess> = partialSuccess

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

        /** Returns a mutable builder for constructing an instance of [OtelExportResponse]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [OtelExportResponse]. */
    class Builder internal constructor() {

        private var partialSuccess: JsonField<PartialSuccess> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(otelExportResponse: OtelExportResponse) = apply {
            partialSuccess = otelExportResponse.partialSuccess
            additionalProperties = otelExportResponse.additionalProperties.toMutableMap()
        }

        /**
         * The details of a partially successful export request. When None or rejected_spans is 0,
         * the request was fully accepted.
         */
        fun partialSuccess(partialSuccess: PartialSuccess?) =
            partialSuccess(JsonField.ofNullable(partialSuccess))

        /** Alias for calling [Builder.partialSuccess] with `partialSuccess.orElse(null)`. */
        fun partialSuccess(partialSuccess: Optional<PartialSuccess>) =
            partialSuccess(partialSuccess.getOrNull())

        /**
         * Sets [Builder.partialSuccess] to an arbitrary JSON value.
         *
         * You should usually call [Builder.partialSuccess] with a well-typed [PartialSuccess] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun partialSuccess(partialSuccess: JsonField<PartialSuccess>) = apply {
            this.partialSuccess = partialSuccess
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
         * Returns an immutable instance of [OtelExportResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): OtelExportResponse =
            OtelExportResponse(partialSuccess, additionalProperties.toMutableMap())
    }

    private var validated: Boolean = false

    fun validate(): OtelExportResponse = apply {
        if (validated) {
            return@apply
        }

        partialSuccess().ifPresent { it.validate() }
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
    @JvmSynthetic
    internal fun validity(): Int = (partialSuccess.asKnown().getOrNull()?.validity() ?: 0)

    /**
     * The details of a partially successful export request. When None or rejected_spans is 0, the
     * request was fully accepted.
     */
    class PartialSuccess
    private constructor(
        private val errorMessage: JsonField<String>,
        private val rejectedSpans: JsonField<Long>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("error_message")
            @ExcludeMissing
            errorMessage: JsonField<String> = JsonMissing.of(),
            @JsonProperty("rejected_spans")
            @ExcludeMissing
            rejectedSpans: JsonField<Long> = JsonMissing.of(),
        ) : this(errorMessage, rejectedSpans, mutableMapOf())

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun errorMessage(): String = errorMessage.getRequired("error_message")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun rejectedSpans(): Long = rejectedSpans.getRequired("rejected_spans")

        /**
         * Returns the raw JSON value of [errorMessage].
         *
         * Unlike [errorMessage], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("error_message")
        @ExcludeMissing
        fun _errorMessage(): JsonField<String> = errorMessage

        /**
         * Returns the raw JSON value of [rejectedSpans].
         *
         * Unlike [rejectedSpans], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("rejected_spans")
        @ExcludeMissing
        fun _rejectedSpans(): JsonField<Long> = rejectedSpans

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
             * Returns a mutable builder for constructing an instance of [PartialSuccess].
             *
             * The following fields are required:
             * ```java
             * .errorMessage()
             * .rejectedSpans()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [PartialSuccess]. */
        class Builder internal constructor() {

            private var errorMessage: JsonField<String>? = null
            private var rejectedSpans: JsonField<Long>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(partialSuccess: PartialSuccess) = apply {
                errorMessage = partialSuccess.errorMessage
                rejectedSpans = partialSuccess.rejectedSpans
                additionalProperties = partialSuccess.additionalProperties.toMutableMap()
            }

            fun errorMessage(errorMessage: String) = errorMessage(JsonField.of(errorMessage))

            /**
             * Sets [Builder.errorMessage] to an arbitrary JSON value.
             *
             * You should usually call [Builder.errorMessage] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun errorMessage(errorMessage: JsonField<String>) = apply {
                this.errorMessage = errorMessage
            }

            fun rejectedSpans(rejectedSpans: Long) = rejectedSpans(JsonField.of(rejectedSpans))

            /**
             * Sets [Builder.rejectedSpans] to an arbitrary JSON value.
             *
             * You should usually call [Builder.rejectedSpans] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun rejectedSpans(rejectedSpans: JsonField<Long>) = apply {
                this.rejectedSpans = rejectedSpans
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
             * Returns an immutable instance of [PartialSuccess].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .errorMessage()
             * .rejectedSpans()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): PartialSuccess =
                PartialSuccess(
                    checkRequired("errorMessage", errorMessage),
                    checkRequired("rejectedSpans", rejectedSpans),
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        fun validate(): PartialSuccess = apply {
            if (validated) {
                return@apply
            }

            errorMessage()
            rejectedSpans()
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
            (if (errorMessage.asKnown().isPresent) 1 else 0) +
                (if (rejectedSpans.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is PartialSuccess &&
                errorMessage == other.errorMessage &&
                rejectedSpans == other.rejectedSpans &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(errorMessage, rejectedSpans, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "PartialSuccess{errorMessage=$errorMessage, rejectedSpans=$rejectedSpans, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is OtelExportResponse &&
            partialSuccess == other.partialSuccess &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(partialSuccess, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "OtelExportResponse{partialSuccess=$partialSuccess, additionalProperties=$additionalProperties}"
}
