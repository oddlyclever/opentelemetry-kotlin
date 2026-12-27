package io.opentelemetry.example.app

import kotlinx.coroutines.runBlocking

/**
 * macOS console application entry point. Exports telemetry to `examples/local-collector`.
 * Run `./gradlew :examples:local-collector:run` first to view it.
 */
fun main() {
    runBlocking { runAllExamples("macOS") }
}
