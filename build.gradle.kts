plugins {
 kotlin("jvm")
 id("org.jetbrains.kotlin.plugin.compose")
 id("org.jetbrains.compose")
}
group = "org.aprsfoundation.community"
version = "0.1.0"
repositories { google(); mavenCentral() }
kotlin { jvmToolchain(25) }
dependencies { implementation(compose.desktop.common) }
