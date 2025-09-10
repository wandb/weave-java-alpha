// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.costs

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.weave.api.core.ExcludeMissing
import com.weave.api.core.JsonField
import com.weave.api.core.JsonMissing
import com.weave.api.core.JsonValue
import com.weave.api.core.checkKnown
import com.weave.api.core.checkRequired
import com.weave.api.core.toImmutable
import com.weave.api.errors.WeaveTraceInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class CostQueryResponse
private constructor(
    private val results: JsonField<List<Result>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("results") @ExcludeMissing results: JsonField<List<Result>> = JsonMissing.of()
    ) : this(results, mutableMapOf())

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun results(): List<Result> = results.getRequired("results")

    /**
     * Returns the raw JSON value of [results].
     *
     * Unlike [results], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("results") @ExcludeMissing fun _results(): JsonField<List<Result>> = results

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
         * Returns a mutable builder for constructing an instance of [CostQueryResponse].
         *
         * The following fields are required:
         * ```java
         * .results()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [CostQueryResponse]. */
    class Builder internal constructor() {

        private var results: JsonField<MutableList<Result>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(costQueryResponse: CostQueryResponse) = apply {
            results = costQueryResponse.results.map { it.toMutableList() }
            additionalProperties = costQueryResponse.additionalProperties.toMutableMap()
        }

        fun results(results: List<Result>) = results(JsonField.of(results))

        /**
         * Sets [Builder.results] to an arbitrary JSON value.
         *
         * You should usually call [Builder.results] with a well-typed `List<Result>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun results(results: JsonField<List<Result>>) = apply {
            this.results = results.map { it.toMutableList() }
        }

        /**
         * Adds a single [Result] to [results].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addResult(result: Result) = apply {
            results =
                (results ?: JsonField.of(mutableListOf())).also {
                    checkKnown("results", it).add(result)
                }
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
         * Returns an immutable instance of [CostQueryResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .results()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): CostQueryResponse =
            CostQueryResponse(
                checkRequired("results", results).map { it.toImmutable() },
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    fun validate(): CostQueryResponse = apply {
        if (validated) {
            return@apply
        }

        results().forEach { it.validate() }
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
    internal fun validity(): Int =
        (results.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

    class Result
    private constructor(
        private val id: JsonField<String>,
        private val completionTokenCost: JsonField<Double>,
        private val completionTokenCostUnit: JsonField<String>,
        private val effectiveDate: JsonField<OffsetDateTime>,
        private val llmId: JsonField<String>,
        private val promptTokenCost: JsonField<Double>,
        private val promptTokenCostUnit: JsonField<String>,
        private val providerId: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
            @JsonProperty("completion_token_cost")
            @ExcludeMissing
            completionTokenCost: JsonField<Double> = JsonMissing.of(),
            @JsonProperty("completion_token_cost_unit")
            @ExcludeMissing
            completionTokenCostUnit: JsonField<String> = JsonMissing.of(),
            @JsonProperty("effective_date")
            @ExcludeMissing
            effectiveDate: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("llm_id") @ExcludeMissing llmId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("prompt_token_cost")
            @ExcludeMissing
            promptTokenCost: JsonField<Double> = JsonMissing.of(),
            @JsonProperty("prompt_token_cost_unit")
            @ExcludeMissing
            promptTokenCostUnit: JsonField<String> = JsonMissing.of(),
            @JsonProperty("provider_id")
            @ExcludeMissing
            providerId: JsonField<String> = JsonMissing.of(),
        ) : this(
            id,
            completionTokenCost,
            completionTokenCostUnit,
            effectiveDate,
            llmId,
            promptTokenCost,
            promptTokenCostUnit,
            providerId,
            mutableMapOf(),
        )

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun id(): Optional<String> = id.getOptional("id")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun completionTokenCost(): Optional<Double> =
            completionTokenCost.getOptional("completion_token_cost")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun completionTokenCostUnit(): Optional<String> =
            completionTokenCostUnit.getOptional("completion_token_cost_unit")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun effectiveDate(): Optional<OffsetDateTime> = effectiveDate.getOptional("effective_date")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun llmId(): Optional<String> = llmId.getOptional("llm_id")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun promptTokenCost(): Optional<Double> = promptTokenCost.getOptional("prompt_token_cost")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun promptTokenCostUnit(): Optional<String> =
            promptTokenCostUnit.getOptional("prompt_token_cost_unit")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun providerId(): Optional<String> = providerId.getOptional("provider_id")

        /**
         * Returns the raw JSON value of [id].
         *
         * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

        /**
         * Returns the raw JSON value of [completionTokenCost].
         *
         * Unlike [completionTokenCost], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("completion_token_cost")
        @ExcludeMissing
        fun _completionTokenCost(): JsonField<Double> = completionTokenCost

        /**
         * Returns the raw JSON value of [completionTokenCostUnit].
         *
         * Unlike [completionTokenCostUnit], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("completion_token_cost_unit")
        @ExcludeMissing
        fun _completionTokenCostUnit(): JsonField<String> = completionTokenCostUnit

        /**
         * Returns the raw JSON value of [effectiveDate].
         *
         * Unlike [effectiveDate], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("effective_date")
        @ExcludeMissing
        fun _effectiveDate(): JsonField<OffsetDateTime> = effectiveDate

        /**
         * Returns the raw JSON value of [llmId].
         *
         * Unlike [llmId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("llm_id") @ExcludeMissing fun _llmId(): JsonField<String> = llmId

        /**
         * Returns the raw JSON value of [promptTokenCost].
         *
         * Unlike [promptTokenCost], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("prompt_token_cost")
        @ExcludeMissing
        fun _promptTokenCost(): JsonField<Double> = promptTokenCost

        /**
         * Returns the raw JSON value of [promptTokenCostUnit].
         *
         * Unlike [promptTokenCostUnit], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("prompt_token_cost_unit")
        @ExcludeMissing
        fun _promptTokenCostUnit(): JsonField<String> = promptTokenCostUnit

        /**
         * Returns the raw JSON value of [providerId].
         *
         * Unlike [providerId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("provider_id")
        @ExcludeMissing
        fun _providerId(): JsonField<String> = providerId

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

            /** Returns a mutable builder for constructing an instance of [Result]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Result]. */
        class Builder internal constructor() {

            private var id: JsonField<String> = JsonMissing.of()
            private var completionTokenCost: JsonField<Double> = JsonMissing.of()
            private var completionTokenCostUnit: JsonField<String> = JsonMissing.of()
            private var effectiveDate: JsonField<OffsetDateTime> = JsonMissing.of()
            private var llmId: JsonField<String> = JsonMissing.of()
            private var promptTokenCost: JsonField<Double> = JsonMissing.of()
            private var promptTokenCostUnit: JsonField<String> = JsonMissing.of()
            private var providerId: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(result: Result) = apply {
                id = result.id
                completionTokenCost = result.completionTokenCost
                completionTokenCostUnit = result.completionTokenCostUnit
                effectiveDate = result.effectiveDate
                llmId = result.llmId
                promptTokenCost = result.promptTokenCost
                promptTokenCostUnit = result.promptTokenCostUnit
                providerId = result.providerId
                additionalProperties = result.additionalProperties.toMutableMap()
            }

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

            fun completionTokenCost(completionTokenCost: Double?) =
                completionTokenCost(JsonField.ofNullable(completionTokenCost))

            /**
             * Alias for [Builder.completionTokenCost].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun completionTokenCost(completionTokenCost: Double) =
                completionTokenCost(completionTokenCost as Double?)

            /**
             * Alias for calling [Builder.completionTokenCost] with
             * `completionTokenCost.orElse(null)`.
             */
            fun completionTokenCost(completionTokenCost: Optional<Double>) =
                completionTokenCost(completionTokenCost.getOrNull())

            /**
             * Sets [Builder.completionTokenCost] to an arbitrary JSON value.
             *
             * You should usually call [Builder.completionTokenCost] with a well-typed [Double]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun completionTokenCost(completionTokenCost: JsonField<Double>) = apply {
                this.completionTokenCost = completionTokenCost
            }

            fun completionTokenCostUnit(completionTokenCostUnit: String?) =
                completionTokenCostUnit(JsonField.ofNullable(completionTokenCostUnit))

            /**
             * Alias for calling [Builder.completionTokenCostUnit] with
             * `completionTokenCostUnit.orElse(null)`.
             */
            fun completionTokenCostUnit(completionTokenCostUnit: Optional<String>) =
                completionTokenCostUnit(completionTokenCostUnit.getOrNull())

            /**
             * Sets [Builder.completionTokenCostUnit] to an arbitrary JSON value.
             *
             * You should usually call [Builder.completionTokenCostUnit] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun completionTokenCostUnit(completionTokenCostUnit: JsonField<String>) = apply {
                this.completionTokenCostUnit = completionTokenCostUnit
            }

            fun effectiveDate(effectiveDate: OffsetDateTime?) =
                effectiveDate(JsonField.ofNullable(effectiveDate))

            /** Alias for calling [Builder.effectiveDate] with `effectiveDate.orElse(null)`. */
            fun effectiveDate(effectiveDate: Optional<OffsetDateTime>) =
                effectiveDate(effectiveDate.getOrNull())

            /**
             * Sets [Builder.effectiveDate] to an arbitrary JSON value.
             *
             * You should usually call [Builder.effectiveDate] with a well-typed [OffsetDateTime]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun effectiveDate(effectiveDate: JsonField<OffsetDateTime>) = apply {
                this.effectiveDate = effectiveDate
            }

            fun llmId(llmId: String?) = llmId(JsonField.ofNullable(llmId))

            /** Alias for calling [Builder.llmId] with `llmId.orElse(null)`. */
            fun llmId(llmId: Optional<String>) = llmId(llmId.getOrNull())

            /**
             * Sets [Builder.llmId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.llmId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun llmId(llmId: JsonField<String>) = apply { this.llmId = llmId }

            fun promptTokenCost(promptTokenCost: Double?) =
                promptTokenCost(JsonField.ofNullable(promptTokenCost))

            /**
             * Alias for [Builder.promptTokenCost].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun promptTokenCost(promptTokenCost: Double) =
                promptTokenCost(promptTokenCost as Double?)

            /** Alias for calling [Builder.promptTokenCost] with `promptTokenCost.orElse(null)`. */
            fun promptTokenCost(promptTokenCost: Optional<Double>) =
                promptTokenCost(promptTokenCost.getOrNull())

            /**
             * Sets [Builder.promptTokenCost] to an arbitrary JSON value.
             *
             * You should usually call [Builder.promptTokenCost] with a well-typed [Double] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun promptTokenCost(promptTokenCost: JsonField<Double>) = apply {
                this.promptTokenCost = promptTokenCost
            }

            fun promptTokenCostUnit(promptTokenCostUnit: String?) =
                promptTokenCostUnit(JsonField.ofNullable(promptTokenCostUnit))

            /**
             * Alias for calling [Builder.promptTokenCostUnit] with
             * `promptTokenCostUnit.orElse(null)`.
             */
            fun promptTokenCostUnit(promptTokenCostUnit: Optional<String>) =
                promptTokenCostUnit(promptTokenCostUnit.getOrNull())

            /**
             * Sets [Builder.promptTokenCostUnit] to an arbitrary JSON value.
             *
             * You should usually call [Builder.promptTokenCostUnit] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun promptTokenCostUnit(promptTokenCostUnit: JsonField<String>) = apply {
                this.promptTokenCostUnit = promptTokenCostUnit
            }

            fun providerId(providerId: String?) = providerId(JsonField.ofNullable(providerId))

            /** Alias for calling [Builder.providerId] with `providerId.orElse(null)`. */
            fun providerId(providerId: Optional<String>) = providerId(providerId.getOrNull())

            /**
             * Sets [Builder.providerId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.providerId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun providerId(providerId: JsonField<String>) = apply { this.providerId = providerId }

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
             * Returns an immutable instance of [Result].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Result =
                Result(
                    id,
                    completionTokenCost,
                    completionTokenCostUnit,
                    effectiveDate,
                    llmId,
                    promptTokenCost,
                    promptTokenCostUnit,
                    providerId,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        fun validate(): Result = apply {
            if (validated) {
                return@apply
            }

            id()
            completionTokenCost()
            completionTokenCostUnit()
            effectiveDate()
            llmId()
            promptTokenCost()
            promptTokenCostUnit()
            providerId()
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
                (if (completionTokenCost.asKnown().isPresent) 1 else 0) +
                (if (completionTokenCostUnit.asKnown().isPresent) 1 else 0) +
                (if (effectiveDate.asKnown().isPresent) 1 else 0) +
                (if (llmId.asKnown().isPresent) 1 else 0) +
                (if (promptTokenCost.asKnown().isPresent) 1 else 0) +
                (if (promptTokenCostUnit.asKnown().isPresent) 1 else 0) +
                (if (providerId.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Result &&
                id == other.id &&
                completionTokenCost == other.completionTokenCost &&
                completionTokenCostUnit == other.completionTokenCostUnit &&
                effectiveDate == other.effectiveDate &&
                llmId == other.llmId &&
                promptTokenCost == other.promptTokenCost &&
                promptTokenCostUnit == other.promptTokenCostUnit &&
                providerId == other.providerId &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                id,
                completionTokenCost,
                completionTokenCostUnit,
                effectiveDate,
                llmId,
                promptTokenCost,
                promptTokenCostUnit,
                providerId,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Result{id=$id, completionTokenCost=$completionTokenCost, completionTokenCostUnit=$completionTokenCostUnit, effectiveDate=$effectiveDate, llmId=$llmId, promptTokenCost=$promptTokenCost, promptTokenCostUnit=$promptTokenCostUnit, providerId=$providerId, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CostQueryResponse &&
            results == other.results &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(results, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "CostQueryResponse{results=$results, additionalProperties=$additionalProperties}"
}
