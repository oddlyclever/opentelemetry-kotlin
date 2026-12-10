package io.opentelemetry.kotlin.resource

import io.opentelemetry.kotlin.semconv.IncubatingApi
import io.opentelemetry.kotlin.semconv.OsAttributes

@OptIn(IncubatingApi::class)
internal actual fun detectHostResourceAttributes(): HostResourceAttributes = HostResourceAttributes(
    osType = OsAttributes.OsTypeValues.DARWIN.value,
    osName = appleOsName()?.takeIf(String::isNotBlank),
    osVersion = appleOsVersion()?.takeIf(String::isNotBlank),
)
