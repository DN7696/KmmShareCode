package com.datnguyen.a76.mealideal.plugins

/**
 * Input: project ':feature:auth:presentation'
 * Output expected: FeatureAuthPresentation
 */
fun formatProjectPathToPascalCase(input: String): String {
    val regex = Regex("project\\s*'(:[\\w:-]+)'")
    val matchResult = regex.find(input)

    val path = matchResult?.groups?.get(1)?.value ?: return ""

    return path
        .split(":")
        .filter { it.isNotBlank() }
        .joinToString("") { it.replaceFirstChar { c -> c.uppercaseChar() } }
}