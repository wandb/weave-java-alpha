// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.objects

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
import com.weave.api.errors.WeaveTraceInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Obj Create */
class ObjectCreateParams
private constructor(
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun obj(): Obj = body.obj()

    /**
     * Returns the raw JSON value of [obj].
     *
     * Unlike [obj], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _obj(): JsonField<Obj> = body._obj()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [ObjectCreateParams].
         *
         * The following fields are required:
         * ```java
         * .obj()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ObjectCreateParams]. */
    class Builder internal constructor() {

        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(objectCreateParams: ObjectCreateParams) = apply {
            body = objectCreateParams.body.toBuilder()
            additionalHeaders = objectCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = objectCreateParams.additionalQueryParams.toBuilder()
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [obj]
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        fun obj(obj: Obj) = apply { body.obj(obj) }

        /**
         * Sets [Builder.obj] to an arbitrary JSON value.
         *
         * You should usually call [Builder.obj] with a well-typed [Obj] value instead. This method
         * is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun obj(obj: JsonField<Obj>) = apply { body.obj(obj) }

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
         * Returns an immutable instance of [ObjectCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .obj()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ObjectCreateParams =
            ObjectCreateParams(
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
        private val obj: JsonField<Obj>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("obj") @ExcludeMissing obj: JsonField<Obj> = JsonMissing.of()
        ) : this(obj, mutableMapOf())

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun obj(): Obj = obj.getRequired("obj")

        /**
         * Returns the raw JSON value of [obj].
         *
         * Unlike [obj], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("obj") @ExcludeMissing fun _obj(): JsonField<Obj> = obj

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
             * .obj()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var obj: JsonField<Obj>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                obj = body.obj
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            fun obj(obj: Obj) = obj(JsonField.of(obj))

            /**
             * Sets [Builder.obj] to an arbitrary JSON value.
             *
             * You should usually call [Builder.obj] with a well-typed [Obj] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun obj(obj: JsonField<Obj>) = apply { this.obj = obj }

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
             * .obj()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body = Body(checkRequired("obj", obj), additionalProperties.toMutableMap())
        }

        private var validated: Boolean = false

        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            obj().validate()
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
        @JvmSynthetic internal fun validity(): Int = (obj.asKnown().getOrNull()?.validity() ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                obj == other.obj &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(obj, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Body{obj=$obj, additionalProperties=$additionalProperties}"
    }

    class Obj
    private constructor(
        private val objectId: JsonField<String>,
        private val projectId: JsonField<String>,
        private val val_: JsonValue,
        private val builtinObjectClass: JsonField<String>,
        private val setBaseObjectClass: JsonField<String>,
        private val wbUserId: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("object_id")
            @ExcludeMissing
            objectId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("project_id")
            @ExcludeMissing
            projectId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("val") @ExcludeMissing val_: JsonValue = JsonMissing.of(),
            @JsonProperty("builtin_object_class")
            @ExcludeMissing
            builtinObjectClass: JsonField<String> = JsonMissing.of(),
            @JsonProperty("set_base_object_class")
            @ExcludeMissing
            setBaseObjectClass: JsonField<String> = JsonMissing.of(),
            @JsonProperty("wb_user_id")
            @ExcludeMissing
            wbUserId: JsonField<String> = JsonMissing.of(),
        ) : this(
            objectId,
            projectId,
            val_,
            builtinObjectClass,
            setBaseObjectClass,
            wbUserId,
            mutableMapOf(),
        )

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun objectId(): String = objectId.getRequired("object_id")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun projectId(): String = projectId.getRequired("project_id")

        @JsonProperty("val") @ExcludeMissing fun _val_(): JsonValue = val_

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun builtinObjectClass(): Optional<String> =
            builtinObjectClass.getOptional("builtin_object_class")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        @Deprecated("deprecated")
        fun setBaseObjectClass(): Optional<String> =
            setBaseObjectClass.getOptional("set_base_object_class")

        /**
         * Do not set directly. Server will automatically populate this field.
         *
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun wbUserId(): Optional<String> = wbUserId.getOptional("wb_user_id")

        /**
         * Returns the raw JSON value of [objectId].
         *
         * Unlike [objectId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("object_id") @ExcludeMissing fun _objectId(): JsonField<String> = objectId

        /**
         * Returns the raw JSON value of [projectId].
         *
         * Unlike [projectId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("project_id") @ExcludeMissing fun _projectId(): JsonField<String> = projectId

        /**
         * Returns the raw JSON value of [builtinObjectClass].
         *
         * Unlike [builtinObjectClass], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("builtin_object_class")
        @ExcludeMissing
        fun _builtinObjectClass(): JsonField<String> = builtinObjectClass

        /**
         * Returns the raw JSON value of [setBaseObjectClass].
         *
         * Unlike [setBaseObjectClass], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @Deprecated("deprecated")
        @JsonProperty("set_base_object_class")
        @ExcludeMissing
        fun _setBaseObjectClass(): JsonField<String> = setBaseObjectClass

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
             * Returns a mutable builder for constructing an instance of [Obj].
             *
             * The following fields are required:
             * ```java
             * .objectId()
             * .projectId()
             * .val_()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Obj]. */
        class Builder internal constructor() {

            private var objectId: JsonField<String>? = null
            private var projectId: JsonField<String>? = null
            private var val_: JsonValue? = null
            private var builtinObjectClass: JsonField<String> = JsonMissing.of()
            private var setBaseObjectClass: JsonField<String> = JsonMissing.of()
            private var wbUserId: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(obj: Obj) = apply {
                objectId = obj.objectId
                projectId = obj.projectId
                val_ = obj.val_
                builtinObjectClass = obj.builtinObjectClass
                setBaseObjectClass = obj.setBaseObjectClass
                wbUserId = obj.wbUserId
                additionalProperties = obj.additionalProperties.toMutableMap()
            }

            fun objectId(objectId: String) = objectId(JsonField.of(objectId))

            /**
             * Sets [Builder.objectId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.objectId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun objectId(objectId: JsonField<String>) = apply { this.objectId = objectId }

            fun projectId(projectId: String) = projectId(JsonField.of(projectId))

            /**
             * Sets [Builder.projectId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.projectId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun projectId(projectId: JsonField<String>) = apply { this.projectId = projectId }

            fun val_(val_: JsonValue) = apply { this.val_ = val_ }

            fun builtinObjectClass(builtinObjectClass: String?) =
                builtinObjectClass(JsonField.ofNullable(builtinObjectClass))

            /**
             * Alias for calling [Builder.builtinObjectClass] with
             * `builtinObjectClass.orElse(null)`.
             */
            fun builtinObjectClass(builtinObjectClass: Optional<String>) =
                builtinObjectClass(builtinObjectClass.getOrNull())

            /**
             * Sets [Builder.builtinObjectClass] to an arbitrary JSON value.
             *
             * You should usually call [Builder.builtinObjectClass] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun builtinObjectClass(builtinObjectClass: JsonField<String>) = apply {
                this.builtinObjectClass = builtinObjectClass
            }

            @Deprecated("deprecated")
            fun setBaseObjectClass(setBaseObjectClass: String?) =
                setBaseObjectClass(JsonField.ofNullable(setBaseObjectClass))

            /**
             * Alias for calling [Builder.setBaseObjectClass] with
             * `setBaseObjectClass.orElse(null)`.
             */
            @Deprecated("deprecated")
            fun setBaseObjectClass(setBaseObjectClass: Optional<String>) =
                setBaseObjectClass(setBaseObjectClass.getOrNull())

            /**
             * Sets [Builder.setBaseObjectClass] to an arbitrary JSON value.
             *
             * You should usually call [Builder.setBaseObjectClass] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            @Deprecated("deprecated")
            fun setBaseObjectClass(setBaseObjectClass: JsonField<String>) = apply {
                this.setBaseObjectClass = setBaseObjectClass
            }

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
             * Returns an immutable instance of [Obj].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .objectId()
             * .projectId()
             * .val_()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Obj =
                Obj(
                    checkRequired("objectId", objectId),
                    checkRequired("projectId", projectId),
                    checkRequired("val_", val_),
                    builtinObjectClass,
                    setBaseObjectClass,
                    wbUserId,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        fun validate(): Obj = apply {
            if (validated) {
                return@apply
            }

            objectId()
            projectId()
            builtinObjectClass()
            setBaseObjectClass()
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
            (if (objectId.asKnown().isPresent) 1 else 0) +
                (if (projectId.asKnown().isPresent) 1 else 0) +
                (if (builtinObjectClass.asKnown().isPresent) 1 else 0) +
                (if (setBaseObjectClass.asKnown().isPresent) 1 else 0) +
                (if (wbUserId.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Obj &&
                objectId == other.objectId &&
                projectId == other.projectId &&
                val_ == other.val_ &&
                builtinObjectClass == other.builtinObjectClass &&
                setBaseObjectClass == other.setBaseObjectClass &&
                wbUserId == other.wbUserId &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                objectId,
                projectId,
                val_,
                builtinObjectClass,
                setBaseObjectClass,
                wbUserId,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Obj{objectId=$objectId, projectId=$projectId, val_=$val_, builtinObjectClass=$builtinObjectClass, setBaseObjectClass=$setBaseObjectClass, wbUserId=$wbUserId, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ObjectCreateParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "ObjectCreateParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
