package com.ivangarzab.bark.detectors

import platform.Foundation.NSClassFromString
import platform.Foundation.NSProcessInfo

/**
 * Detects if the code is currently running in a test environment on iOS.
 *
 * Detection relies on process-level signals rather than the call stack, because
 * barK's own frames (e.g. `isRunningTests`) would otherwise match test-name patterns
 * in any build that keeps its symbols. The result is computed once, since the test
 * environment cannot change during the lifetime of a process.
 *
 * @return true if running tests, false otherwise
 */
internal fun isRunningTests(): Boolean = runningTests

private val runningTests: Boolean by lazy {
    try {
        val processInfo = NSProcessInfo.processInfo
        isTestEnvironment(
            environmentKeys = processInfo.environment.keys.map { it.toString() }.toSet(),
            executablePath = processInfo.arguments.firstOrNull()?.toString().orEmpty(),
            isXCTestLoaded = NSClassFromString("XCTestCase") != null
        )
    } catch (e: Exception) {
        // If process inspection fails, assume not testing
        false
    }
}

/**
 * Decides whether the given process signals describe a test run.
 *
 * - XCTest (Xcode test runs) sets `XCTestConfigurationFilePath` and loads `XCTestCase`.
 * - Kotlin/Native test binaries (e.g. Gradle's `iosSimulatorArm64Test`) run as a `.kexe`
 *   executable, which an iOS app never is.
 */
internal fun isTestEnvironment(
    environmentKeys: Set<String>,
    executablePath: String,
    isXCTestLoaded: Boolean
): Boolean {
    return isXCTestLoaded ||
            XCTEST_CONFIGURATION_KEY in environmentKeys ||
            executablePath.endsWith(KOTLIN_NATIVE_EXECUTABLE_SUFFIX)
}

private const val XCTEST_CONFIGURATION_KEY = "XCTestConfigurationFilePath"
private const val KOTLIN_NATIVE_EXECUTABLE_SUFFIX = ".kexe"
