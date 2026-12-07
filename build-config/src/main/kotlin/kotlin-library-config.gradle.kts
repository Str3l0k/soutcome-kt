plugins {
    id("kotlin")
    id("kotlin-lang-config")
}

java {
    sourceCompatibility = SDKConfig.JAVA_VERSION
    targetCompatibility = SDKConfig.JAVA_VERSION
}

tasks.withType<Test>().configureEach {
    useJUnitPlatform()
}