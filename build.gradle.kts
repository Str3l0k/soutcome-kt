plugins {
    alias(libs.plugins.kotlin.multiplatform) apply false
    alias(libs.plugins.org.jetbrains.kotlin.jvm) apply false
    alias(libs.plugins.kotlinter) apply true
}

allprojects {
    apply {
        plugin("org.jmailen.kotlinter")
    }
}