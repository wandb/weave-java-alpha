plugins {
    id("weave-trace.kotlin")
    id("weave-trace.publish")
}

dependencies {
    api(project(":weave-trace-java-core"))

    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")

    testImplementation(kotlin("test"))
    testImplementation("org.assertj:assertj-core:3.25.3")
}
