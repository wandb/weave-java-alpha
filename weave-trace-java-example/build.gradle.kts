plugins {
    id("weave-trace.java")
    application
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(project(":weave-trace-java"))
}

tasks.withType<JavaCompile>().configureEach {
    // Allow using more modern APIs, like `List.of` and `Map.of`, in examples.
    options.release.set(11)
}

application {
    // Use `./gradlew :weave-trace-java-example:run` to run `Main`
    // Use `./gradlew :weave-trace-java-example:run -Pexample=Something` to run `SomethingExample`
    mainClass = "com.weave.api.example.${
        if (project.hasProperty("example"))
            "${project.property("example")}Example"
        else
            "Main"
    }"
}
