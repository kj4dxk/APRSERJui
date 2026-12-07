pluginManagement {
 repositories { gradlePluginPortal(); google(); mavenCentral() }
 plugins {
  kotlin("jvm") version "2.4.20"
  id("org.jetbrains.kotlin.plugin.compose") version "2.4.20"
  id("org.jetbrains.compose") version "1.12.1"
 }
}
rootProject.name = "APRSERJui"
