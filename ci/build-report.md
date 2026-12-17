# Perf build report — run 49986711464

```
Starting a Gradle Daemon (subsequent builds will be faster)
Calculating task graph as no cached configuration is available for tasks: assemblePerf
> Task :build-logic:checkKotlinCompilerVersion
> Task :build-logic:checkKotlinGradlePluginConfigurationErrors SKIPPED
> Task :build-logic:pluginDescriptors
> Task :build-logic:processResources
> Task :build-logic:compileKotlin
> Task :build-logic:compileJava NO-SOURCE
> Task :build-logic:classes
> Task :build-logic:jar
e: file:///home/runner/work/OpenPocketCine/OpenPocketCine/Apps/Android/app/build.gradle.kts:142:69: Unresolved reference 'JvmTarget'.
gradle/actions: Writing build results to /home/runner/work/_temp/.gradle-actions/build-results/__run_3-1797486631026.json

FAILURE: Build failed with an exception.

* Where:
Build file '/home/runner/work/OpenPocketCine/OpenPocketCine/Apps/Android/app/build.gradle.kts' line: 142

* What went wrong:
Script compilation error:

  Line 142:             jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JvmTarget.JVM_17)
                                                                                ^ Unresolved reference 'JvmTarget'.

1 error

* Try:
> Run with --stacktrace option to get the stack trace.
> Run with --info or --debug option to get more log output.
> Run with --scan to get full insights from a Build Scan (powered by Develocity).
> Get more help at https://help.gradle.org.

BUILD FAILED in 16s
5 actionable tasks: 5 executed
Configuration cache entry stored.
```
