package io.opentelemetry.kotlin.resource

import platform.UIKit.UIDevice

internal actual fun appleDeviceModelName(): String? = UIDevice.currentDevice.model

internal actual fun appleDeviceModelIdentifier(): String? = unameMachine()

internal actual fun appleOsName(): String? = UIDevice.currentDevice.systemName

internal actual fun appleOsVersion(): String? = UIDevice.currentDevice.systemVersion
