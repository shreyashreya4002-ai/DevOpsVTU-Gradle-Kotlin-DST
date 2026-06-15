plugins {
    kotlin("jvm") version "1.8.21"
    application
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}
application {
    mainClass.set("MainKt")
}
tasks.register<Jar>("fatJar") {
    group = "build"
    description = "Creates a fat JAR including all dependencies"
    archiveClassifier.set("all")
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
    manifest {
        attributes["Main-Class"] = "MainKt"
    }
    from(sourceSets.main.get().output)
    from({
        configurations.runtimeClasspath.get().map {
            if (it.isDirectory) it else zipTree(it)
        }
    })
    with(tasks.jar.get() as CopySpec)
}
tasks.jar {
    manifest {
        attributes["Main-Class"] = "MainKt"
    }
}
tasks.register("hello") {

    doLast {

        println("Hello, Gradle!")

    }
}