package io.opentelemetry.kotlin.resource

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.alloc
import kotlinx.cinterop.memScoped
import kotlinx.cinterop.ptr
import kotlinx.cinterop.toKString
import platform.posix.getenv
import platform.posix.uname
import platform.posix.utsname

internal actual fun detectDeviceResourceAttributes(): DeviceResourceAttributes = DeviceResourceAttributes(
    manufacturer = "Apple",
    modelIdentifier = detectAppleDeviceModelIdentifier(),
    modelName = appleDeviceModelName()?.takeIf(String::isNotBlank),
)

private fun detectAppleDeviceModelIdentifier(): String? =
    getSimulatorModelIdentifier() ?: appleDeviceModelIdentifier()

@OptIn(ExperimentalForeignApi::class)
private fun getSimulatorModelIdentifier(): String? =
    getenv("SIMULATOR_MODEL_IDENTIFIER")
        ?.toKString()
        ?.takeIf(String::isNotBlank)

/** The machine's hardware name from uname, such as `iPhone15,2` on iOS and tvOS. */
@OptIn(ExperimentalForeignApi::class)
internal fun unameMachine(): String? =
    memScoped {
        val systemInfo = alloc<utsname>()
        if (uname(systemInfo.ptr) != 0) {
            return@memScoped null
        }

        systemInfo.machine.toKString().takeIf(String::isNotBlank)
    }
