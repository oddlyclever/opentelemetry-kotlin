package io.opentelemetry.kotlin.resource

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.alloc
import kotlinx.cinterop.allocArray
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.memScoped
import kotlinx.cinterop.ptr
import kotlinx.cinterop.toKString
import kotlinx.cinterop.useContents
import kotlinx.cinterop.value
import platform.Foundation.NSProcessInfo
import platform.darwin.sysctlbyname
import platform.posix.size_tVar

// macOS has no UIDevice: the model comes from sysctl and the system's version from NSProcessInfo.

/** The device's class, as UIDevice's `model` gives `iPhone` or `iPad` elsewhere. */
internal actual fun appleDeviceModelName(): String? = "Mac"

/** The Mac's model identifier, such as `Mac15,6`, from sysctl's `hw.model`; uname gives only the processor there. */
@OptIn(ExperimentalForeignApi::class)
internal actual fun appleDeviceModelIdentifier(): String? = memScoped {
    val size = alloc<size_tVar>()
    if (sysctlbyname("hw.model", null, size.ptr, null, 0u) != 0 || size.value == 0uL) return@memScoped null
    val buffer = allocArray<ByteVar>(size.value.toInt())
    if (sysctlbyname("hw.model", buffer, size.ptr, null, 0u) != 0) return@memScoped null
    buffer.toKString().takeIf(String::isNotBlank)
}

internal actual fun appleOsName(): String? = "macOS"

@OptIn(ExperimentalForeignApi::class)
internal actual fun appleOsVersion(): String? =
    NSProcessInfo.processInfo.operatingSystemVersion.useContents { "$majorVersion.$minorVersion.$patchVersion" }
