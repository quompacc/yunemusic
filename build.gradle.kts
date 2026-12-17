// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    // >= 8.6.1 fixes the R8 ConcurrentModificationException reproduced with Rhino;
    // Kotlin 2.5 needs >= 8.8.2.
    id("com.android.application") version "8.13.2" apply false
    id("com.android.library") version "8.13.2" apply false
    id("org.jetbrains.kotlin.android") version "2.5.0" apply false
    id("org.jetbrains.kotlin.plugin.compose") version "2.5.0" apply false
    id("com.google.dagger.hilt.android") version "2.58" apply false
    id("com.google.devtools.ksp") version "2.3.16" apply false
    id("org.jetbrains.kotlin.plugin.serialization") version "2.5.0" apply false
}
