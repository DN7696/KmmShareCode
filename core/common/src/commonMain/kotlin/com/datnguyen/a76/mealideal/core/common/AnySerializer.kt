package com.datnguyen.a76.mealideal.core.common

import kotlinx.serialization.KSerializer
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder

/**
 * Use for case want to Serialize for 1 class
 * But this class is not in specific type. it is in Any
 */
object AnySerializer : KSerializer<Any> {
    override val descriptor: SerialDescriptor = PrimitiveSerialDescriptor("Any", PrimitiveKind.STRING)

    override fun deserialize(decoder: Decoder): Any {
        // Convert back from string or JSON
        return decoder.decodeString()
    }

    override fun serialize(encoder: kotlinx.serialization.encoding.Encoder, value: Any) {
        // Convert to string or JSON
        encoder.encodeString(value.toString())
    }
}