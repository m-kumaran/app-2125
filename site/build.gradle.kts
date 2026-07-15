import com.varabyte.kobweb.gradle.application.util.configAsKobwebApplication
import kotlinx.html.link
import kotlinx.html.script
import java.util.Properties
import kotlin.apply

tasks.register("printJvmRuntime") {
    doLast {
        val runtime = Runtime.getRuntime()
        println("Max Heap: ${runtime.maxMemory() / (1024 * 1024)} MiB")
        println("Total Heap: ${runtime.totalMemory() / (1024 * 1024)} MiB")
        println("Free Heap: ${runtime.freeMemory() / (1024 * 1024)} MiB")
        println("Java Version: ${System.getProperty("java.version")}")
    }
}

val localProperties = Properties().apply {
    val file = rootProject.file("local.properties")
    if (file.exists()) {
        file.inputStream().use { load(it) }
    }
}

repositories {
    mavenCentral()
    google()
    maven(url = "https://jitpack.io")
}

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.kobweb.application)
    alias(libs.plugins.kobwebx.markdown)
    alias(libs.plugins.kotlinx.serialization)
}

group = "com.ems.web"
version = "1.0-SNAPSHOT"

val apiUrl = "http://192.168.0.122:8080"

println("**************************")
println(apiUrl)

kobweb {
    app {
        export {
            includeSourceMap = false
        }
    }
}

kotlin {
    configAsKobwebApplication("app-2125", includeServer = false)
    js {
        compilerOptions.target = "es2015"
    }
    sourceSets {
        //    implementation("com.ems:ems-common-jvm:1.0.2")
        jsMain.dependencies {
            implementation(libs.compose.runtime)
            implementation(libs.compose.html.core)
            implementation(libs.kotlinx.serialization.core)
            implementation(libs.kotlinx.serialization.json)
            implementation(libs.kobweb.core)
            implementation(libs.kobweb.silk)
           // implementation(libs.silk.icons.fa)
            implementation(libs.kobwebx.markdown)
            implementation(libs.kobwebx.serialization.kotlinx)
        }
    }
}