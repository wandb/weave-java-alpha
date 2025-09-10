// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.tables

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
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class TableQueryResponse
private constructor(
    private val rows: JsonField<List<Row>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("rows") @ExcludeMissing rows: JsonField<List<Row>> = JsonMissing.of()
    ) : this(rows, mutableMapOf())

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun rows(): List<Row> = rows.getRequired("rows")

    /**
     * Returns the raw JSON value of [rows].
     *
     * Unlike [rows], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("rows") @ExcludeMissing fun _rows(): JsonField<List<Row>> = rows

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
         * Returns a mutable builder for constructing an instance of [TableQueryResponse].
         *
         * The following fields are required:
         * ```java
         * .rows()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [TableQueryResponse]. */
    class Builder internal constructor() {

        private var rows: JsonField<MutableList<Row>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(tableQueryResponse: TableQueryResponse) = apply {
            rows = tableQueryResponse.rows.map { it.toMutableList() }
            additionalProperties = tableQueryResponse.additionalProperties.toMutableMap()
        }

        fun rows(rows: List<Row>) = rows(JsonField.of(rows))

        /**
         * Sets [Builder.rows] to an arbitrary JSON value.
         *
         * You should usually call [Builder.rows] with a well-typed `List<Row>` value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun rows(rows: JsonField<List<Row>>) = apply { this.rows = rows.map { it.toMutableList() } }

        /**
         * Adds a single [Row] to [rows].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addRow(row: Row) = apply {
            rows = (rows ?: JsonField.of(mutableListOf())).also { checkKnown("rows", it).add(row) }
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
         * Returns an immutable instance of [TableQueryResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .rows()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): TableQueryResponse =
            TableQueryResponse(
                checkRequired("rows", rows).map { it.toImmutable() },
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    fun validate(): TableQueryResponse = apply {
        if (validated) {
            return@apply
        }

        rows().forEach { it.validate() }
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
        (rows.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

    class Row
    private constructor(
        private val digest: JsonField<String>,
        private val val_: JsonValue,
        private val originalIndex: JsonField<Long>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("digest") @ExcludeMissing digest: JsonField<String> = JsonMissing.of(),
            @JsonProperty("val") @ExcludeMissing val_: JsonValue = JsonMissing.of(),
            @JsonProperty("original_index")
            @ExcludeMissing
            originalIndex: JsonField<Long> = JsonMissing.of(),
        ) : this(digest, val_, originalIndex, mutableMapOf())

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun digest(): String = digest.getRequired("digest")

        @JsonProperty("val") @ExcludeMissing fun _val_(): JsonValue = val_

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun originalIndex(): Optional<Long> = originalIndex.getOptional("original_index")

        /**
         * Returns the raw JSON value of [digest].
         *
         * Unlike [digest], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("digest") @ExcludeMissing fun _digest(): JsonField<String> = digest

        /**
         * Returns the raw JSON value of [originalIndex].
         *
         * Unlike [originalIndex], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("original_index")
        @ExcludeMissing
        fun _originalIndex(): JsonField<Long> = originalIndex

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
             * Returns a mutable builder for constructing an instance of [Row].
             *
             * The following fields are required:
             * ```java
             * .digest()
             * .val_()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Row]. */
        class Builder internal constructor() {

            private var digest: JsonField<String>? = null
            private var val_: JsonValue? = null
            private var originalIndex: JsonField<Long> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(row: Row) = apply {
                digest = row.digest
                val_ = row.val_
                originalIndex = row.originalIndex
                additionalProperties = row.additionalProperties.toMutableMap()
            }

            fun digest(digest: String) = digest(JsonField.of(digest))

            /**
             * Sets [Builder.digest] to an arbitrary JSON value.
             *
             * You should usually call [Builder.digest] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun digest(digest: JsonField<String>) = apply { this.digest = digest }

            fun val_(val_: JsonValue) = apply { this.val_ = val_ }

            fun originalIndex(originalIndex: Long?) =
                originalIndex(JsonField.ofNullable(originalIndex))

            /**
             * Alias for [Builder.originalIndex].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun originalIndex(originalIndex: Long) = originalIndex(originalIndex as Long?)

            /** Alias for calling [Builder.originalIndex] with `originalIndex.orElse(null)`. */
            fun originalIndex(originalIndex: Optional<Long>) =
                originalIndex(originalIndex.getOrNull())

            /**
             * Sets [Builder.originalIndex] to an arbitrary JSON value.
             *
             * You should usually call [Builder.originalIndex] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun originalIndex(originalIndex: JsonField<Long>) = apply {
                this.originalIndex = originalIndex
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
             * Returns an immutable instance of [Row].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .digest()
             * .val_()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Row =
                Row(
                    checkRequired("digest", digest),
                    checkRequired("val_", val_),
                    originalIndex,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        fun validate(): Row = apply {
            if (validated) {
                return@apply
            }

            digest()
            originalIndex()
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
            (if (digest.asKnown().isPresent) 1 else 0) +
                (if (originalIndex.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Row &&
                digest == other.digest &&
                val_ == other.val_ &&
                originalIndex == other.originalIndex &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(digest, val_, originalIndex, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Row{digest=$digest, val_=$val_, originalIndex=$originalIndex, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is TableQueryResponse &&
            rows == other.rows &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(rows, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "TableQueryResponse{rows=$rows, additionalProperties=$additionalProperties}"
}
