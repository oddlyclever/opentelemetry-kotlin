package io.opentelemetry.kotlin.resource

// What each Apple system reports about itself in its own way: UIKit's UIDevice on iOS and tvOS, which macOS does not
// have, and sysctl and NSProcessInfo on macOS.

/** The device's model name, such as `iPhone`, or null where the system has none. */
internal expect fun appleDeviceModelName(): String?

/** The device's model identifier, such as `iPhone15,2` or `Mac15,6`, or null where it cannot be read. */
internal expect fun appleDeviceModelIdentifier(): String?

/** The operating system's name, such as `iOS` or `macOS`. */
internal expect fun appleOsName(): String?

/** The operating system's version, such as `26.1`. */
internal expect fun appleOsVersion(): String?
