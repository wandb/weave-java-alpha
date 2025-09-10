// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.services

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

class ServerInfoRes
private constructor(
    private val minRequiredWeavePythonVersion: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("min_required_weave_python_version")
        @ExcludeMissing
        minRequiredWeavePythonVersion: JsonField<String> = JsonMissing.of()
    ) : this(minRequiredWeavePythonVersion, mutableMapOf())

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun minRequiredWeavePythonVersion(): String =
        minRequiredWeavePythonVersion.getRequired("min_required_weave_python_version")

    /**
     * Returns the raw JSON value of [minRequiredWeavePythonVersion].
     *
     * Unlike [minRequiredWeavePythonVersion], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("min_required_weave_python_version")
    @ExcludeMissing
    fun _minRequiredWeavePythonVersion(): JsonField<String> = minRequiredWeavePythonVersion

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
         * Returns a mutable builder for constructing an instance of [ServerInfoRes].
         *
         * The following fields are required:
         * ```java
         * .minRequiredWeavePythonVersion()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ServerInfoRes]. */
    class Builder internal constructor() {

        private var minRequiredWeavePythonVersion: JsonField<String>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(serverInfoRes: ServerInfoRes) = apply {
            minRequiredWeavePythonVersion = serverInfoRes.minRequiredWeavePythonVersion
            additionalProperties = serverInfoRes.additionalProperties.toMutableMap()
        }

        fun minRequiredWeavePythonVersion(minRequiredWeavePythonVersion: String) =
            minRequiredWeavePythonVersion(JsonField.of(minRequiredWeavePythonVersion))

        /**
         * Sets [Builder.minRequiredWeavePythonVersion] to an arbitrary JSON value.
         *
         * You should usually call [Builder.minRequiredWeavePythonVersion] with a well-typed
         * [String] value instead. This method is primarily for setting the field to an undocumented
         * or not yet supported value.
         */
        fun minRequiredWeavePythonVersion(minRequiredWeavePythonVersion: JsonField<String>) =
            apply {
                this.minRequiredWeavePythonVersion = minRequiredWeavePythonVersion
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
         * Returns an immutable instance of [ServerInfoRes].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .minRequiredWeavePythonVersion()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ServerInfoRes =
            ServerInfoRes(
                checkRequired("minRequiredWeavePythonVersion", minRequiredWeavePythonVersion),
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    fun validate(): ServerInfoRes = apply {
        if (validated) {
            return@apply
        }

        minRequiredWeavePythonVersion()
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
    internal fun validity(): Int = (if (minRequiredWeavePythonVersion.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ServerInfoRes &&
            minRequiredWeavePythonVersion == other.minRequiredWeavePythonVersion &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(minRequiredWeavePythonVersion, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ServerInfoRes{minRequiredWeavePythonVersion=$minRequiredWeavePythonVersion, additionalProperties=$additionalProperties}"
}
