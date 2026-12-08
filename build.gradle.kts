plugins {
 kotlin("jvm")
 id("org.jetbrains.kotlin.plugin.compose")
 id("org.jetbrains.compose")
}
group = "org.aprsfoundation.community"
version = "0.2.0"
repositories { google(); mavenCentral() }
kotlin { jvmToolchain(25) }
dependencies { implementation("org.jetbrains.compose.desktop:desktop:1.12.1"); testImplementation(kotlin("test-junit")) }
