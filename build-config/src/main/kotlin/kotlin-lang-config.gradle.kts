import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

tasks.withType<KotlinCompile> {
    compilerOptions {
        jvmTarget.set(SDKConfig.JVM_TARGET)
        freeCompilerArgs.set(
            listOf(),
        )
        languageVersion.set(SDKConfig.KOTLIN_VERSION)
        apiVersion.set(SDKConfig.KOTLIN_VERSION)
    }
}