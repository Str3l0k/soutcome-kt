plugins {
    id("kotlin-multiplatform")
    id("kotlin-lang-config")
}

java {
    sourceCompatibility = SDKConfig.JAVA_VERSION
    targetCompatibility = SDKConfig.JAVA_VERSION
}

getTasks().withType<Test>().configureEach {
    useJUnitPlatform()
}

task("testUnitTest") {
    dependsOn("test")
}