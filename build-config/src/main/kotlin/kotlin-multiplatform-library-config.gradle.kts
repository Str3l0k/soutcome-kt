plugins {
    id("kotlin-multiplatform")
    id("kotlin-lang-config")
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

getTasks().withType<Test>().configureEach {
    useJUnitPlatform()
}

task("testUnitTest") {
    dependsOn("test")
}