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
import java.util.Collections
import java.util.Objects
import kotlin.jvm.optionals.getOrNull

class CostCreateResponse
private constructor(
    private val ids: JsonField<List<List<JsonValue>>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("ids")
        @ExcludeMissing
        ids: JsonField<List<List<JsonValue>>> = JsonMissing.of()
    ) : this(ids, mutableMapOf())

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun ids(): List<List<JsonValue>> = ids.getRequired("ids")

    /**
     * Returns the raw JSON value of [ids].
     *
     * Unlike [ids], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("ids") @ExcludeMissing fun _ids(): JsonField<List<List<JsonValue>>> = ids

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
         * Returns a mutable builder for constructing an instance of [CostCreateResponse].
         *
         * The following fields are required:
         * ```java
         * .ids()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [CostCreateResponse]. */
    class Builder internal constructor() {

        private var ids: JsonField<MutableList<List<JsonValue>>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(costCreateResponse: CostCreateResponse) = apply {
            ids = costCreateResponse.ids.map { it.toMutableList() }
            additionalProperties = costCreateResponse.additionalProperties.toMutableMap()
        }

        fun ids(ids: List<List<JsonValue>>) = ids(JsonField.of(ids))

        /**
         * Sets [Builder.ids] to an arbitrary JSON value.
         *
         * You should usually call [Builder.ids] with a well-typed `List<List<JsonValue>>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun ids(ids: JsonField<List<List<JsonValue>>>) = apply {
            this.ids = ids.map { it.toMutableList() }
        }

        /**
         * Adds a single [List<JsonValue>] to [ids].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addId(id: List<JsonValue>) = apply {
            ids = (ids ?: JsonField.of(mutableListOf())).also { checkKnown("ids", it).add(id) }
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
         * Returns an immutable instance of [CostCreateResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .ids()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): CostCreateResponse =
            CostCreateResponse(
                checkRequired("ids", ids).map { it.toImmutable() },
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    fun validate(): CostCreateResponse = apply {
        if (validated) {
            return@apply
        }

        ids()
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
    internal fun validity(): Int = (ids.asKnown().getOrNull()?.sumOf { it.size.toInt() } ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CostCreateResponse &&
            ids == other.ids &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(ids, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "CostCreateResponse{ids=$ids, additionalProperties=$additionalProperties}"
}
