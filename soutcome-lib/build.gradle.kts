plugins {
    id("kotlin-multiplatform-library-config")
    id("publish-to-maven-central")
}

kotlin {
    println("Kotlin version: ${libs.versions.kotlin.lang.get()}")
    println("Project version: ${project.generateVersion()}")

    jvm()
    js {
        browser()
        nodejs()
    }
    linuxX64()
    linuxArm64()

    jvmToolchain(17)

    version = project.generateVersion()

    sourceSets {
        commonMain {
            dependencies {
                implementation(libs.kotlin.coroutines)
            }
        }
    }
}