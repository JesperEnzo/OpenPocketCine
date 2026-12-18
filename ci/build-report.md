# Perf build report — run 50259316620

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

> Configure project :opencine:vulkan
Checking the license for package NDK (Side by side) 28.2.13676358 in /usr/local/lib/android/sdk/licenses
License for package NDK (Side by side) 28.2.13676358 accepted.
Preparing "Install NDK (Side by side) 28.2.13676358 v.28.2.13676358".
"Install NDK (Side by side) 28.2.13676358 v.28.2.13676358" ready.
Installing NDK (Side by side) 28.2.13676358 in /usr/local/lib/android/sdk/ndk/28.2.13676358
"Install NDK (Side by side) 28.2.13676358 v.28.2.13676358" complete.
"Install NDK (Side by side) 28.2.13676358 v.28.2.13676358" finished.

> Task :opencine:camera-vocabulary:checkKotlinGradlePluginConfigurationErrors SKIPPED
> Task :opencine:core:checkKotlinGradlePluginConfigurationErrors SKIPPED
> Task :app:stageLegalResources
> Task :app:generatePerfAssets UP-TO-DATE
> Task :opencine:media:checkKotlinGradlePluginConfigurationErrors SKIPPED
> Task :opencine:core:processResources NO-SOURCE
> Task :opencine:media:processResources NO-SOURCE
> Task :opencine:multicam:checkKotlinGradlePluginConfigurationErrors SKIPPED
> Task :opencine:camera-vocabulary:processResources NO-SOURCE
> Task :opencine:gyro:preBuild UP-TO-DATE
> Task :opencine:multicam:processResources NO-SOURCE
> Task :opencine:monitor-ui:preBuild UP-TO-DATE
> Task :opencine:gyro:preReleaseBuild UP-TO-DATE
> Task :opencine:monitor-ui:preReleaseBuild UP-TO-DATE
> Task :opencine:monitor-ui:mergeReleaseJniLibFolders
> Task :opencine:gyro:mergeReleaseJniLibFolders
> Task :opencine:gyro:mergeReleaseNativeLibs NO-SOURCE
> Task :opencine:monitor-ui:mergeReleaseNativeLibs NO-SOURCE
> Task :opencine:gyro:copyReleaseJniLibsProjectOnly
> Task :opencine:monitor-ui:copyReleaseJniLibsProjectOnly
> Task :opencine:streaming:preBuild UP-TO-DATE
> Task :opencine:vulkan:preBuild UP-TO-DATE
> Task :opencine:streaming:preReleaseBuild UP-TO-DATE
> Task :opencine:vulkan:preReleaseBuild UP-TO-DATE
> Task :opencine:streaming:mergeReleaseJniLibFolders
> Task :opencine:streaming:mergeReleaseNativeLibs NO-SOURCE
> Task :opencine:streaming:copyReleaseJniLibsProjectOnly
> Task :opencine:vulkan:mergeReleaseJniLibFolders
> Task :opencine:dji:preBuild UP-TO-DATE
> Task :opencine:dji:preReleaseBuild UP-TO-DATE
> Task :opencine:dji:mergeReleaseJniLibFolders
> Task :opencine:dji:mergeReleaseNativeLibs NO-SOURCE
> Task :opencine:dji:copyReleaseJniLibsProjectOnly
> Task :opencine:appkit-native:preBuild UP-TO-DATE
> Task :opencine:appkit-native:preReleaseBuild UP-TO-DATE
> Task :opencine:appkit-native:mergeReleaseJniLibFolders
> Task :opencine:appkit-native:mergeReleaseNativeLibs NO-SOURCE
> Task :opencine:appkit-native:copyReleaseJniLibsProjectOnly
> Task :opencine:appkit-sentry:preBuild UP-TO-DATE
> Task :opencine:appkit-sentry:preReleaseBuild UP-TO-DATE
> Task :opencine:appkit-sentry:mergeReleaseJniLibFolders
> Task :opencine:appkit-sentry:mergeReleaseNativeLibs NO-SOURCE
> Task :opencine:appkit-sentry:copyReleaseJniLibsProjectOnly
> Task :opencine:native-runtime:preBuild UP-TO-DATE
> Task :opencine:native-runtime:preReleaseBuild UP-TO-DATE
> Task :opencine:native-runtime:mergeReleaseJniLibFolders
> Task :opencine:native-runtime:mergeReleaseNativeLibs NO-SOURCE
> Task :opencine:native-runtime:copyReleaseJniLibsProjectOnly
> Task :opencine:media3:preBuild UP-TO-DATE
> Task :opencine:media3:preReleaseBuild UP-TO-DATE
> Task :opencine:media3:mergeReleaseJniLibFolders
> Task :opencine:media3:mergeReleaseNativeLibs NO-SOURCE
> Task :opencine:media3:copyReleaseJniLibsProjectOnly
> Task :opencine:platform:preBuild UP-TO-DATE
> Task :opencine:platform:preReleaseBuild UP-TO-DATE
> Task :opencine:platform:mergeReleaseJniLibFolders
> Task :opencine:platform:mergeReleaseNativeLibs NO-SOURCE
> Task :opencine:platform:copyReleaseJniLibsProjectOnly
> Task :opencine:decoder:preBuild UP-TO-DATE
> Task :opencine:decoder:preReleaseBuild UP-TO-DATE
> Task :opencine:decoder:mergeReleaseJniLibFolders
> Task :opencine:decoder:mergeReleaseNativeLibs NO-SOURCE
> Task :opencine:decoder:copyReleaseJniLibsProjectOnly
> Task :opencine:appkit:preBuild UP-TO-DATE
> Task :opencine:appkit:preReleaseBuild UP-TO-DATE
> Task :opencine:appkit:mergeReleaseJniLibFolders
> Task :opencine:appkit:mergeReleaseNativeLibs NO-SOURCE
> Task :opencine:appkit:copyReleaseJniLibsProjectOnly
> Task :opencine:camera-controls:stageLegalResources
> Task :opencine:camera-controls:preBuild
> Task :opencine:camera-controls:preReleaseBuild
> Task :opencine:camera-controls:mergeReleaseJniLibFolders
> Task :opencine:camera-controls:mergeReleaseNativeLibs NO-SOURCE
> Task :opencine:camera-controls:copyReleaseJniLibsProjectOnly
> Task :opencine:appkit:generateReleaseResources
> Task :opencine:appkit:packageReleaseResources
> Task :opencine:appkit:processReleaseNavigationResources

> Task :opencine:vulkan:configureCMakeRelWithDebInfo[arm64-v8a]
Checking the license for package CMake 3.22.1 in /usr/local/lib/android/sdk/licenses
License for package CMake 3.22.1 accepted.
Preparing "Install CMake 3.22.1 v.3.22.1".

> Task :opencine:appkit:parseReleaseLocalResources
> Task :opencine:appkit:generateReleaseRFile
> Task :opencine:monitor-ui:generateReleaseResources
> Task :opencine:monitor-ui:packageReleaseResources
> Task :opencine:monitor-ui:processReleaseNavigationResources
> Task :opencine:monitor-ui:parseReleaseLocalResources
> Task :opencine:monitor-ui:generateReleaseRFile
> Task :opencine:monitor-ui:javaPreCompileRelease
> Task :opencine:appkit:javaPreCompileRelease
> Task :opencine:appkit-native:generateReleaseResources
> Task :opencine:appkit-native:packageReleaseResources
> Task :opencine:appkit-native:processReleaseNavigationResources
> Task :opencine:appkit-native:parseReleaseLocalResources
> Task :opencine:appkit-native:generateReleaseRFile

> Task :opencine:vulkan:configureCMakeRelWithDebInfo[arm64-v8a]
"Install CMake 3.22.1 v.3.22.1" ready.
Installing CMake 3.22.1 in /usr/local/lib/android/sdk/cmake/3.22.1
"Install CMake 3.22.1 v.3.22.1" complete.
"Install CMake 3.22.1 v.3.22.1" finished.

> Task :opencine:camera-controls:generateReleaseResources
> Task :opencine:camera-controls:packageReleaseResources
> Task :opencine:camera-controls:processReleaseNavigationResources
> Task :opencine:camera-controls:parseReleaseLocalResources
> Task :opencine:camera-controls:generateReleaseRFile
> Task :opencine:gyro:generateReleaseResources
> Task :opencine:gyro:packageReleaseResources
> Task :opencine:gyro:processReleaseNavigationResources
> Task :opencine:gyro:parseReleaseLocalResources
> Task :opencine:gyro:generateReleaseRFile

> Task :app:stageSwiftCore
Building for production...
[0/17] Write sources
[13/17] Compiling OpenCineJNI OpenCineJNI.c
[14/17] Write swift-version--3AFEEDBC2ABAAFC6.txt
[16/19] Compiling OpenCineJNISupport JNIPlumbing.swift

> Task :opencine:vulkan:buildCMakeRelWithDebInfo[arm64-v8a]
> Task :opencine:vulkan:mergeReleaseNativeLibs
> Task :opencine:vulkan:copyReleaseJniLibsProjectOnly
> Task :opencine:gyro:javaPreCompileRelease
> Task :opencine:camera-controls:javaPreCompileRelease
> Task :opencine:decoder:generateReleaseResources
> Task :opencine:decoder:packageReleaseResources
> Task :opencine:decoder:processReleaseNavigationResources
> Task :opencine:decoder:parseReleaseLocalResources
> Task :opencine:decoder:generateReleaseRFile
> Task :opencine:decoder:javaPreCompileRelease
> Task :opencine:native-runtime:generateReleaseResources
> Task :opencine:native-runtime:packageReleaseResources
> Task :opencine:native-runtime:processReleaseNavigationResources
> Task :opencine:native-runtime:parseReleaseLocalResources
> Task :opencine:native-runtime:generateReleaseRFile
> Task :opencine:vulkan:generateReleaseResources
> Task :opencine:vulkan:packageReleaseResources
> Task :opencine:vulkan:processReleaseNavigationResources
> Task :opencine:vulkan:parseReleaseLocalResources
> Task :opencine:vulkan:generateReleaseRFile
> Task :opencine:vulkan:compileReleaseKotlin
> Task :opencine:vulkan:javaPreCompileRelease
> Task :opencine:vulkan:compileReleaseJavaWithJavac NO-SOURCE
> Task :opencine:vulkan:bundleLibCompileToJarRelease
> Task :opencine:native-runtime:javaPreCompileRelease
> Task :opencine:platform:generateReleaseResources
> Task :opencine:platform:packageReleaseResources
> Task :opencine:platform:processReleaseNavigationResources
> Task :opencine:platform:parseReleaseLocalResources
> Task :opencine:platform:generateReleaseRFile
> Task :opencine:platform:javaPreCompileRelease
> Task :opencine:streaming:generateReleaseResources
> Task :opencine:streaming:packageReleaseResources
> Task :opencine:streaming:processReleaseNavigationResources
> Task :opencine:streaming:parseReleaseLocalResources
> Task :opencine:streaming:generateReleaseRFile
> Task :opencine:streaming:javaPreCompileRelease
> Task :opencine:appkit-native:javaPreCompileRelease
> Task :opencine:media3:generateReleaseResources
> Task :opencine:media3:packageReleaseResources
> Task :opencine:media3:processReleaseNavigationResources
> Task :opencine:media3:parseReleaseLocalResources
> Task :opencine:media3:generateReleaseRFile
> Task :opencine:media3:javaPreCompileRelease
> Task :opencine:appkit-sentry:generateReleaseResources
> Task :opencine:appkit-sentry:packageReleaseResources
> Task :opencine:appkit-sentry:processReleaseNavigationResources
> Task :opencine:appkit-sentry:parseReleaseLocalResources
> Task :opencine:appkit-sentry:generateReleaseRFile
> Task :opencine:appkit-sentry:javaPreCompileRelease
> Task :opencine:dji:generateReleaseResources
> Task :opencine:dji:packageReleaseResources
> Task :opencine:dji:processReleaseNavigationResources
> Task :opencine:dji:parseReleaseLocalResources
> Task :opencine:dji:generateReleaseRFile
> Task :opencine:dji:javaPreCompileRelease
> Task :opencine:vulkan:mergeReleaseGeneratedProguardFiles
> Task :opencine:vulkan:exportReleaseConsumerProguardFiles
> Task :opencine:gyro:prepareReleaseArtProfile
> Task :opencine:decoder:prepareReleaseArtProfile
> Task :opencine:platform:prepareReleaseArtProfile
> Task :opencine:streaming:prepareReleaseArtProfile
> Task :opencine:camera-controls:prepareReleaseArtProfile
> Task :opencine:appkit-sentry:prepareReleaseArtProfile
> Task :opencine:monitor-ui:prepareReleaseArtProfile
> Task :opencine:appkit:prepareReleaseArtProfile
> Task :opencine:media3:prepareReleaseArtProfile
> Task :opencine:vulkan:prepareReleaseArtProfile
> Task :opencine:appkit-native:prepareReleaseArtProfile
> Task :opencine:dji:prepareReleaseArtProfile
> Task :opencine:native-runtime:prepareReleaseArtProfile
> Task :opencine:vulkan:writeReleaseAarMetadata
> Task :opencine:native-runtime:writeReleaseAarMetadata
> Task :opencine:appkit:writeReleaseAarMetadata
> Task :opencine:appkit-sentry:writeReleaseAarMetadata
> Task :opencine:appkit-native:writeReleaseAarMetadata
> Task :opencine:media3:writeReleaseAarMetadata
> Task :opencine:gyro:writeReleaseAarMetadata
> Task :opencine:monitor-ui:writeReleaseAarMetadata
> Task :opencine:decoder:writeReleaseAarMetadata
> Task :opencine:dji:writeReleaseAarMetadata
> Task :opencine:platform:writeReleaseAarMetadata
> Task :opencine:camera-controls:writeReleaseAarMetadata
> Task :opencine:streaming:writeReleaseAarMetadata
> Task :opencine:dji:processReleaseManifest
> Task :opencine:appkit-native:extractDeepLinksRelease
> Task :opencine:media3:extractDeepLinksRelease
> Task :opencine:vulkan:processReleaseManifest
> Task :opencine:platform:processReleaseManifest
> Task :opencine:vulkan:extractDeepLinksRelease
> Task :opencine:streaming:extractDeepLinksRelease
> Task :opencine:monitor-ui:processReleaseManifest
> Task :opencine:native-runtime:extractDeepLinksRelease
> Task :opencine:decoder:extractDeepLinksRelease
> Task :opencine:gyro:processReleaseManifest
> Task :opencine:gyro:extractDeepLinksRelease
> Task :opencine:decoder:processReleaseManifest
> Task :opencine:appkit:processReleaseManifest
> Task :opencine:appkit:extractDeepLinksRelease
> Task :opencine:native-runtime:processReleaseManifest
> Task :opencine:appkit-sentry:processReleaseManifest
> Task :opencine:monitor-ui:extractDeepLinksRelease
> Task :opencine:camera-controls:processReleaseManifest
> Task :opencine:appkit-native:processReleaseManifest
> Task :opencine:media3:processReleaseManifest
> Task :opencine:appkit-sentry:extractDeepLinksRelease
> Task :opencine:streaming:processReleaseManifest
> Task :opencine:platform:extractDeepLinksRelease
> Task :opencine:dji:extractDeepLinksRelease
> Task :opencine:camera-controls:extractDeepLinksRelease
> Task :opencine:platform:mapReleaseSourceSetPaths
> Task :opencine:decoder:mapReleaseSourceSetPaths
> Task :opencine:monitor-ui:mapReleaseSourceSetPaths
> Task :opencine:monitor-ui:compileReleaseLibraryResources
> Task :opencine:streaming:mapReleaseSourceSetPaths
> Task :opencine:streaming:compileReleaseLibraryResources
> Task :opencine:appkit:mapReleaseSourceSetPaths
> Task :opencine:appkit:compileReleaseLibraryResources
> Task :opencine:platform:compileReleaseLibraryResources
> Task :opencine:gyro:mapReleaseSourceSetPaths
> Task :opencine:gyro:compileReleaseLibraryResources
> Task :opencine:camera-controls:mapReleaseSourceSetPaths
> Task :opencine:camera-controls:compileReleaseLibraryResources
> Task :opencine:media3:mapReleaseSourceSetPaths
> Task :opencine:vulkan:mapReleaseSourceSetPaths
> Task :opencine:vulkan:compileReleaseLibraryResources
> Task :opencine:appkit-sentry:mapReleaseSourceSetPaths
> Task :opencine:decoder:compileReleaseLibraryResources
> Task :opencine:dji:mapReleaseSourceSetPaths
> Task :opencine:dji:compileReleaseLibraryResources
> Task :opencine:media3:compileReleaseLibraryResources
> Task :opencine:native-runtime:mapReleaseSourceSetPaths
> Task :opencine:appkit-native:mapReleaseSourceSetPaths
> Task :opencine:appkit-native:compileReleaseLibraryResources
> Task :opencine:native-runtime:compileReleaseLibraryResources
> Task :opencine:appkit-sentry:compileReleaseLibraryResources
> Task :opencine:vulkan:bundleLibRuntimeToJarRelease
> Task :opencine:vulkan:compressReleaseJavaRes
> Task :opencine:camera-controls:generateReleaseAssets UP-TO-DATE
> Task :opencine:camera-controls:mergeReleaseAssets
> Task :opencine:platform:generateReleaseAssets UP-TO-DATE
> Task :opencine:platform:mergeReleaseAssets
> Task :opencine:appkit:generateReleaseAssets UP-TO-DATE
> Task :opencine:appkit:mergeReleaseAssets
> Task :opencine:appkit-native:generateReleaseAssets UP-TO-DATE
> Task :opencine:appkit-native:mergeReleaseAssets
> Task :opencine:gyro:generateReleaseAssets UP-TO-DATE
> Task :opencine:gyro:mergeReleaseAssets
> Task :opencine:media3:generateReleaseAssets UP-TO-DATE
> Task :opencine:media3:mergeReleaseAssets
> Task :opencine:monitor-ui:generateReleaseAssets UP-TO-DATE
> Task :opencine:monitor-ui:mergeReleaseAssets
> Task :opencine:native-runtime:generateReleaseAssets UP-TO-DATE
> Task :opencine:native-runtime:mergeReleaseAssets
> Task :opencine:streaming:generateReleaseAssets UP-TO-DATE
> Task :opencine:streaming:mergeReleaseAssets
> Task :opencine:decoder:generateReleaseAssets UP-TO-DATE
> Task :opencine:decoder:mergeReleaseAssets
> Task :opencine:dji:generateReleaseAssets UP-TO-DATE
> Task :opencine:dji:mergeReleaseAssets
> Task :opencine:appkit-sentry:generateReleaseAssets UP-TO-DATE
> Task :opencine:appkit-sentry:mergeReleaseAssets
> Task :opencine:vulkan:generateReleaseAssets UP-TO-DATE
> Task :opencine:vulkan:mergeReleaseAssets
> Task :opencine:vulkan:prepareLintJarForPublish
> Task :opencine:appkit:extractProguardFiles
> Task :opencine:monitor-ui:extractProguardFiles
> Task :opencine:monitor-ui:prepareLintJarForPublish
> Task :opencine:appkit:prepareLintJarForPublish
> Task :opencine:appkit-native:extractProguardFiles
> Task :opencine:camera-controls:extractProguardFiles
> Task :opencine:gyro:extractProguardFiles
> Task :opencine:gyro:prepareLintJarForPublish
> Task :opencine:camera-controls:prepareLintJarForPublish
> Task :opencine:decoder:extractProguardFiles
> Task :opencine:decoder:prepareLintJarForPublish
> Task :opencine:native-runtime:extractProguardFiles
> Task :opencine:vulkan:createFullJarRelease
> Task :opencine:vulkan:extractProguardFiles
> Task :opencine:vulkan:generateReleaseLintModel
> Task :opencine:native-runtime:prepareLintJarForPublish
> Task :opencine:platform:extractProguardFiles
> Task :opencine:platform:prepareLintJarForPublish
> Task :opencine:streaming:extractProguardFiles
> Task :opencine:streaming:prepareLintJarForPublish
> Task :opencine:media3:prepareLintJarForPublish
> Task :opencine:appkit-sentry:prepareLintJarForPublish
> Task :opencine:dji:prepareLintJarForPublish
> Task :opencine:dji:extractProguardFiles
> Task :opencine:appkit-sentry:extractProguardFiles
> Task :opencine:media3:extractProguardFiles
> Task :opencine:appkit-native:prepareLintJarForPublish
> Task :opencine:appkit-native:checkReleaseAarMetadata
> Task :opencine:appkit-native:extractDeepLinksForAarRelease
> Task :opencine:camera-controls:checkReleaseAarMetadata
> Task :opencine:camera-controls:extractDeepLinksForAarRelease
> Task :opencine:media3:checkReleaseAarMetadata
> Task :opencine:media3:extractDeepLinksForAarRelease
> Task :opencine:appkit-sentry:checkReleaseAarMetadata
> Task :opencine:appkit-sentry:extractDeepLinksForAarRelease
> Task :opencine:appkit:checkReleaseAarMetadata
> Task :opencine:appkit:extractDeepLinksForAarRelease
> Task :opencine:monitor-ui:checkReleaseAarMetadata
> Task :opencine:monitor-ui:extractDeepLinksForAarRelease
> Task :opencine:dji:checkReleaseAarMetadata
> Task :opencine:dji:extractDeepLinksForAarRelease
> Task :opencine:decoder:checkReleaseAarMetadata
> Task :opencine:decoder:extractDeepLinksForAarRelease
> Task :opencine:native-runtime:checkReleaseAarMetadata
> Task :opencine:native-runtime:extractDeepLinksForAarRelease
> Task :opencine:streaming:checkReleaseAarMetadata
> Task :opencine:streaming:extractDeepLinksForAarRelease
> Task :opencine:platform:checkReleaseAarMetadata
> Task :opencine:platform:extractDeepLinksForAarRelease
> Task :opencine:vulkan:checkReleaseAarMetadata
> Task :opencine:vulkan:extractDeepLinksForAarRelease
> Task :opencine:vulkan:extractReleaseAnnotations
> Task :opencine:vulkan:mergeReleaseConsumerProguardFiles
> Task :opencine:vulkan:mergeReleaseJavaResource
> Task :opencine:vulkan:syncReleaseLibJars
> Task :opencine:vulkan:bundleReleaseLocalLintAar
> Task :opencine:gyro:checkReleaseAarMetadata
> Task :opencine:gyro:extractDeepLinksForAarRelease
> Task :opencine:gyro:extractReleaseAnnotations
> Task :opencine:streaming:writeReleaseLintModelMetadata
> Task :opencine:appkit:writeReleaseLintModelMetadata
> Task :opencine:appkit-sentry:writeReleaseLintModelMetadata
> Task :opencine:monitor-ui:writeReleaseLintModelMetadata
> Task :opencine:appkit-native:writeReleaseLintModelMetadata
> Task :opencine:decoder:writeReleaseLintModelMetadata
> Task :opencine:vulkan:writeReleaseLintModelMetadata
> Task :opencine:native-runtime:writeReleaseLintModelMetadata
> Task :opencine:gyro:writeReleaseLintModelMetadata
> Task :opencine:platform:writeReleaseLintModelMetadata
> Task :opencine:gyro:compileReleaseKotlin
> Task :opencine:gyro:compileReleaseJavaWithJavac NO-SOURCE
> Task :opencine:gyro:bundleLibCompileToJarRelease
> Task :opencine:gyro:mergeReleaseGeneratedProguardFiles
> Task :opencine:gyro:exportReleaseConsumerProguardFiles
> Task :opencine:gyro:bundleLibRuntimeToJarRelease
> Task :opencine:gyro:compressReleaseJavaRes
> Task :opencine:gyro:createFullJarRelease
> Task :opencine:gyro:generateReleaseLintModel
> Task :opencine:gyro:mergeReleaseConsumerProguardFiles
> Task :opencine:gyro:mergeReleaseJavaResource
> Task :opencine:gyro:syncReleaseLibJars
> Task :opencine:gyro:bundleReleaseLocalLintAar
> Task :opencine:core:compileKotlin
> Task :opencine:core:compileJava NO-SOURCE
> Task :opencine:core:classes UP-TO-DATE
> Task :opencine:core:jar
> Task :opencine:vulkan:lintVitalAnalyzeRelease
> Task :opencine:multicam:compileKotlin
> Task :opencine:multicam:compileJava NO-SOURCE
> Task :opencine:multicam:classes UP-TO-DATE
> Task :opencine:multicam:jar

> Task :app:stageSwiftCore
[17/19] Compiling OpenCineCore CameraExposureProgram.swift

> Task :opencine:gyro:lintVitalAnalyzeRelease
> Task :opencine:platform:extractReleaseAnnotations
> Task :opencine:dji:writeReleaseLintModelMetadata
> Task :opencine:camera-controls:writeReleaseLintModelMetadata
> Task :opencine:media3:writeReleaseLintModelMetadata
> Task :opencine:gyro:generateReleaseLintVitalModel
> Task :opencine:vulkan:generateReleaseLintVitalModel

> Task :opencine:platform:compileReleaseKotlin
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/platform/src/main/kotlin/com/opencapture/opencine/platform/CameraApJoiner.kt:373:47 'field SSID: String!' is deprecated. Deprecated in Java.

> Task :opencine:platform:compileReleaseJavaWithJavac NO-SOURCE
> Task :opencine:platform:compressReleaseJavaRes
> Task :opencine:platform:mergeReleaseGeneratedProguardFiles
> Task :opencine:platform:exportReleaseConsumerProguardFiles
> Task :opencine:platform:bundleLibCompileToJarRelease
> Task :opencine:platform:bundleLibRuntimeToJarRelease
> Task :opencine:platform:createFullJarRelease
> Task :opencine:platform:generateReleaseLintModel
> Task :opencine:streaming:extractReleaseAnnotations
> Task :opencine:platform:mergeReleaseConsumerProguardFiles
> Task :opencine:platform:mergeReleaseJavaResource
> Task :opencine:platform:syncReleaseLibJars
> Task :opencine:platform:bundleReleaseLocalLintAar
> Task :opencine:media:compileKotlin
> Task :opencine:streaming:compileReleaseKotlin
> Task :opencine:streaming:compileReleaseJavaWithJavac NO-SOURCE
> Task :opencine:streaming:bundleLibCompileToJarRelease
> Task :opencine:streaming:mergeReleaseGeneratedProguardFiles
> Task :opencine:streaming:exportReleaseConsumerProguardFiles
> Task :opencine:streaming:bundleLibRuntimeToJarRelease
> Task :opencine:streaming:compressReleaseJavaRes
> Task :opencine:streaming:createFullJarRelease
> Task :opencine:streaming:generateReleaseLintModel
> Task :opencine:streaming:mergeReleaseConsumerProguardFiles
> Task :opencine:streaming:mergeReleaseJavaResource
> Task :opencine:streaming:syncReleaseLibJars
> Task :opencine:streaming:bundleReleaseLocalLintAar
> Task :opencine:platform:lintVitalAnalyzeRelease
> Task :opencine:platform:generateReleaseLintVitalModel
> Task :opencine:streaming:generateReleaseLintVitalModel

> Task :app:stageSwiftCore
[18/23] Compiling OpenCineMotion GimbalMoveEngine.swift

> Task :opencine:streaming:lintVitalAnalyzeRelease
> Task :opencine:media:compileJava NO-SOURCE
> Task :opencine:media:classes UP-TO-DATE
> Task :opencine:media:jar

> Task :app:stageSwiftCore
[19/23] Compiling OpenCineStreaming AMF0.swift

> Task :opencine:decoder:compileReleaseKotlin
> Task :opencine:decoder:compileReleaseJavaWithJavac NO-SOURCE
> Task :opencine:decoder:bundleLibCompileToJarRelease

> Task :app:stageSwiftCore
[20/24] Compiling OpenCineStreamingAndroid StreamReceiveWire.swift
[21/24] Compiling OpenCineRelay RelayBroadcastStages.swift

> Task :opencine:camera-vocabulary:compileKotlin
> Task :opencine:camera-vocabulary:compileJava NO-SOURCE
> Task :opencine:camera-vocabulary:classes UP-TO-DATE
> Task :opencine:camera-vocabulary:jar

> Task :opencine:native-runtime:compileReleaseKotlin
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/native-runtime/src/main/kotlin/com/opencapture/opencine/runtime/MonitorBitmapVulkanSession.kt:91:21 Unnecessary safe call on a receiver of non-null type 'FeedEffectsRenderPlan'.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/native-runtime/src/main/kotlin/com/opencapture/opencine/runtime/MonitorBitmapVulkanSession.kt:91:47 Unnecessary safe call on a receiver of non-null type 'FeedEffectsRenderPlan'.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/native-runtime/src/main/kotlin/com/opencapture/opencine/runtime/MonitorBitmapVulkanSession.kt:92:21 Unnecessary safe call on a receiver of non-null type 'FeedEffectsRenderPlan'.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/native-runtime/src/main/kotlin/com/opencapture/opencine/runtime/MonitorBitmapVulkanSession.kt:92:55 Unnecessary safe call on a receiver of non-null type 'FeedEffectsRenderPlan'.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/native-runtime/src/main/kotlin/com/opencapture/opencine/runtime/MonitorBitmapVulkanSession.kt:93:21 Unnecessary safe call on a receiver of non-null type 'FeedEffectsRenderPlan'.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/native-runtime/src/main/kotlin/com/opencapture/opencine/runtime/MonitorBitmapVulkanSession.kt:93:56 Unnecessary safe call on a receiver of non-null type 'FeedEffectsRenderPlan'.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/native-runtime/src/main/kotlin/com/opencapture/opencine/runtime/NativeGlesFeedSession.kt:91:39 This class is not recommended for use in Kotlin. Use 'kotlin.Any' instead.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/native-runtime/src/main/kotlin/com/opencapture/opencine/runtime/NativeGlesFeedSession.kt:584:36 Elvis operator (?:) always returns the left operand of non-nullable type 'OesCopyGlProgram'.

> Task :opencine:native-runtime:compileReleaseJavaWithJavac NO-SOURCE
> Task :opencine:native-runtime:bundleLibCompileToJarRelease
> Task :opencine:decoder:mergeReleaseGeneratedProguardFiles
> Task :opencine:decoder:exportReleaseConsumerProguardFiles
> Task :opencine:native-runtime:mergeReleaseGeneratedProguardFiles
> Task :opencine:native-runtime:exportReleaseConsumerProguardFiles
> Task :opencine:decoder:bundleLibRuntimeToJarRelease
> Task :opencine:native-runtime:bundleLibRuntimeToJarRelease
> Task :opencine:decoder:compressReleaseJavaRes
> Task :opencine:native-runtime:compressReleaseJavaRes
> Task :opencine:decoder:createFullJarRelease
> Task :opencine:decoder:generateReleaseLintModel
> Task :opencine:native-runtime:createFullJarRelease
> Task :opencine:native-runtime:generateReleaseLintModel
> Task :opencine:monitor-ui:extractReleaseAnnotations
> Task :opencine:dji:extractReleaseAnnotations
> Task :opencine:decoder:extractReleaseAnnotations
> Task :opencine:decoder:mergeReleaseConsumerProguardFiles
> Task :opencine:decoder:mergeReleaseJavaResource
> Task :opencine:decoder:syncReleaseLibJars
> Task :opencine:decoder:bundleReleaseLocalLintAar
> Task :opencine:native-runtime:extractReleaseAnnotations
> Task :opencine:native-runtime:mergeReleaseConsumerProguardFiles
> Task :opencine:native-runtime:mergeReleaseJavaResource
> Task :opencine:native-runtime:syncReleaseLibJars
> Task :opencine:native-runtime:bundleReleaseLocalLintAar
> Task :opencine:monitor-ui:compileReleaseKotlin
> Task :opencine:dji:compileReleaseKotlin
> Task :opencine:native-runtime:lintVitalAnalyzeRelease
> Task :opencine:decoder:lintVitalAnalyzeRelease
> Task :opencine:native-runtime:generateReleaseLintVitalModel
> Task :opencine:decoder:generateReleaseLintVitalModel

> Task :app:stageSwiftCore
[22/24] Compiling OpenCineMedia Avc.swift

> Task :opencine:dji:compileReleaseKotlin
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/dji/src/main/kotlin/com/opencapture/opencine/dji/BleLink.kt:275:48 'fun connectGatt(p0: Context!, p1: Boolean, p2: BluetoothGattCallback!, p3: Int): BluetoothGatt!' is deprecated. Deprecated in Java.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/dji/src/main/kotlin/com/opencapture/opencine/dji/DjiAndroidMediaService.kt:49:46 Non-public primary constructor is exposed via the generated 'copy()' method of the 'data' class.

The generated 'copy()' will change its visibility in future releases.

To suppress the warning do one of the following:
- Annotate the data class with the '@ConsistentCopyVisibility' annotation.
- Use the '-Xconsistent-data-class-copy-visibility' compiler flag.
- Annotate the data class with the '@ExposedCopyVisibility' annotation 
  (Discouraged, but can be used to keep binary compatibility).

To learn more, see the documentation of the '@ConsistentCopyVisibility' and '@ExposedCopyVisibility' annotations.

This will become an error in a future release. See: https://youtrack.jetbrains.com/issue/KT-11914
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/dji/src/main/kotlin/com/opencapture/opencine/dji/DjiAndroidMediaService.kt:56:35 Non-public primary constructor is exposed via the generated 'copy()' method of the 'data' class.

The generated 'copy()' will change its visibility in future releases.

To suppress the warning do one of the following:
- Annotate the data class with the '@ConsistentCopyVisibility' annotation.
- Use the '-Xconsistent-data-class-copy-visibility' compiler flag.
- Annotate the data class with the '@ExposedCopyVisibility' annotation 
  (Discouraged, but can be used to keep binary compatibility).

To learn more, see the documentation of the '@ConsistentCopyVisibility' and '@ExposedCopyVisibility' annotations.

This will become an error in a future release. See: https://youtrack.jetbrains.com/issue/KT-11914
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/dji/src/main/kotlin/com/opencapture/opencine/dji/GimbalProgram.kt:578:39 Elvis operator (?:) always returns the left operand of non-nullable type 'GimbalMoveEngine.Leg'.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/dji/src/main/kotlin/com/opencapture/opencine/dji/PocketCameraSession.kt:596:34 Condition is always 'true'.

> Task :opencine:dji:compileReleaseJavaWithJavac NO-SOURCE
> Task :opencine:dji:mergeReleaseGeneratedProguardFiles
> Task :opencine:dji:exportReleaseConsumerProguardFiles
> Task :opencine:dji:compressReleaseJavaRes
> Task :opencine:dji:bundleLibCompileToJarRelease
> Task :opencine:dji:bundleLibRuntimeToJarRelease
> Task :opencine:dji:generateReleaseLintModel
> Task :opencine:dji:createFullJarRelease
> Task :opencine:dji:mergeReleaseJavaResource
> Task :opencine:dji:mergeReleaseConsumerProguardFiles
> Task :opencine:dji:syncReleaseLibJars
> Task :opencine:dji:bundleReleaseLocalLintAar
> Task :opencine:dji:generateReleaseLintVitalModel

> Task :opencine:monitor-ui:compileReleaseKotlin
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/monitor-ui/src/main/kotlin/com/opencapture/monitorui/MonitorFramingMenus.kt:178:9 'fun BasicTextField(value: String, onValueChange: (String) -> Unit, modifier: Modifier = ..., enabled: Boolean = ..., readOnly: Boolean = ..., textStyle: TextStyle = ..., keyboardOptions: KeyboardOptions = ..., keyboardActions: KeyboardActions = ..., singleLine: Boolean = ..., maxLines: Int = ..., minLines: Int = ..., visualTransformation: VisualTransformation = ..., onTextLayout: (TextLayoutResult) -> Unit = ..., interactionSource: MutableInteractionSource? = ..., cursorBrush: Brush = ..., decorationBox: ComposableFunction1<ComposableFunction0<Unit>, Unit> = ...): Unit' is deprecated. Use the BasicTextField(state: TextFieldState, ...) overload instead. To migrate: create a TextFieldState via rememberTextFieldState(initialText) in composition or TextFieldState(initialText) in a state holder; read text from state.text and update it programmatically via state.edit { ... } or state.setTextAndPlaceCursorAtEnd(text); observe text changes for side effects via snapshotFlow { state.text }.collect { ... }; and replace onValueChange input filtering with InputTransformation, visualTransformation with OutputTransformation (or BasicSecureTextField for passwords), singleLine/maxLines/minLines with TextFieldLineLimits, decorationBox with TextFieldDecorator, and keyboardActions with KeyboardActionHandler. See https://developer.android.com/develop/ui/compose/text/migrate-state-based for full migration guidance.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/monitor-ui/src/main/kotlin/com/opencapture/monitorui/MonitorFramingMenus.kt:208:17 'fun Slider(value: Float, onValueChange: (Float) -> Unit, modifier: Modifier = ..., enabled: Boolean = ..., valueRange: ClosedFloatingPointRange<Float> = ..., steps: Int = ..., onValueChangeFinished: (() -> Unit)? = ..., colors: SliderColors = ..., interactionSource: MutableInteractionSource = ...): Unit' is deprecated. Use the Slider overload that accepts SliderState, onValueChange, and onValueChangeFinished instead.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/monitor-ui/src/main/kotlin/com/opencapture/monitorui/MonitorFramingMenus.kt:239:17 'fun Slider(value: Float, onValueChange: (Float) -> Unit, modifier: Modifier = ..., enabled: Boolean = ..., valueRange: ClosedFloatingPointRange<Float> = ..., steps: Int = ..., onValueChangeFinished: (() -> Unit)? = ..., colors: SliderColors = ..., interactionSource: MutableInteractionSource = ...): Unit' is deprecated. Use the Slider overload that accepts SliderState, onValueChange, and onValueChangeFinished instead.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/monitor-ui/src/main/kotlin/com/opencapture/monitorui/MonitorTelemetry.kt:182:47 The corresponding parameter in the supertype 'MeasurePolicy' is named 'measurables'. This may cause problems when calling this function with named arguments.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/monitor-ui/src/main/kotlin/com/opencapture/monitorui/MonitorTelemetryPadding.kt:10:36 Non-public primary constructor is exposed via the generated 'copy()' method of the 'data' class.

The generated 'copy()' will change its visibility in future releases.

To suppress the warning do one of the following:
- Annotate the data class with the '@ConsistentCopyVisibility' annotation.
- Use the '-Xconsistent-data-class-copy-visibility' compiler flag.
- Annotate the data class with the '@ExposedCopyVisibility' annotation 
  (Discouraged, but can be used to keep binary compatibility).

To learn more, see the documentation of the '@ConsistentCopyVisibility' and '@ExposedCopyVisibility' annotations.

This will become an error in a future release. See: https://youtrack.jetbrains.com/issue/KT-11914
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/monitor-ui/src/main/kotlin/com/opencapture/monitorui/livestream/LiveStreamViews.kt:224:35 'fun interface VisualTransformation : Any' is deprecated. The TextField flavors that use VisualTransformation are deprecated. Please refer to OutputTransformation.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/monitor-ui/src/main/kotlin/com/opencapture/monitorui/livestream/LiveStreamViews.kt:227:49 'class TransformedText : Any' is deprecated. The TextField flavors that use VisualTransformation are deprecated. Please refer to OutputTransformation.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/monitor-ui/src/main/kotlin/com/opencapture/monitorui/livestream/LiveStreamViews.kt:228:36 'constructor(text: AnnotatedString, offsetMapping: OffsetMapping): TransformedText' is deprecated. The TextField flavors that use VisualTransformation are deprecated. Please refer to OutputTransformation.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/monitor-ui/src/main/kotlin/com/opencapture/monitorui/livestream/LiveStreamViews.kt:228:58 'interface OffsetMapping : Any' is deprecated. The TextField flavors that use VisualTransformation are deprecated. Please refer to OutputTransformation.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/monitor-ui/src/main/kotlin/com/opencapture/monitorui/livestream/LiveStreamViews.kt:228:72 'val Identity: OffsetMapping' is deprecated. The TextField flavors that use VisualTransformation are deprecated. Please refer to OutputTransformation.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/monitor-ui/src/main/kotlin/com/opencapture/monitorui/livestream/LiveStreamViews.kt:230:16 'constructor(text: AnnotatedString, offsetMapping: OffsetMapping): TransformedText' is deprecated. The TextField flavors that use VisualTransformation are deprecated. Please refer to OutputTransformation.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/monitor-ui/src/main/kotlin/com/opencapture/monitorui/livestream/LiveStreamViews.kt:230:79 'interface OffsetMapping : Any' is deprecated. The TextField flavors that use VisualTransformation are deprecated. Please refer to OutputTransformation.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/monitor-ui/src/main/kotlin/com/opencapture/monitorui/livestream/LiveStreamViews.kt:248:5 'fun BasicTextField(value: String, onValueChange: (String) -> Unit, modifier: Modifier = ..., enabled: Boolean = ..., readOnly: Boolean = ..., textStyle: TextStyle = ..., keyboardOptions: KeyboardOptions = ..., keyboardActions: KeyboardActions = ..., singleLine: Boolean = ..., maxLines: Int = ..., minLines: Int = ..., visualTransformation: VisualTransformation = ..., onTextLayout: (TextLayoutResult) -> Unit = ..., interactionSource: MutableInteractionSource? = ..., cursorBrush: Brush = ..., decorationBox: ComposableFunction1<ComposableFunction0<Unit>, Unit> = ...): Unit' is deprecated. Use the BasicTextField(state: TextFieldState, ...) overload instead. To migrate: create a TextFieldState via rememberTextFieldState(initialText) in composition or TextFieldState(initialText) in a state holder; read text from state.text and update it programmatically via state.edit { ... } or state.setTextAndPlaceCursorAtEnd(text); observe text changes for side effects via snapshotFlow { state.text }.collect { ... }; and replace onValueChange input filtering with InputTransformation, visualTransformation with OutputTransformation (or BasicSecureTextField for passwords), singleLine/maxLines/minLines with TextFieldLineLimits, decorationBox with TextFieldDecorator, and keyboardActions with KeyboardActionHandler. See https://developer.android.com/develop/ui/compose/text/migrate-state-based for full migration guidance.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/monitor-ui/src/main/kotlin/com/opencapture/monitorui/livestream/LiveStreamViews.kt:252:65 'fun interface VisualTransformation : Any' is deprecated. The TextField flavors that use VisualTransformation are deprecated. Please refer to OutputTransformation.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/monitor-ui/src/main/kotlin/com/opencapture/monitorui/settings/MonitorSettingsInputs.kt:154:13 'fun BasicTextField(value: String, onValueChange: (String) -> Unit, modifier: Modifier = ..., enabled: Boolean = ..., readOnly: Boolean = ..., textStyle: TextStyle = ..., keyboardOptions: KeyboardOptions = ..., keyboardActions: KeyboardActions = ..., singleLine: Boolean = ..., maxLines: Int = ..., minLines: Int = ..., visualTransformation: VisualTransformation = ..., onTextLayout: (TextLayoutResult) -> Unit = ..., interactionSource: MutableInteractionSource? = ..., cursorBrush: Brush = ..., decorationBox: ComposableFunction1<ComposableFunction0<Unit>, Unit> = ...): Unit' is deprecated. Use the BasicTextField(state: TextFieldState, ...) overload instead. To migrate: create a TextFieldState via rememberTextFieldState(initialText) in composition or TextFieldState(initialText) in a state holder; read text from state.text and update it programmatically via state.edit { ... } or state.setTextAndPlaceCursorAtEnd(text); observe text changes for side effects via snapshotFlow { state.text }.collect { ... }; and replace onValueChange input filtering with InputTransformation, visualTransformation with OutputTransformation (or BasicSecureTextField for passwords), singleLine/maxLines/minLines with TextFieldLineLimits, decorationBox with TextFieldDecorator, and keyboardActions with KeyboardActionHandler. See https://developer.android.com/develop/ui/compose/text/migrate-state-based for full migration guidance.

> Task :opencine:monitor-ui:compileReleaseJavaWithJavac NO-SOURCE
> Task :opencine:monitor-ui:compressReleaseJavaRes
> Task :opencine:monitor-ui:mergeReleaseGeneratedProguardFiles
> Task :opencine:monitor-ui:exportReleaseConsumerProguardFiles
> Task :opencine:monitor-ui:bundleLibCompileToJarRelease
> Task :opencine:monitor-ui:bundleLibRuntimeToJarRelease
> Task :opencine:monitor-ui:createFullJarRelease
> Task :opencine:monitor-ui:generateReleaseLintModel
> Task :opencine:appkit:extractReleaseAnnotations
> Task :opencine:monitor-ui:mergeReleaseConsumerProguardFiles
> Task :opencine:monitor-ui:mergeReleaseJavaResource
> Task :opencine:monitor-ui:syncReleaseLibJars
> Task :opencine:monitor-ui:bundleReleaseLocalLintAar
> Task :opencine:dji:lintVitalAnalyzeRelease
> Task :opencine:monitor-ui:generateReleaseLintVitalModel
> Task :opencine:appkit:compileReleaseKotlin

> Task :app:stageSwiftCore
[23/26] Compiling OpenCineCameraVocabulary AudioMeterLevels.swift
[24/26] Compiling MonitorPresentation AppLanguage.swift

> Task :opencine:monitor-ui:lintVitalAnalyzeRelease

> Task :opencine:appkit:compileReleaseKotlin
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/appkit/src/main/kotlin/com/opencapture/opencine/appkit/BodyRecordsV0.kt:65:32 Cast is redundant.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/appkit/src/main/kotlin/com/opencapture/opencine/appkit/MonitorControlModel.kt:78:30 Non-public primary constructor is exposed via the generated 'copy()' method of the 'data' class.

The generated 'copy()' will change its visibility in future releases.

To suppress the warning do one of the following:
- Annotate the data class with the '@ConsistentCopyVisibility' annotation.
- Use the '-Xconsistent-data-class-copy-visibility' compiler flag.
- Annotate the data class with the '@ExposedCopyVisibility' annotation 
  (Discouraged, but can be used to keep binary compatibility).

To learn more, see the documentation of the '@ConsistentCopyVisibility' and '@ExposedCopyVisibility' annotations.

This will become an error in a future release. See: https://youtrack.jetbrains.com/issue/KT-11914
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/appkit/src/main/kotlin/com/opencapture/opencine/appkit/MonitorControlModel.kt:92:36 Non-public primary constructor is exposed via the generated 'copy()' method of the 'data' class.

The generated 'copy()' will change its visibility in future releases.

To suppress the warning do one of the following:
- Annotate the data class with the '@ConsistentCopyVisibility' annotation.
- Use the '-Xconsistent-data-class-copy-visibility' compiler flag.
- Annotate the data class with the '@ExposedCopyVisibility' annotation 
  (Discouraged, but can be used to keep binary compatibility).

To learn more, see the documentation of the '@ConsistentCopyVisibility' and '@ExposedCopyVisibility' annotations.

This will become an error in a future release. See: https://youtrack.jetbrains.com/issue/KT-11914
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/appkit/src/main/kotlin/com/opencapture/opencine/appkit/MonitorControlModel.kt:226:73 Unnecessary safe call on a receiver of non-null type 'CameraSnapshot'.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/appkit/src/main/kotlin/com/opencapture/opencine/appkit/MonitorDeliveryBatch.kt:151:75 Unnecessary safe call on a receiver of non-null type 'MonitorDeliveryUploadService<A (of fun <R, A, H> MonitorDeliveryModel.Companion.runBatch)>'.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/appkit/src/main/kotlin/com/opencapture/opencine/appkit/MonitorMediaLibraryModel.kt:24:50 Non-public primary constructor is exposed via the generated 'copy()' method of the 'data' class.

The generated 'copy()' will change its visibility in future releases.

To suppress the warning do one of the following:
- Annotate the data class with the '@ConsistentCopyVisibility' annotation.
- Use the '-Xconsistent-data-class-copy-visibility' compiler flag.
- Annotate the data class with the '@ExposedCopyVisibility' annotation 
  (Discouraged, but can be used to keep binary compatibility).

To learn more, see the documentation of the '@ConsistentCopyVisibility' and '@ExposedCopyVisibility' annotations.

This will become an error in a future release. See: https://youtrack.jetbrains.com/issue/KT-11914
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/appkit/src/main/kotlin/com/opencapture/opencine/appkit/MonitorMediaLibraryModel.kt:448:26 'fun CoroutineScope.launch(context: NonCancellable, start: CoroutineStart = ..., block: suspend CoroutineScope.() -> Unit): Job' is deprecated. Passing a NonCancellable to `launch` breaks structured concurrency, leading to hard-to-diagnose errors. This pattern should be avoided. This overload will be deprecated with an error in the future.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/appkit/src/main/kotlin/com/opencapture/opencine/appkit/MonitorSetupPresets.kt:227:17 Unused return value of 'runCatching'. It was coerced to 'Unit' due to a functional parameter type.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/appkit/src/main/kotlin/com/opencapture/opencine/appkit/MonitorSetupPresets.kt:249:27 Unused return value of 'runCatching'. It was coerced to 'Unit' due to a functional parameter type.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/appkit/src/main/kotlin/com/opencapture/opencine/appkit/StationNetworkSetup.kt:1062:5 'fun BasicTextField(value: String, onValueChange: (String) -> Unit, modifier: Modifier = ..., enabled: Boolean = ..., readOnly: Boolean = ..., textStyle: TextStyle = ..., keyboardOptions: KeyboardOptions = ..., keyboardActions: KeyboardActions = ..., singleLine: Boolean = ..., maxLines: Int = ..., minLines: Int = ..., visualTransformation: VisualTransformation = ..., onTextLayout: (TextLayoutResult) -> Unit = ..., interactionSource: MutableInteractionSource? = ..., cursorBrush: Brush = ..., decorationBox: ComposableFunction1<ComposableFunction0<Unit>, Unit> = ...): Unit' is deprecated. Use the BasicTextField(state: TextFieldState, ...) overload instead. To migrate: create a TextFieldState via rememberTextFieldState(initialText) in composition or TextFieldState(initialText) in a state holder; read text from state.text and update it programmatically via state.edit { ... } or state.setTextAndPlaceCursorAtEnd(text); observe text changes for side effects via snapshotFlow { state.text }.collect { ... }; and replace onValueChange input filtering with InputTransformation, visualTransformation with OutputTransformation (or BasicSecureTextField for passwords), singleLine/maxLines/minLines with TextFieldLineLimits, decorationBox with TextFieldDecorator, and keyboardActions with KeyboardActionHandler. See https://developer.android.com/develop/ui/compose/text/migrate-state-based for full migration guidance.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/appkit/src/main/kotlin/com/opencapture/opencine/appkit/StationNetworkSetup.kt:1066:55 'constructor(mask: Char = ...): PasswordVisualTransformation' is deprecated. The TextField flavors that use VisualTransformation are deprecated. Please refer to BasicSecureTextField and other SecureTextField composables for password inputs.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/appkit/src/main/kotlin/com/opencapture/opencine/appkit/StationNetworkSetup.kt:1066:91 'fun interface VisualTransformation : Any' is deprecated. The TextField flavors that use VisualTransformation are deprecated. Please refer to OutputTransformation.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/appkit/src/main/kotlin/com/opencapture/opencine/appkit/diagnostics/DiagnosticsHost.kt:50:44 'val debug: Boolean' is deprecated. Use the constructor with an explicit reporting environment.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/appkit/src/main/kotlin/com/opencapture/opencine/appkit/diagnostics/FeedIncidentRuntime.kt:28:33 The corresponding parameter in the supertype 'FeedIncidentSource' is named 'source'. This may cause problems when calling this function with named arguments.

> Task :opencine:appkit:compileReleaseJavaWithJavac NO-SOURCE
> Task :opencine:appkit:mergeReleaseGeneratedProguardFiles
> Task :opencine:appkit:exportReleaseConsumerProguardFiles
> Task :opencine:appkit:compressReleaseJavaRes
> Task :opencine:appkit:bundleLibCompileToJarRelease
> Task :opencine:appkit:bundleLibRuntimeToJarRelease
> Task :opencine:appkit:generateReleaseLintModel

> Task :opencine:appkit-sentry:compileReleaseKotlin
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/appkit-sentry/src/main/kotlin/com/opencapture/opencine/appkit/sentry/SentryReliabilitySink.kt:125:13 'var isSendDefaultPii: Boolean' is deprecated. Deprecated in Java.

> Task :opencine:media3:compileReleaseKotlin
> Task :opencine:media3:compileReleaseJavaWithJavac NO-SOURCE
> Task :opencine:appkit-sentry:compileReleaseJavaWithJavac NO-SOURCE
> Task :opencine:media3:mergeReleaseGeneratedProguardFiles
> Task :opencine:appkit-sentry:mergeReleaseGeneratedProguardFiles
> Task :opencine:media3:exportReleaseConsumerProguardFiles
> Task :opencine:appkit-sentry:exportReleaseConsumerProguardFiles
> Task :opencine:media3:bundleLibCompileToJarRelease
> Task :opencine:appkit-sentry:bundleLibCompileToJarRelease
> Task :opencine:appkit-sentry:bundleLibRuntimeToJarRelease
> Task :opencine:media3:bundleLibRuntimeToJarRelease
> Task :opencine:appkit-sentry:compressReleaseJavaRes
> Task :opencine:media3:compressReleaseJavaRes
> Task :opencine:media3:createFullJarRelease
> Task :opencine:appkit-sentry:createFullJarRelease
> Task :opencine:appkit:createFullJarRelease
> Task :opencine:camera-controls:extractReleaseAnnotations
> Task :opencine:appkit-sentry:generateReleaseLintModel
> Task :opencine:media3:generateReleaseLintModel
> Task :opencine:media3:mergeReleaseConsumerProguardFiles
> Task :opencine:media3:extractReleaseAnnotations
> Task :opencine:media3:mergeReleaseJavaResource
> Task :opencine:appkit-sentry:extractReleaseAnnotations
> Task :opencine:appkit-sentry:mergeReleaseConsumerProguardFiles
> Task :opencine:appkit-sentry:mergeReleaseJavaResource
> Task :opencine:media3:syncReleaseLibJars
> Task :opencine:appkit-sentry:syncReleaseLibJars
> Task :opencine:appkit-sentry:bundleReleaseLocalLintAar
> Task :opencine:media3:bundleReleaseLocalLintAar
> Task :opencine:appkit:mergeReleaseConsumerProguardFiles
> Task :opencine:appkit:mergeReleaseJavaResource
> Task :opencine:appkit:syncReleaseLibJars
> Task :opencine:appkit:bundleReleaseLocalLintAar
> Task :opencine:media3:lintVitalAnalyzeRelease
> Task :opencine:appkit-sentry:lintVitalAnalyzeRelease
> Task :opencine:media3:generateReleaseLintVitalModel
> Task :opencine:appkit:generateReleaseLintVitalModel
> Task :opencine:appkit-sentry:generateReleaseLintVitalModel

> Task :app:stageSwiftCore
[25/27] Compiling OpenCineDJI BleAdvert.swift
[26/29] Compiling OpenPocketViewCore ConnectionPhase.swift

> Task :opencine:camera-controls:compileReleaseKotlin
> Task :opencine:appkit:lintVitalAnalyzeRelease

> Task :app:stageSwiftCore
[27/29] Compiling OpenCineDJIAndroid DjiNativeJNI.swift
[28/30] Compiling OpenPocketCineAndroidFacade AndroidSessionWire.swift
[28/30] Write Objects.LinkFileList
[29/30] Linking libOpenPocketCineAndroid.so
Build of product 'OpenPocketCineAndroid' complete! (259.42s)
Staged 17 native libraries for arm64-v8a → /home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/build/generated/swiftCore/jniLibs/arm64-v8a

> Task :app:preBuild
> Task :app:prePerfBuild
> Task :app:checkPerfDuplicateClasses
> Task :app:generatePerfResources
> Task :app:mergePerfJniLibFolders
> Task :app:generatePerfBuildConfig
> Task :app:packagePerfResources
> Task :app:javaPreCompilePerf
> Task :app:processPerfNavigationResources
> Task :app:mergePerfArtProfile
> Task :app:checkPerfAarMetadata
> Task :app:mapPerfSourceSetPaths
> Task :app:compilePerfNavigationResources

> Task :opencine:camera-controls:compileReleaseKotlin
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/camera-controls/src/main/kotlin/com/opencapture/opencine/cameracontrols/AssistViews.kt:766:13 'when' is exhaustive so 'else' is redundant here.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/camera-controls/src/main/kotlin/com/opencapture/opencine/cameracontrols/LiveControlSheets.kt:825:47 Unnecessary safe call on a receiver of non-null type 'CaptureAudioService'.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/camera-controls/src/main/kotlin/com/opencapture/opencine/cameracontrols/LiveGimbalChrome.kt:610:17 'fun Slider(value: Float, onValueChange: (Float) -> Unit, modifier: Modifier = ..., enabled: Boolean = ..., valueRange: ClosedFloatingPointRange<Float> = ..., steps: Int = ..., onValueChangeFinished: (() -> Unit)? = ..., colors: SliderColors = ..., interactionSource: MutableInteractionSource = ...): Unit' is deprecated. Use the Slider overload that accepts SliderState, onValueChange, and onValueChangeFinished instead.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/camera-controls/src/main/kotlin/com/opencapture/opencine/cameracontrols/LiveZoomChrome.kt:122:18 Condition is always 'true'.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/camera-controls/src/main/kotlin/com/opencapture/opencine/cameracontrols/LutPicker.kt:227:107 Unnecessary safe call on a receiver of non-null type 'CameraLUTProfile'.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/camera-controls/src/main/kotlin/com/opencapture/opencine/cameracontrols/MonitorOperatorLiveBody.kt:644:38 Condition is always 'true'.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/camera-controls/src/main/kotlin/com/opencapture/opencine/cameracontrols/MonitorOperatorLiveBody.kt:654:40 Condition is always 'true'.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/camera-controls/src/main/kotlin/com/opencapture/opencine/cameracontrols/MonitorOperatorMediaScreen.kt:74:90 Expression is unused.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/camera-controls/src/main/kotlin/com/opencapture/opencine/cameracontrols/MonitorOperatorMediaScreen.kt:183:40 Unnecessary safe call on a receiver of non-null type 'MonitorOperatorMediaDelivery<P (of fun <P> MonitorOperatorMediaScreen)>'.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/camera-controls/src/main/kotlin/com/opencapture/opencine/cameracontrols/MonitorOperatorSettingsBody.kt:61:30 'class MonitorOperatorBorrowedDisplay : Any' is deprecated. Compose an explicit typed display source when migrating the shared settings.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/camera-controls/src/main/kotlin/com/opencapture/opencine/cameracontrols/MonitorOperatorSettingsConfiguration.kt:484:22 'class MonitorOperatorBorrowedDisplay : Any' is deprecated. Compose an explicit typed display source when migrating the shared settings.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/camera-controls/src/main/kotlin/com/opencapture/opencine/cameracontrols/MonitorOperatorSettingsConfiguration.kt:803:5 'fun BasicTextField(value: String, onValueChange: (String) -> Unit, modifier: Modifier = ..., enabled: Boolean = ..., readOnly: Boolean = ..., textStyle: TextStyle = ..., keyboardOptions: KeyboardOptions = ..., keyboardActions: KeyboardActions = ..., singleLine: Boolean = ..., maxLines: Int = ..., minLines: Int = ..., visualTransformation: VisualTransformation = ..., onTextLayout: (TextLayoutResult) -> Unit = ..., interactionSource: MutableInteractionSource? = ..., cursorBrush: Brush = ..., decorationBox: ComposableFunction1<ComposableFunction0<Unit>, Unit> = ...): Unit' is deprecated. Use the BasicTextField(state: TextFieldState, ...) overload instead. To migrate: create a TextFieldState via rememberTextFieldState(initialText) in composition or TextFieldState(initialText) in a state holder; read text from state.text and update it programmatically via state.edit { ... } or state.setTextAndPlaceCursorAtEnd(text); observe text changes for side effects via snapshotFlow { state.text }.collect { ... }; and replace onValueChange input filtering with InputTransformation, visualTransformation with OutputTransformation (or BasicSecureTextField for passwords), singleLine/maxLines/minLines with TextFieldLineLimits, decorationBox with TextFieldDecorator, and keyboardActions with KeyboardActionHandler. See https://developer.android.com/develop/ui/compose/text/migrate-state-based for full migration guidance.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/camera-controls/src/main/kotlin/com/opencapture/opencine/cameracontrols/MonitorOperatorSettingsConfiguration.kt:807:32 'constructor(mask: Char = ...): PasswordVisualTransformation' is deprecated. The TextField flavors that use VisualTransformation are deprecated. Please refer to BasicSecureTextField and other SecureTextField composables for password inputs.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/camera-controls/src/main/kotlin/com/opencapture/opencine/cameracontrols/MonitorOperatorWatcherScreen.kt:101:48 'constructor(mask: Char = ...): PasswordVisualTransformation' is deprecated. The TextField flavors that use VisualTransformation are deprecated. Please refer to BasicSecureTextField and other SecureTextField composables for password inputs.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/camera-controls/src/main/kotlin/com/opencapture/opencine/cameracontrols/MonitorTeleprompterScreen.kt:208:5 'fun BasicTextField(value: String, onValueChange: (String) -> Unit, modifier: Modifier = ..., enabled: Boolean = ..., readOnly: Boolean = ..., textStyle: TextStyle = ..., keyboardOptions: KeyboardOptions = ..., keyboardActions: KeyboardActions = ..., singleLine: Boolean = ..., maxLines: Int = ..., minLines: Int = ..., visualTransformation: VisualTransformation = ..., onTextLayout: (TextLayoutResult) -> Unit = ..., interactionSource: MutableInteractionSource? = ..., cursorBrush: Brush = ..., decorationBox: ComposableFunction1<ComposableFunction0<Unit>, Unit> = ...): Unit' is deprecated. Use the BasicTextField(state: TextFieldState, ...) overload instead. To migrate: create a TextFieldState via rememberTextFieldState(initialText) in composition or TextFieldState(initialText) in a state holder; read text from state.text and update it programmatically via state.edit { ... } or state.setTextAndPlaceCursorAtEnd(text); observe text changes for side effects via snapshotFlow { state.text }.collect { ... }; and replace onValueChange input filtering with InputTransformation, visualTransformation with OutputTransformation (or BasicSecureTextField for passwords), singleLine/maxLines/minLines with TextFieldLineLimits, decorationBox with TextFieldDecorator, and keyboardActions with KeyboardActionHandler. See https://developer.android.com/develop/ui/compose/text/migrate-state-based for full migration guidance.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/camera-controls/src/main/kotlin/com/opencapture/opencine/cameracontrols/MonitorTeleprompterScreen.kt:279:67 'fun rememberModalBottomSheetState(skipPartiallyExpanded: Boolean = ..., confirmValueChange: (SheetValue) -> Boolean = ...): SheetState' is deprecated. Use rememberBottomSheetState with Hidden initial value.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/camera-controls/src/main/kotlin/com/opencapture/opencine/cameracontrols/WatcherBrowse.kt:88:44 'constructor(mask: Char = ...): PasswordVisualTransformation' is deprecated. The TextField flavors that use VisualTransformation are deprecated. Please refer to BasicSecureTextField and other SecureTextField composables for password inputs.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/camera-controls/src/main/kotlin/com/opencapture/opencine/cameracontrols/gyro/GyroDriftSheet.kt:41:22 'fun rememberModalBottomSheetState(skipPartiallyExpanded: Boolean = ..., confirmValueChange: (SheetValue) -> Boolean = ...): SheetState' is deprecated. Use rememberBottomSheetState with Hidden initial value.

> Task :app:parsePerfLocalResources
> Task :app:mergePerfNativeLibs
> Task :app:generatePerfRFile
> Task :app:createPerfCompatibleScreenManifests
> Task :app:extractDeepLinksPerf
> Task :app:extractProguardFiles
> Task :app:mergePerfStartupProfile
> Task :opencine:camera-controls:compileReleaseJavaWithJavac NO-SOURCE
> Task :opencine:camera-controls:bundleLibCompileToJarRelease
> Task :app:mergePerfAssets
> Task :app:stripPerfDebugSymbols
> Task :app:processPerfMainManifest
> Task :app:processPerfManifest
> Task :app:processPerfManifestForPackage
> Task :app:extractPerfVersionControlInfo
> Task :app:compressPerfAssets
> Task :app:collectPerfDependencies
> Task :app:sdkPerfDependencyData
> Task :app:writePerfAppMetadata
> Task :app:writePerfSigningConfigVersions
> Task :opencine:camera-controls:mergeReleaseGeneratedProguardFiles
> Task :opencine:camera-controls:exportReleaseConsumerProguardFiles
> Task :opencine:camera-controls:bundleLibRuntimeToJarRelease
> Task :app:extractPerfNativeSymbolTables
> Task :opencine:camera-controls:compressReleaseJavaRes
> Task :opencine:camera-controls:createFullJarRelease
> Task :app:mergePerfResources
> Task :opencine:camera-controls:generateReleaseLintModel
> Task :app:validateSigningPerf
> Task :opencine:camera-controls:mergeReleaseConsumerProguardFiles
> Task :opencine:appkit-native:extractReleaseAnnotations
> Task :opencine:camera-controls:mergeReleaseJavaResource
> Task :opencine:camera-controls:syncReleaseLibJars
> Task :opencine:camera-controls:bundleReleaseLocalLintAar
> Task :opencine:camera-controls:generateReleaseLintVitalModel
> Task :app:processPerfResources

> Task :opencine:appkit-native:compileReleaseKotlin
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/appkit-native/src/main/kotlin/com/opencapture/opencine/appkitnative/LiveStreamCoordinator.kt:332:25 'when' is exhaustive so 'else' is redundant here.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/appkit-native/src/main/kotlin/com/opencapture/opencine/appkitnative/MonitorLiveFeedHost.kt:378:59 Unnecessary safe call on a receiver of non-null type 'NativeVulkanFeedSession'.

> Task :opencine:appkit-native:compileReleaseJavaWithJavac NO-SOURCE
> Task :opencine:appkit-native:mergeReleaseGeneratedProguardFiles
> Task :opencine:appkit-native:exportReleaseConsumerProguardFiles
> Task :opencine:appkit-native:compressReleaseJavaRes
> Task :opencine:appkit-native:bundleLibCompileToJarRelease
> Task :opencine:appkit-native:bundleLibRuntimeToJarRelease
> Task :opencine:appkit-native:createFullJarRelease
> Task :opencine:appkit-native:mergeReleaseConsumerProguardFiles
> Task :opencine:appkit-native:generateReleaseLintModel
> Task :opencine:appkit-native:mergeReleaseJavaResource
> Task :opencine:appkit-native:syncReleaseLibJars
> Task :opencine:appkit-native:bundleReleaseLocalLintAar
> Task :opencine:appkit-native:generateReleaseLintVitalModel
> Task :opencine:appkit-native:lintVitalAnalyzeRelease
> Task :app:mergePerfNativeDebugMetadata

> Task :app:compilePerfKotlin
e: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/MainActivity.kt:190:59 Unresolved reference 'repeat' on receiver of type 'KeyEvent'.
e: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/settings/RcBindingPanel.kt:66:43 Unresolved reference 'display'.
e: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/settings/RcBindingPanel.kt:69:17 No value passed for parameter 'onClick'.
e: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/settings/RcBindingPanel.kt:69:34 No parameter with name 'onClose' found.
e: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/settings/RcBindingPanel.kt:74:39 Expression 'text' of type 'Color' cannot be invoked as a function. Function 'invoke()' is not found.
e: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/settings/RcBindingPanel.kt:87:91 Unresolved reference 'BindingRow' on receiver of type 'RcBindingAction'.
e: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/settings/RcBindingPanel.kt:88:25 'val' cannot be reassigned.
e: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/settings/RcBindingPanel.kt:88:25 Only expressions are allowed in this context.
e: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/settings/RcBindingPanel.kt:88:34 Syntax error: Expecting ')'.
e: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/settings/RcBindingPanel.kt:88:34 Syntax error: Unexpected tokens (use ';' to separate expressions on the same line).
e: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/settings/RcBindingPanel.kt:89:25 'val' cannot be reassigned.
e: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/settings/RcBindingPanel.kt:89:40 Syntax error: Unexpected tokens (use ';' to separate expressions on the same line).
e: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/settings/RcBindingPanel.kt:90:25 Unresolved reference 'onClick'.
e: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/settings/RcBindingPanel.kt:90:56 Syntax error: Unexpected tokens (use ';' to separate expressions on the same line).
e: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/settings/RcBindingPanel.kt:91:21 Syntax error: Expecting an element.
e: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/settings/RcBindingPanel.kt:99:43 Expression 'text' of type 'Color' cannot be invoked as a function. Function 'invoke()' is not found.
e: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/settings/RcBindingPanel.kt:137:51 Unresolved reference 'display'.
e: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/settings/RcBindingPanel.kt:140:39 Expression 'text' of type 'Color' cannot be invoked as a function. Function 'invoke()' is not found.
e: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/settings/RcBindingPanel.kt:144:50 Expression 'text' of type 'Color' cannot be invoked as a function. Function 'invoke()' is not found.
e: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/settings/RcBindingPanel.kt:167:51 Unresolved reference 'display'.
e: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/settings/RcBindingPanel.kt:173:47 Expression 'text' of type 'Color' cannot be invoked as a function. Function 'invoke()' is not found.

> Task :app:compilePerfKotlin FAILED
> Task :opencine:camera-controls:lintVitalAnalyzeRelease
gradle/actions: Writing build results to /home/runner/work/_temp/.gradle-actions/build-results/__run_3-1797583488722.json

[Incubating] Problems report is available at: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/build/reports/problems/problems-report.html

FAILURE: Build failed with an exception.

* What went wrong:
Execution failed for task ':app:compilePerfKotlin' (registered by plugin 'com.android.internal.application').
> A failure occurred while executing org.jetbrains.kotlin.compilerRunner.btapi.BuildToolsApiCompilationWork
   > Kotlin compiler: UNRESOLVED_REFERENCE
       Kotlin compiler error
         Unresolved reference 'repeat' on receiver of type 'KeyEvent'.
         Location: /home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/MainActivity.kt:190

* Try:
> Run with --stacktrace option to get the stack trace.
> Run with --info or --debug option to get more log output.
> Run with --scan to get full insights from a Build Scan (powered by Develocity).
> Get more help at https://help.gradle.org.

BUILD FAILED in 5m 38s
509 actionable tasks: 509 executed
Configuration cache entry stored.
```
