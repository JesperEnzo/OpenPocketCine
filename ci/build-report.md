# Perf build report — run 50215424832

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
> Task :app:generatePerfAssets UP-TO-DATE
> Task :opencine:core:processResources NO-SOURCE
> Task :opencine:media:checkKotlinGradlePluginConfigurationErrors SKIPPED
> Task :opencine:media:processResources NO-SOURCE
> Task :opencine:camera-vocabulary:processResources NO-SOURCE
> Task :opencine:multicam:checkKotlinGradlePluginConfigurationErrors SKIPPED
> Task :opencine:multicam:processResources NO-SOURCE
> Task :opencine:platform:preBuild UP-TO-DATE
> Task :opencine:platform:preReleaseBuild UP-TO-DATE
> Task :app:stageLegalResources
> Task :opencine:media3:preBuild UP-TO-DATE
> Task :opencine:media3:preReleaseBuild UP-TO-DATE
> Task :opencine:media3:mergeReleaseJniLibFolders
> Task :opencine:platform:mergeReleaseJniLibFolders
> Task :opencine:media3:mergeReleaseNativeLibs NO-SOURCE
> Task :opencine:platform:mergeReleaseNativeLibs NO-SOURCE
> Task :opencine:platform:copyReleaseJniLibsProjectOnly
> Task :opencine:native-runtime:preBuild UP-TO-DATE
> Task :opencine:media3:copyReleaseJniLibsProjectOnly
> Task :opencine:native-runtime:preReleaseBuild UP-TO-DATE
> Task :opencine:native-runtime:mergeReleaseJniLibFolders
> Task :opencine:native-runtime:mergeReleaseNativeLibs NO-SOURCE
> Task :opencine:camera-controls:stageLegalResources
> Task :opencine:camera-controls:preBuild
> Task :opencine:camera-controls:preReleaseBuild
> Task :opencine:native-runtime:copyReleaseJniLibsProjectOnly
> Task :opencine:appkit:preBuild UP-TO-DATE
> Task :opencine:appkit:preReleaseBuild UP-TO-DATE
> Task :opencine:camera-controls:mergeReleaseJniLibFolders
> Task :opencine:camera-controls:mergeReleaseNativeLibs NO-SOURCE
> Task :opencine:camera-controls:copyReleaseJniLibsProjectOnly
> Task :opencine:appkit-native:preBuild UP-TO-DATE
> Task :opencine:appkit-native:preReleaseBuild UP-TO-DATE
> Task :opencine:appkit:mergeReleaseJniLibFolders
> Task :opencine:appkit-native:mergeReleaseJniLibFolders
> Task :opencine:appkit:mergeReleaseNativeLibs NO-SOURCE
> Task :opencine:appkit-native:mergeReleaseNativeLibs NO-SOURCE
> Task :opencine:appkit:copyReleaseJniLibsProjectOnly
> Task :opencine:monitor-ui:preBuild UP-TO-DATE
> Task :opencine:monitor-ui:preReleaseBuild UP-TO-DATE
> Task :opencine:appkit-native:copyReleaseJniLibsProjectOnly
> Task :opencine:appkit-sentry:preBuild UP-TO-DATE
> Task :opencine:appkit-sentry:preReleaseBuild UP-TO-DATE
> Task :opencine:monitor-ui:mergeReleaseJniLibFolders
> Task :opencine:appkit-sentry:mergeReleaseJniLibFolders
> Task :opencine:appkit-sentry:mergeReleaseNativeLibs NO-SOURCE
> Task :opencine:monitor-ui:mergeReleaseNativeLibs NO-SOURCE
> Task :opencine:monitor-ui:copyReleaseJniLibsProjectOnly
> Task :opencine:appkit-sentry:copyReleaseJniLibsProjectOnly
> Task :opencine:dji:preBuild UP-TO-DATE
> Task :opencine:dji:preReleaseBuild UP-TO-DATE
> Task :opencine:streaming:preBuild UP-TO-DATE
> Task :opencine:streaming:preReleaseBuild UP-TO-DATE
> Task :opencine:streaming:mergeReleaseJniLibFolders
> Task :opencine:dji:mergeReleaseJniLibFolders
> Task :opencine:streaming:mergeReleaseNativeLibs NO-SOURCE
> Task :opencine:dji:mergeReleaseNativeLibs NO-SOURCE
> Task :opencine:streaming:copyReleaseJniLibsProjectOnly
> Task :opencine:decoder:preBuild UP-TO-DATE
> Task :opencine:decoder:preReleaseBuild UP-TO-DATE
> Task :opencine:dji:copyReleaseJniLibsProjectOnly
> Task :opencine:vulkan:preBuild UP-TO-DATE
> Task :opencine:vulkan:preReleaseBuild UP-TO-DATE
> Task :opencine:decoder:mergeReleaseJniLibFolders
> Task :opencine:decoder:mergeReleaseNativeLibs NO-SOURCE
> Task :opencine:decoder:copyReleaseJniLibsProjectOnly
> Task :opencine:vulkan:mergeReleaseJniLibFolders
> Task :opencine:gyro:preBuild UP-TO-DATE
> Task :opencine:gyro:preReleaseBuild UP-TO-DATE
> Task :opencine:gyro:mergeReleaseJniLibFolders
> Task :opencine:gyro:mergeReleaseNativeLibs NO-SOURCE
> Task :opencine:gyro:copyReleaseJniLibsProjectOnly
> Task :opencine:appkit:generateReleaseResources
> Task :opencine:appkit:packageReleaseResources
> Task :opencine:appkit:processReleaseNavigationResources

> Task :opencine:vulkan:configureCMakeRelWithDebInfo[arm64-v8a]
Checking the license for package CMake 3.22.1 in /usr/local/lib/android/sdk/licenses
License for package CMake 3.22.1 accepted.
Preparing "Install CMake 3.22.1 v.3.22.1".
"Install CMake 3.22.1 v.3.22.1" ready.
Installing CMake 3.22.1 in /usr/local/lib/android/sdk/cmake/3.22.1
"Install CMake 3.22.1 v.3.22.1" complete.
"Install CMake 3.22.1 v.3.22.1" finished.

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
> Task :opencine:appkit-sentry:prepareReleaseArtProfile
> Task :opencine:decoder:prepareReleaseArtProfile
> Task :opencine:dji:prepareReleaseArtProfile
> Task :opencine:gyro:prepareReleaseArtProfile
> Task :opencine:vulkan:prepareReleaseArtProfile
> Task :opencine:appkit-native:prepareReleaseArtProfile
> Task :opencine:media3:prepareReleaseArtProfile
> Task :opencine:native-runtime:prepareReleaseArtProfile
> Task :opencine:streaming:prepareReleaseArtProfile
> Task :opencine:appkit:prepareReleaseArtProfile
> Task :opencine:camera-controls:prepareReleaseArtProfile
> Task :opencine:platform:prepareReleaseArtProfile
> Task :opencine:monitor-ui:prepareReleaseArtProfile
> Task :opencine:camera-controls:writeReleaseAarMetadata
> Task :opencine:gyro:writeReleaseAarMetadata
> Task :opencine:streaming:writeReleaseAarMetadata
> Task :opencine:dji:writeReleaseAarMetadata
> Task :opencine:media3:writeReleaseAarMetadata
> Task :opencine:appkit-sentry:writeReleaseAarMetadata
> Task :opencine:monitor-ui:writeReleaseAarMetadata
> Task :opencine:appkit-native:writeReleaseAarMetadata
> Task :opencine:platform:writeReleaseAarMetadata
> Task :opencine:native-runtime:writeReleaseAarMetadata
> Task :opencine:decoder:writeReleaseAarMetadata
> Task :opencine:appkit:writeReleaseAarMetadata
> Task :opencine:vulkan:writeReleaseAarMetadata
> Task :opencine:platform:processReleaseManifest
> Task :opencine:camera-controls:extractDeepLinksRelease
> Task :opencine:decoder:processReleaseManifest
> Task :opencine:dji:processReleaseManifest
> Task :opencine:appkit-native:extractDeepLinksRelease
> Task :opencine:vulkan:extractDeepLinksRelease
> Task :opencine:streaming:processReleaseManifest
> Task :opencine:platform:extractDeepLinksRelease
> Task :opencine:media3:extractDeepLinksRelease
> Task :opencine:media3:processReleaseManifest
> Task :opencine:appkit:processReleaseManifest
> Task :opencine:gyro:extractDeepLinksRelease
> Task :opencine:native-runtime:extractDeepLinksRelease
> Task :opencine:native-runtime:processReleaseManifest
> Task :opencine:monitor-ui:extractDeepLinksRelease
> Task :opencine:monitor-ui:processReleaseManifest
> Task :opencine:decoder:extractDeepLinksRelease
> Task :opencine:appkit-sentry:processReleaseManifest
> Task :opencine:dji:extractDeepLinksRelease
> Task :opencine:appkit-native:processReleaseManifest
> Task :opencine:streaming:extractDeepLinksRelease
> Task :opencine:appkit:extractDeepLinksRelease
> Task :opencine:camera-controls:processReleaseManifest
> Task :opencine:appkit-sentry:extractDeepLinksRelease
> Task :opencine:vulkan:processReleaseManifest
> Task :opencine:gyro:processReleaseManifest
> Task :opencine:appkit-sentry:mapReleaseSourceSetPaths
> Task :opencine:dji:mapReleaseSourceSetPaths
> Task :opencine:appkit-sentry:compileReleaseLibraryResources
> Task :opencine:appkit:mapReleaseSourceSetPaths
> Task :opencine:media3:mapReleaseSourceSetPaths
> Task :opencine:appkit-native:mapReleaseSourceSetPaths
> Task :opencine:appkit-native:compileReleaseLibraryResources
> Task :opencine:appkit:compileReleaseLibraryResources
> Task :opencine:camera-controls:mapReleaseSourceSetPaths
> Task :opencine:vulkan:mapReleaseSourceSetPaths
> Task :opencine:decoder:mapReleaseSourceSetPaths
> Task :opencine:decoder:compileReleaseLibraryResources
> Task :opencine:media3:compileReleaseLibraryResources
> Task :opencine:streaming:mapReleaseSourceSetPaths
> Task :opencine:streaming:compileReleaseLibraryResources
> Task :opencine:gyro:mapReleaseSourceSetPaths
> Task :opencine:gyro:compileReleaseLibraryResources
> Task :opencine:platform:mapReleaseSourceSetPaths
> Task :opencine:platform:compileReleaseLibraryResources
> Task :opencine:dji:compileReleaseLibraryResources
> Task :opencine:native-runtime:mapReleaseSourceSetPaths
> Task :opencine:native-runtime:compileReleaseLibraryResources
> Task :opencine:monitor-ui:mapReleaseSourceSetPaths
> Task :opencine:camera-controls:compileReleaseLibraryResources
> Task :opencine:monitor-ui:compileReleaseLibraryResources
> Task :opencine:vulkan:compileReleaseLibraryResources
> Task :opencine:vulkan:bundleLibRuntimeToJarRelease
> Task :opencine:vulkan:compressReleaseJavaRes
> Task :opencine:vulkan:generateReleaseAssets UP-TO-DATE
> Task :opencine:vulkan:mergeReleaseAssets
> Task :opencine:appkit-sentry:generateReleaseAssets UP-TO-DATE
> Task :opencine:appkit-sentry:mergeReleaseAssets
> Task :opencine:camera-controls:generateReleaseAssets UP-TO-DATE
> Task :opencine:camera-controls:mergeReleaseAssets
> Task :opencine:gyro:generateReleaseAssets UP-TO-DATE
> Task :opencine:gyro:mergeReleaseAssets
> Task :opencine:appkit:generateReleaseAssets UP-TO-DATE
> Task :opencine:appkit:mergeReleaseAssets
> Task :opencine:native-runtime:generateReleaseAssets UP-TO-DATE
> Task :opencine:native-runtime:mergeReleaseAssets
> Task :opencine:decoder:generateReleaseAssets UP-TO-DATE
> Task :opencine:decoder:mergeReleaseAssets
> Task :opencine:dji:generateReleaseAssets UP-TO-DATE
> Task :opencine:dji:mergeReleaseAssets
> Task :opencine:appkit-native:generateReleaseAssets UP-TO-DATE
> Task :opencine:appkit-native:mergeReleaseAssets
> Task :opencine:monitor-ui:generateReleaseAssets UP-TO-DATE
> Task :opencine:monitor-ui:mergeReleaseAssets
> Task :opencine:platform:generateReleaseAssets UP-TO-DATE
> Task :opencine:platform:mergeReleaseAssets
> Task :opencine:media3:generateReleaseAssets UP-TO-DATE
> Task :opencine:media3:mergeReleaseAssets
> Task :opencine:streaming:generateReleaseAssets UP-TO-DATE
> Task :opencine:streaming:mergeReleaseAssets
> Task :opencine:vulkan:createFullJarRelease
> Task :opencine:appkit:extractProguardFiles
> Task :opencine:monitor-ui:extractProguardFiles
> Task :opencine:monitor-ui:prepareLintJarForPublish
> Task :opencine:appkit:prepareLintJarForPublish
> Task :opencine:camera-controls:extractProguardFiles
> Task :opencine:gyro:extractProguardFiles
> Task :opencine:gyro:prepareLintJarForPublish
> Task :opencine:decoder:extractProguardFiles
> Task :opencine:streaming:prepareLintJarForPublish
> Task :opencine:vulkan:prepareLintJarForPublish
> Task :opencine:platform:prepareLintJarForPublish
> Task :opencine:platform:extractProguardFiles
> Task :opencine:native-runtime:extractProguardFiles
> Task :opencine:vulkan:extractProguardFiles
> Task :opencine:vulkan:generateReleaseLintModel
> Task :opencine:camera-controls:prepareLintJarForPublish
> Task :opencine:native-runtime:prepareLintJarForPublish
> Task :opencine:decoder:prepareLintJarForPublish
> Task :opencine:dji:extractProguardFiles
> Task :opencine:appkit-native:extractProguardFiles
> Task :opencine:streaming:extractProguardFiles
> Task :opencine:dji:prepareLintJarForPublish
> Task :opencine:appkit-sentry:extractProguardFiles
> Task :opencine:media3:prepareLintJarForPublish
> Task :opencine:media3:extractProguardFiles
> Task :opencine:appkit-native:prepareLintJarForPublish
> Task :opencine:appkit-sentry:prepareLintJarForPublish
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
> Task :opencine:gyro:compileReleaseKotlin
> Task :opencine:gyro:compileReleaseJavaWithJavac NO-SOURCE
> Task :opencine:gyro:bundleLibCompileToJarRelease
> Task :opencine:gyro:mergeReleaseGeneratedProguardFiles
> Task :opencine:gyro:exportReleaseConsumerProguardFiles
> Task :opencine:gyro:bundleLibRuntimeToJarRelease
> Task :opencine:gyro:compressReleaseJavaRes
> Task :opencine:gyro:createFullJarRelease
> Task :opencine:gyro:generateReleaseLintModel
> Task :opencine:vulkan:mergeReleaseConsumerProguardFiles
> Task :opencine:vulkan:extractReleaseAnnotations
> Task :opencine:gyro:checkReleaseAarMetadata
> Task :opencine:gyro:extractDeepLinksForAarRelease
> Task :opencine:gyro:extractReleaseAnnotations
> Task :opencine:gyro:mergeReleaseConsumerProguardFiles
> Task :opencine:gyro:mergeReleaseJavaResource
> Task :opencine:vulkan:mergeReleaseJavaResource
> Task :opencine:vulkan:syncReleaseLibJars
> Task :opencine:vulkan:bundleReleaseLocalLintAar
> Task :opencine:gyro:syncReleaseLibJars
> Task :opencine:appkit-native:writeReleaseLintModelMetadata
> Task :opencine:gyro:bundleReleaseLocalLintAar
> Task :opencine:dji:writeReleaseLintModelMetadata
> Task :opencine:media3:writeReleaseLintModelMetadata
> Task :opencine:decoder:writeReleaseLintModelMetadata
> Task :opencine:appkit:writeReleaseLintModelMetadata
> Task :opencine:gyro:writeReleaseLintModelMetadata
> Task :opencine:monitor-ui:writeReleaseLintModelMetadata
> Task :opencine:core:compileKotlin
> Task :opencine:core:compileJava NO-SOURCE
> Task :opencine:core:classes UP-TO-DATE
> Task :opencine:core:jar
> Task :opencine:multicam:compileKotlin
> Task :opencine:multicam:compileJava NO-SOURCE
> Task :opencine:multicam:classes UP-TO-DATE
> Task :opencine:multicam:jar

> Task :opencine:platform:compileReleaseKotlin
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/platform/src/main/kotlin/com/opencapture/opencine/platform/CameraApJoiner.kt:373:47 'field SSID: String!' is deprecated. Deprecated in Java.

> Task :opencine:platform:compileReleaseJavaWithJavac NO-SOURCE
> Task :opencine:platform:bundleLibCompileToJarRelease

> Task :app:stageSwiftCore
[17/19] Compiling OpenCineCore CameraExposureProgram.swift

> Task :opencine:vulkan:lintVitalAnalyzeRelease
> Task :opencine:platform:mergeReleaseGeneratedProguardFiles
> Task :opencine:platform:exportReleaseConsumerProguardFiles
> Task :opencine:platform:bundleLibRuntimeToJarRelease
> Task :opencine:platform:compressReleaseJavaRes
> Task :opencine:platform:generateReleaseLintModel
> Task :opencine:platform:createFullJarRelease
> Task :opencine:streaming:extractReleaseAnnotations
> Task :opencine:platform:extractReleaseAnnotations
> Task :opencine:platform:mergeReleaseConsumerProguardFiles
> Task :opencine:platform:mergeReleaseJavaResource
> Task :opencine:platform:syncReleaseLibJars
> Task :opencine:platform:bundleReleaseLocalLintAar
> Task :opencine:vulkan:writeReleaseLintModelMetadata
> Task :opencine:platform:writeReleaseLintModelMetadata
> Task :opencine:streaming:writeReleaseLintModelMetadata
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
> Task :opencine:camera-controls:writeReleaseLintModelMetadata
> Task :opencine:native-runtime:writeReleaseLintModelMetadata
> Task :opencine:appkit-sentry:writeReleaseLintModelMetadata
> Task :opencine:media:compileKotlin
> Task :opencine:platform:lintVitalAnalyzeRelease

> Task :app:stageSwiftCore
[18/23] Compiling OpenCineMotion GimbalMoveEngine.swift

> Task :opencine:media:compileJava NO-SOURCE
> Task :opencine:media:classes UP-TO-DATE
> Task :opencine:media:jar

> Task :app:stageSwiftCore
[19/23] Compiling OpenCineStreaming AMF0.swift

> Task :opencine:streaming:lintVitalAnalyzeRelease

> Task :app:stageSwiftCore
[20/24] Compiling OpenCineRelay RelayBroadcastStages.swift
[21/24] Compiling OpenCineStreamingAndroid StreamReceiveWire.swift

> Task :opencine:gyro:lintVitalAnalyzeRelease
> Task :opencine:decoder:compileReleaseKotlin
> Task :opencine:decoder:compileReleaseJavaWithJavac NO-SOURCE
> Task :opencine:decoder:bundleLibCompileToJarRelease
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
> Task :opencine:native-runtime:compressReleaseJavaRes
> Task :opencine:decoder:compressReleaseJavaRes
> Task :opencine:native-runtime:createFullJarRelease
> Task :opencine:decoder:createFullJarRelease
> Task :opencine:decoder:generateReleaseLintModel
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
> Task :opencine:decoder:lintVitalAnalyzeRelease
> Task :opencine:monitor-ui:compileReleaseKotlin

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
> Task :opencine:dji:bundleLibCompileToJarRelease
> Task :opencine:dji:bundleLibRuntimeToJarRelease
> Task :opencine:dji:compressReleaseJavaRes
> Task :opencine:dji:generateReleaseLintModel
> Task :opencine:dji:createFullJarRelease
> Task :opencine:dji:mergeReleaseConsumerProguardFiles
> Task :opencine:dji:mergeReleaseJavaResource
> Task :opencine:dji:syncReleaseLibJars
> Task :opencine:dji:bundleReleaseLocalLintAar
> Task :opencine:native-runtime:lintVitalAnalyzeRelease
> Task :opencine:gyro:generateReleaseLintVitalModel
> Task :opencine:decoder:generateReleaseLintVitalModel
> Task :opencine:native-runtime:generateReleaseLintVitalModel
> Task :opencine:streaming:generateReleaseLintVitalModel
> Task :opencine:dji:generateReleaseLintVitalModel
> Task :opencine:vulkan:generateReleaseLintVitalModel
> Task :opencine:platform:generateReleaseLintVitalModel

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

> Task :app:stageSwiftCore
[23/26] Compiling OpenCineCameraVocabulary AudioMeterLevels.swift

> Task :opencine:appkit:compileReleaseKotlin
> Task :opencine:monitor-ui:lintVitalAnalyzeRelease

> Task :app:stageSwiftCore
[24/27] Compiling MonitorPresentation AppLanguage.swift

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
> Task :opencine:appkit:bundleLibRuntimeToJarRelease
> Task :opencine:appkit:bundleLibCompileToJarRelease
> Task :opencine:appkit:createFullJarRelease
> Task :opencine:appkit:generateReleaseLintModel

> Task :opencine:appkit-sentry:compileReleaseKotlin
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/appkit-sentry/src/main/kotlin/com/opencapture/opencine/appkit/sentry/SentryReliabilitySink.kt:125:13 'var isSendDefaultPii: Boolean' is deprecated. Deprecated in Java.

> Task :opencine:media3:compileReleaseKotlin
> Task :opencine:media3:compileReleaseJavaWithJavac NO-SOURCE
> Task :opencine:media3:mergeReleaseGeneratedProguardFiles
> Task :opencine:media3:exportReleaseConsumerProguardFiles
> Task :opencine:media3:bundleLibCompileToJarRelease
> Task :opencine:appkit-sentry:compileReleaseJavaWithJavac NO-SOURCE
> Task :opencine:appkit-sentry:mergeReleaseGeneratedProguardFiles
> Task :opencine:appkit-sentry:exportReleaseConsumerProguardFiles
> Task :opencine:media3:bundleLibRuntimeToJarRelease
> Task :opencine:appkit-sentry:bundleLibRuntimeToJarRelease
> Task :opencine:appkit-sentry:bundleLibCompileToJarRelease
> Task :opencine:appkit-sentry:compressReleaseJavaRes
> Task :opencine:media3:compressReleaseJavaRes
> Task :opencine:appkit-sentry:createFullJarRelease
> Task :opencine:media3:generateReleaseLintModel
> Task :opencine:appkit-sentry:generateReleaseLintModel
> Task :opencine:media3:createFullJarRelease
> Task :opencine:media3:extractReleaseAnnotations
> Task :opencine:media3:mergeReleaseConsumerProguardFiles
> Task :opencine:camera-controls:extractReleaseAnnotations
> Task :opencine:media3:mergeReleaseJavaResource
> Task :opencine:appkit-sentry:extractReleaseAnnotations
> Task :opencine:appkit-sentry:mergeReleaseConsumerProguardFiles
> Task :opencine:media3:syncReleaseLibJars
> Task :opencine:appkit-sentry:mergeReleaseJavaResource
> Task :opencine:media3:bundleReleaseLocalLintAar
> Task :opencine:appkit-sentry:syncReleaseLibJars
> Task :opencine:appkit:mergeReleaseConsumerProguardFiles
> Task :opencine:appkit-sentry:bundleReleaseLocalLintAar
> Task :opencine:appkit:mergeReleaseJavaResource
> Task :opencine:appkit:syncReleaseLibJars
> Task :opencine:appkit:bundleReleaseLocalLintAar
> Task :opencine:appkit-sentry:lintVitalAnalyzeRelease

> Task :app:stageSwiftCore
[25/27] Compiling OpenCineDJI BleAdvert.swift
[26/29] Compiling OpenPocketViewCore ConnectionPhase.swift

> Task :opencine:media3:lintVitalAnalyzeRelease
> Task :opencine:appkit:generateReleaseLintVitalModel
> Task :opencine:appkit-sentry:generateReleaseLintVitalModel
> Task :opencine:media3:generateReleaseLintVitalModel

> Task :app:stageSwiftCore
[27/29] Compiling OpenCineDJIAndroid DjiNativeJNI.swift
[28/30] Compiling OpenPocketCineAndroidFacade AndroidSessionWire.swift
[28/30] Write Objects.LinkFileList
[29/30] Linking libOpenPocketCineAndroid.so
Build of product 'OpenPocketCineAndroid' complete! (202.34s)

> Task :opencine:camera-controls:compileReleaseKotlin

> Task :app:stageSwiftCore
Staged 17 native libraries for arm64-v8a → /home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/build/generated/swiftCore/jniLibs/arm64-v8a

> Task :app:preBuild
> Task :app:prePerfBuild
> Task :app:generatePerfBuildConfig
> Task :app:generatePerfResources
> Task :app:packagePerfResources
> Task :app:checkPerfDuplicateClasses
> Task :app:mergePerfJniLibFolders
> Task :app:processPerfNavigationResources
> Task :opencine:appkit:lintVitalAnalyzeRelease
> Task :app:javaPreCompilePerf
> Task :app:mergePerfArtProfile
> Task :app:mapPerfSourceSetPaths
> Task :app:checkPerfAarMetadata
> Task :app:parsePerfLocalResources
> Task :app:compilePerfNavigationResources
> Task :app:createPerfCompatibleScreenManifests
> Task :app:extractDeepLinksPerf
> Task :app:generatePerfRFile
> Task :app:extractProguardFiles
> Task :app:mergePerfStartupProfile
> Task :app:mergePerfNativeLibs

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
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/camera-controls/src/main/kotlin/com/opencapture/opencine/cameracontrols/MonitorOperatorSettingsConfiguration.kt:482:22 'class MonitorOperatorBorrowedDisplay : Any' is deprecated. Compose an explicit typed display source when migrating the shared settings.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/camera-controls/src/main/kotlin/com/opencapture/opencine/cameracontrols/MonitorOperatorSettingsConfiguration.kt:794:5 'fun BasicTextField(value: String, onValueChange: (String) -> Unit, modifier: Modifier = ..., enabled: Boolean = ..., readOnly: Boolean = ..., textStyle: TextStyle = ..., keyboardOptions: KeyboardOptions = ..., keyboardActions: KeyboardActions = ..., singleLine: Boolean = ..., maxLines: Int = ..., minLines: Int = ..., visualTransformation: VisualTransformation = ..., onTextLayout: (TextLayoutResult) -> Unit = ..., interactionSource: MutableInteractionSource? = ..., cursorBrush: Brush = ..., decorationBox: ComposableFunction1<ComposableFunction0<Unit>, Unit> = ...): Unit' is deprecated. Use the BasicTextField(state: TextFieldState, ...) overload instead. To migrate: create a TextFieldState via rememberTextFieldState(initialText) in composition or TextFieldState(initialText) in a state holder; read text from state.text and update it programmatically via state.edit { ... } or state.setTextAndPlaceCursorAtEnd(text); observe text changes for side effects via snapshotFlow { state.text }.collect { ... }; and replace onValueChange input filtering with InputTransformation, visualTransformation with OutputTransformation (or BasicSecureTextField for passwords), singleLine/maxLines/minLines with TextFieldLineLimits, decorationBox with TextFieldDecorator, and keyboardActions with KeyboardActionHandler. See https://developer.android.com/develop/ui/compose/text/migrate-state-based for full migration guidance.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/camera-controls/src/main/kotlin/com/opencapture/opencine/cameracontrols/MonitorOperatorSettingsConfiguration.kt:798:32 'constructor(mask: Char = ...): PasswordVisualTransformation' is deprecated. The TextField flavors that use VisualTransformation are deprecated. Please refer to BasicSecureTextField and other SecureTextField composables for password inputs.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/camera-controls/src/main/kotlin/com/opencapture/opencine/cameracontrols/MonitorOperatorWatcherScreen.kt:101:48 'constructor(mask: Char = ...): PasswordVisualTransformation' is deprecated. The TextField flavors that use VisualTransformation are deprecated. Please refer to BasicSecureTextField and other SecureTextField composables for password inputs.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/camera-controls/src/main/kotlin/com/opencapture/opencine/cameracontrols/MonitorTeleprompterScreen.kt:208:5 'fun BasicTextField(value: String, onValueChange: (String) -> Unit, modifier: Modifier = ..., enabled: Boolean = ..., readOnly: Boolean = ..., textStyle: TextStyle = ..., keyboardOptions: KeyboardOptions = ..., keyboardActions: KeyboardActions = ..., singleLine: Boolean = ..., maxLines: Int = ..., minLines: Int = ..., visualTransformation: VisualTransformation = ..., onTextLayout: (TextLayoutResult) -> Unit = ..., interactionSource: MutableInteractionSource? = ..., cursorBrush: Brush = ..., decorationBox: ComposableFunction1<ComposableFunction0<Unit>, Unit> = ...): Unit' is deprecated. Use the BasicTextField(state: TextFieldState, ...) overload instead. To migrate: create a TextFieldState via rememberTextFieldState(initialText) in composition or TextFieldState(initialText) in a state holder; read text from state.text and update it programmatically via state.edit { ... } or state.setTextAndPlaceCursorAtEnd(text); observe text changes for side effects via snapshotFlow { state.text }.collect { ... }; and replace onValueChange input filtering with InputTransformation, visualTransformation with OutputTransformation (or BasicSecureTextField for passwords), singleLine/maxLines/minLines with TextFieldLineLimits, decorationBox with TextFieldDecorator, and keyboardActions with KeyboardActionHandler. See https://developer.android.com/develop/ui/compose/text/migrate-state-based for full migration guidance.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/camera-controls/src/main/kotlin/com/opencapture/opencine/cameracontrols/MonitorTeleprompterScreen.kt:279:67 'fun rememberModalBottomSheetState(skipPartiallyExpanded: Boolean = ..., confirmValueChange: (SheetValue) -> Boolean = ...): SheetState' is deprecated. Use rememberBottomSheetState with Hidden initial value.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/camera-controls/src/main/kotlin/com/opencapture/opencine/cameracontrols/WatcherBrowse.kt:88:44 'constructor(mask: Char = ...): PasswordVisualTransformation' is deprecated. The TextField flavors that use VisualTransformation are deprecated. Please refer to BasicSecureTextField and other SecureTextField composables for password inputs.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/camera-controls/src/main/kotlin/com/opencapture/opencine/cameracontrols/gyro/GyroDriftSheet.kt:41:22 'fun rememberModalBottomSheetState(skipPartiallyExpanded: Boolean = ..., confirmValueChange: (SheetValue) -> Boolean = ...): SheetState' is deprecated. Use rememberBottomSheetState with Hidden initial value.

> Task :app:processPerfMainManifest
> Task :opencine:camera-controls:compileReleaseJavaWithJavac NO-SOURCE
> Task :app:processPerfManifest
> Task :opencine:camera-controls:bundleLibCompileToJarRelease
> Task :app:stripPerfDebugSymbols
> Task :app:processPerfManifestForPackage
> Task :app:extractPerfVersionControlInfo
> Task :app:mergePerfAssets
> Task :app:compressPerfAssets
> Task :app:collectPerfDependencies
> Task :app:sdkPerfDependencyData
> Task :app:writePerfAppMetadata
> Task :app:writePerfSigningConfigVersions
> Task :opencine:camera-controls:mergeReleaseGeneratedProguardFiles
> Task :opencine:camera-controls:exportReleaseConsumerProguardFiles
> Task :app:mergePerfResources
> Task :opencine:camera-controls:bundleLibRuntimeToJarRelease
> Task :app:extractPerfNativeSymbolTables
> Task :opencine:camera-controls:compressReleaseJavaRes
> Task :opencine:camera-controls:generateReleaseLintModel
> Task :app:validateSigningPerf
> Task :opencine:camera-controls:createFullJarRelease
> Task :opencine:appkit-native:extractReleaseAnnotations
> Task :opencine:camera-controls:mergeReleaseConsumerProguardFiles
> Task :opencine:camera-controls:mergeReleaseJavaResource

> Task :opencine:appkit-native:compileReleaseKotlin
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/appkit-native/src/main/kotlin/com/opencapture/opencine/appkitnative/LiveStreamCoordinator.kt:332:25 'when' is exhaustive so 'else' is redundant here.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenCine/Android/appkit-native/src/main/kotlin/com/opencapture/opencine/appkitnative/MonitorLiveFeedHost.kt:378:59 Unnecessary safe call on a receiver of non-null type 'NativeVulkanFeedSession'.

> Task :opencine:camera-controls:syncReleaseLibJars
> Task :opencine:camera-controls:bundleReleaseLocalLintAar
> Task :opencine:appkit-native:compileReleaseJavaWithJavac NO-SOURCE
> Task :opencine:appkit-native:mergeReleaseGeneratedProguardFiles
> Task :opencine:appkit-native:exportReleaseConsumerProguardFiles
> Task :opencine:appkit-native:bundleLibCompileToJarRelease
> Task :opencine:appkit-native:bundleLibRuntimeToJarRelease
> Task :opencine:appkit-native:compressReleaseJavaRes
> Task :opencine:appkit-native:generateReleaseLintModel
> Task :opencine:appkit-native:createFullJarRelease
> Task :opencine:appkit-native:mergeReleaseConsumerProguardFiles
> Task :opencine:appkit-native:mergeReleaseJavaResource
> Task :opencine:appkit-native:syncReleaseLibJars
> Task :opencine:appkit-native:bundleReleaseLocalLintAar
> Task :app:processPerfResources
> Task :opencine:appkit-native:lintVitalAnalyzeRelease
> Task :opencine:appkit-native:generateReleaseLintVitalModel
> Task :opencine:camera-controls:generateReleaseLintVitalModel
> Task :app:mergePerfNativeDebugMetadata

> Task :app:compilePerfKotlin
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/AppModel.kt:760:60 Elvis operator (?:) always returns the left operand of non-nullable type 'String'.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/GlassChrome.kt:34:9 Unused return value of 'runCatching'.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/LiveViewScreen.kt:107:52 Expression is unused.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/LiveViewScreen.kt:108:50 Expression is unused.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/media/MediaLibraryScreen.kt:34:65 Expression is unused.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/media/MediaPlaybackScreens.kt:178:85 Expression is unused.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/media/MediaPlaybackScreens.kt:263:75 Redundant call of conversion method.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/media/MediaTransfer.kt:71:42 Elvis operator (?:) always returns the left operand of non-nullable type 'ResponseBody'.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/media/PocketMediaLibraryCodec.kt:66:17 'when' is exhaustive so 'else' is redundant here.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/rcbridge/RcPlusHidReader.kt:133:9 Unused return value of 'runCatching'.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/rcbridge/RcProtocolClient.kt:60:68 Unnecessary safe call on a receiver of non-null type 'Class<*>'.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/rcbridge/RcProtocolService.kt:92:17 'fun <T : Parcelable!> getParcelableExtra(p0: String!): T?' is deprecated. Deprecated in Java.
w: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/kotlin/com/opencapture/openpocketcine/session/LiveFaceDetector.kt:79:43 Unused return value of 'runCatching'.

> Task :app:compressPerfJavaRes
> Task :app:mergePerfJavaResource
> Task :opencine:camera-controls:lintVitalAnalyzeRelease
> Task :app:compilePerfJavaWithJavac
> Task :app:mergePerfGeneratedProguardFiles
> Task :app:generatePerfLintVitalReportModel
> Task :app:expandPerfArtProfileWildcards
> Task :app:producePerfComposeMapping
> Task :app:reportPerfComposeMappingErrors
> Task :app:lintVitalAnalyzePerf

> Task :app:lintVitalReportPerf
Lint found 530 errors

84 errors/warnings were listed in the baseline file (/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/lint-baseline.xml) but not found in the project; perhaps they have been fixed?

Note: The baseline was created using a different target/variant than it was checked against.
Creation variant: lint
Current variant: lintVitalRelease
Lint found 530 errors. First failure:
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:7: Error: "appkit_announcing_over_bluetooth" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_announcing_over_bluetooth">正在通过蓝牙播报</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~


> Task :app:lintVitalPerf FAILED
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:7: Error: "appkit_announcing_over_bluetooth" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_announcing_over_bluetooth">正在通过蓝牙播报</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:8: Error: "appkit_pair_a_new_camera_to_start" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_pair_a_new_camera_to_start">配对一台新相机以开始监看。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:9: Error: "appkit_open_multiview" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_open_multiview">打开多画面</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:10: Error: "appkit_media_library" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_media_library">媒体库</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:11: Error: "appkit_settings" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_settings">设置</string>
            ~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:12: Error: "appkit_pair_a_new_camera" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_pair_a_new_camera">配对新相机</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:13: Error: "appkit_rename_camera" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_rename_camera">重命名相机</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:14: Error: "appkit_give_this_camera_a_name_you" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_give_this_camera_a_name_you">给这台相机起一个你容易辨认的名字。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:15: Error: "appkit_name" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_name">名称</string>
            ~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:16: Error: "appkit_save" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_save">保存</string>
            ~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:17: Error: "appkit_cancel" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_cancel">取消</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:18: Error: "appkit_rename_setup" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_rename_setup">重命名连接配置</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:19: Error: "appkit_name_this_connection_setup_leave_it" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_name_this_connection_setup_leave_it">为这个连接配置命名。留空则使用默认名称。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:20: Error: "appkit_remove_camera" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_remove_camera">移除相机？</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:21: Error: "appkit_this_removes_x_from_this_phone" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_this_removes_x_from_this_phone">将从本机移除 %1$s。之后可重新配对。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:22: Error: "appkit_remove" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_remove">移除</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:23: Error: "appkit_rename" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_rename">重命名</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:24: Error: "appkit_stop_recording" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_stop_recording">停止录制？</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:25: Error: "appkit_start_recording" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_start_recording">开始录制？</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:26: Error: "appkit_stop" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_stop">停止</string>
            ~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:27: Error: "appkit_start" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_start">开始</string>
            ~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:28: Error: "appkit_editing_x" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_editing_x">正在编辑 %1$s</string>
            ~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:29: Error: "appkit_tap_an_eye_to_show_or" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_tap_an_eye_to_show_or">点按眼睛图标可显示或隐藏</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:30: Error: "appkit_done" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_done">完成</string>
            ~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:31: Error: "appkit_drag_to_set" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_drag_to_set">拖动设置</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:32: Error: "appkit_camera" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_camera">相机</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:33: Error: "appkit_not_set" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_not_set">未设置</string>
            ~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:34: Error: "appkit_multiview" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_multiview">多画面</string>
            ~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:35: Error: "appkit_ok" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_ok">确定</string>
            ~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:36: Error: "appkit_close_anyway" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_close_anyway">仍要关闭</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:37: Error: "appkit_exit_multiview" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_exit_multiview">退出多画面</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:38: Error: "appkit_guides" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_guides">辅助线</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:39: Error: "appkit_layout" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_layout">布局</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:40: Error: "appkit_multiview_tools" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_multiview_tools">多画面工具</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:41: Error: "appkit_disp" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_disp">DISP</string>
            ~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:42: Error: "appkit_add_camera" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_add_camera">添加相机</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:43: Error: "appkit_tc_x" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_tc_x">时间码 %1$s</string>
            ~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:44: Error: "appkit_looking_for_nearby_cameras" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_looking_for_nearby_cameras">正在查找附近的相机…</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:45: Error: "appkit_timecode_jam" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_timecode_jam">时间码对时</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:46: Error: "appkit_mode" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_mode">模式</string>
            ~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:47: Error: "appkit_rec_run_counts_only_while_recording" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_rec_run_counts_only_while_recording">Rec Run 仅在录制时计数；Free Run 持续计数。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:48: Error: "appkit_set" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_set">设置</string>
            ~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:49: Error: "appkit_cameras" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_cameras">相机</string>
            ~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:50: Error: "appkit_each_camera_counts_from_the_start" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_each_camera_counts_from_the_start">各相机按写入的起始时间计数，最多相差几帧；正在录制或关闭 Rec TC 的相机会被跳过。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:51: Error: "appkit_swift_core" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_swift_core">Swift 核心</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:52: Error: "appkit_swift_core_isn_t_loaded_build" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_swift_core_isn_t_loaded_build">Swift 核心未加载。请在 arm64 设备上用 `just android-core` 构建。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:53: Error: "appkit_bluetooth" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_bluetooth">蓝牙</string>
            ~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:54: Error: "appkit_turn_on" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_turn_on">开启</string>
            ~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:55: Error: "appkit_open_settings" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_open_settings">打开设置</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:56: Error: "appkit_allow" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_allow">允许</string>
            ~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:57: Error: "appkit_location" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_location">位置</string>
            ~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:58: Error: "appkit_android_10_and_11_only_find" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_android_10_and_11_only_find">Android 10 和 11 需在位置信息开启时才能发现蓝牙相机。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:59: Error: "appkit_still_looking" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_still_looking">仍在查找</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:60: Error: "appkit_before_you_pair" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_before_you_pair">配对前</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:61: Error: "appkit_choose_the_network" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_choose_the_network">选择网络</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:62: Error: "appkit_this_phone_is_on" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_this_phone_is_on">本机当前网络</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:63: Error: "appkit_connected_password_saved" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_connected_password_saved">已连接 · 密码已保存</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:64: Error: "appkit_connected" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_connected">已连接</string>
            ~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:65: Error: "appkit_saved_on_this_phone" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_saved_on_this_phone">已保存至本机</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:66: Error: "appkit_password_saved" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_password_saved">密码已保存</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:67: Error: "appkit_nearby" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_nearby">附近</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:68: Error: "appkit_scan_again" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_scan_again">重新扫描</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:69: Error: "appkit_network" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_network">网络</string>
            ~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:70: Error: "appkit_this_phone_s_current_network" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_this_phone_s_current_network">本机当前网络</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:71: Error: "appkit_this_phone_joins_it_too" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_this_phone_joins_it_too">本机也加入该网络</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:72: Error: "appkit_before_you_connect" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_before_you_connect">连接前</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:73: Error: "appkit_wpa2_or_wpa2_wpa3_mixed" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_wpa2_or_wpa2_wpa3_mixed">WPA2 或 WPA2/WPA3 混合</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:74: Error: "appkit_wpa3_only_networks_can_refuse_some" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_wpa3_only_networks_can_refuse_some">仅 WPA3 的网络可能拒绝部分相机。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:75: Error: "appkit_devices_can_see_each_other" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_devices_can_see_each_other">设备需能互相发现</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:76: Error: "appkit_guest_networks_with_client_isolation_block" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_guest_networks_with_client_isolation_block">开启客户端隔离的访客网络会阻断画面。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:77: Error: "appkit_camera_within_range" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_camera_within_range">相机在信号范围内</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:78: Error: "appkit_the_camera_leaves_its_own_wi" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_the_camera_leaves_its_own_wi">相机会断开自身 Wi-Fi 并加入此网络。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:79: Error: "appkit_password" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_password">密码</string>
            ~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:80: Error: "appkit_saved_on_this_phone_multiview_can" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_saved_on_this_phone_multiview_can">已保存至本机，多画面可复用。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:81: Error: "appkit_hotspot_is_on" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_hotspot_is_on">热点已开启</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:82: Error: "appkit_hotspot_not_detected_yet_it_can" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_hotspot_not_detected_yet_it_can">尚未检测到热点，相机加入后可能出现。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:83: Error: "appkit_in_settings_hotspot" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_in_settings_hotspot">设置 › 热点</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:84: Error: "appkit_turn_on_hotspot" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_turn_on_hotspot">开启热点</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:85: Error: "appkit_lets_the_camera_join_this_phone" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_lets_the_camera_join_this_phone">让相机加入本机。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:86: Error: "appkit_use_the_2_4_ghz_band" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_use_the_2_4_ghz_band">使用 2.4 GHz 频段</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:87: Error: "appkit_every_x_camera_supports_2_4" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_every_x_camera_supports_2_4">所有 %1$s 相机均支持 2.4 GHz。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:88: Error: "appkit_hotspot_name" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_hotspot_name">热点名称</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:89: Error: "appkit_hotspot_name_2" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_hotspot_name_2">热点名称</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:90: Error: "appkit_the_camera_is_looking_for_this" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_the_camera_is_looking_for_this">相机正在查找本机热点…</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:91: Error: "appkit_the_network_name_shown_in_settings" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_the_network_name_shown_in_settings">设置 › 热点中显示的网络名称。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:92: Error: "appkit_hotspot_password" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_hotspot_password">热点密码</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:93: Error: "appkit_android_keeps_it_private_copy_it" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_android_keeps_it_private_copy_it">Android 对其保密：请到设置 › 热点中复制一次，此处会记住。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:94: Error: "appkit_this_phone_s_hotspot" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_this_phone_s_hotspot">本机热点</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:95: Error: "appkit_finishing_camera_scan" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_finishing_camera_scan">正在完成相机扫描…</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:96: Error: "appkit_connecting" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_connecting">正在连接…</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:97: Error: "appkit_other_network" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_other_network">其他网络…</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:98: Error: "appkit_connect_over_wi_fi" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_connect_over_wi_fi">通过 Wi-Fi 连接</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:99: Error: "appkit_connect_over_hotspot" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_connect_over_hotspot">通过热点连接</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:100: Error: "appkit_cameras_are_using_this_network_remove" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_cameras_are_using_this_network_remove">有相机正在使用此网络，更换前请先移除。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:101: Error: "appkit_other_network_2" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_other_network_2">其他网络</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:102: Error: "appkit_network_name" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_network_name">网络名称</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:103: Error: "appkit_next" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_next">下一步</string>
            ~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:104: Error: "appkit_password_2" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_password_2">密码</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:105: Error: "appkit_report_unavailable" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_report_unavailable">报告不可用</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:106: Error: "appkit_this_build_cannot_send_a_report" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_this_build_cannot_send_a_report">此版本无法发送报告。请在配对菜单中选择“分享诊断”，或在“系统”中选择“诊断选项”保存诊断报告。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:107: Error: "appkit_report_a_problem" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_report_a_problem">反馈问题</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:108: Error: "appkit_tell_us_what_happened_technical_details" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_tell_us_what_happened_technical_details">描述发生的问题。默认不附带技术细节，最多可附三张照片。发送不会开启自动报告。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:109: Error: "appkit_discard_the_queued_report_before_sending" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_discard_the_queued_report_before_sending">发送新报告前请先丢弃排队中的报告。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:110: Error: "appkit_what_happened" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_what_happened">发生了什么？</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:111: Error: "appkit_reply_email_optional" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_reply_email_optional">回复邮箱（选填）</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:112: Error: "appkit_include_technical_details" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_include_technical_details">包含技术细节</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:113: Error: "appkit_off_by_default_review_the_preview" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_off_by_default_review_the_preview">默认关闭。发送前请预览。含应用与设备版本、连接事件与错误信息，不含素材画面。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:114: Error: "appkit_technical_details_preview" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_technical_details_preview">技术细节预览</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:115: Error: "appkit_photos_or_screenshots_optional" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_photos_or_screenshots_optional">照片或截图（选填）</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:116: Error: "appkit_choose_up_to_3_images_you" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_choose_up_to_3_images_you">最多选择 3 张你有权分享的图片，会去除位置元数据，不会自动截取，图片仅随本次报告发送。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:117: Error: "appkit_add_photos_or_screenshots" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_add_photos_or_screenshots">添加照片或截图</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:118: Error: "appkit_preparing_images" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_preparing_images">正在准备图片…</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:119: Error: "appkit_selected_photo_x" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_selected_photo_x">已选照片 %1$s</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:120: Error: "appkit_opencapture_receives_this_through_sentry_sending" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_opencapture_receives_this_through_sentry_sending">OpenCapture 通过 Sentry 接收。发送不会开启自动报告。仅分享你有权发送的图片，勿包含密码或其他敏感信息。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:121: Error: "appkit_reporting_privacy" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_reporting_privacy">报告隐私</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:122: Error: "appkit_send_report" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_send_report">发送报告</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:123: Error: "appkit_discard" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_discard">丢弃</string>
            ~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:124: Error: "appkit_help_improve_x" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_help_improve_x">帮助改进 %1$s</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:125: Error: "appkit_optional_crash_error_and_feed_dropout" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_optional_crash_error_and_feed_dropout">可选的崩溃、错误与画面中断报告仅用于提升应用稳定性与可靠性，通过 Sentry 发送至 OpenCapture。自动报告不含任何图片，不含素材画面、截图或 GPS 位置。可在“系统”中更改。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:126: Error: "appkit_reporting_privacy_2" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_reporting_privacy_2">报告隐私</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:127: Error: "appkit_enable_automatic_reports" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_enable_automatic_reports">开启自动报告</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:128: Error: "appkit_not_now" is translated here but not found in default locale [ExtraTranslation]
    <string name="appkit_not_now">暂不</string>
            ~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:131: Error: "controls_higher_sensitivity_catches_finer_edges_but" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_higher_sensitivity_catches_finer_edges_but">灵敏度越高越能捕捉细微边缘，但在细节丰富的画面上可能出现噪点。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:132: Error: "controls_choose_the_edge_color_that_stays" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_choose_the_edge_color_that_stays">选择在你的常用画面上仍清晰可辨的边缘颜色。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:133: Error: "controls_shows_the_picture_in_black_and" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_shows_the_picture_in_black_and">开启峰值时以黑白画面显示，使边缘更突出；LUT 保持选中。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:134: Error: "controls_show_a_compact_color_key_over" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_show_a_compact_color_key_over">伪色开启时，在监看画面上显示紧凑的色标。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:135: Error: "controls_switch_between_native_0_255_encoded" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_switch_between_native_0_255_encoded">在原生 0-255 编码码值与 0-100 监看 IRE 刻度之间切换。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:136: Error: "controls_high_zebra_warns_when_bright_detail" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_high_zebra_warns_when_bright_detail">高亮斑马纹用于在经过当前 log 曲线补偿后，亮部接近裁切时发出警告。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:137: Error: "controls_midtone_zebra_gives_a_curve_compensated" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_midtone_zebra_gives_a_curve_compensated">中间调斑马纹为人脸或主体曝光提供经曲线补偿的参考带。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:138: Error: "controls_encoded_code_percentage_source_calibration_unavailable" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_encoded_code_percentage_source_calibration_unavailable">编码码值百分比。源设备校准不可用。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:139: Error: "controls_stops_of_crush_clip_tolerance_before" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_stops_of_crush_clip_tolerance_before">通道指示亮起前的暗部裁切/高光裁切容差（档）。与直方图红绿灯共用。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:140: Error: "controls_af_s_focuses_once_af_c" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_af_s_focuses_once_af_c">AF-S 单次对焦；AF-C 持续追踪对焦；其余模式使用相机支持的追踪模式。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:141: Error: "controls_shift_toward_blue" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_shift_toward_blue">向蓝色偏移</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:142: Error: "controls_shift_toward_green" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_shift_toward_green">向绿色偏移</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:143: Error: "controls_shift_toward_magenta" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_shift_toward_magenta">向品红偏移</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:144: Error: "controls_shift_toward_amber" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_shift_toward_amber">向琥珀色偏移</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:145: Error: "controls_reset" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_reset">重置</string>
            ~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:146: Error: "controls_unlock_monitor_controls" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_unlock_monitor_controls">解锁监看控件</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:147: Error: "controls_lock_monitor_controls" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_lock_monitor_controls">锁定监看控件</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:148: Error: "controls_shooting_mode" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_shooting_mode">拍摄模式</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:149: Error: "controls_capture_mode" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_capture_mode">拍摄模式</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:150: Error: "controls_stop_recording_to_change_mode" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_stop_recording_to_change_mode">停止录制后才能切换模式。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:151: Error: "controls_drag_to_set" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_drag_to_set">拖动设置</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:152: Error: "controls_audio_controls_unavailable" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_audio_controls_unavailable">音频控制不可用</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:153: Error: "controls_gimbal" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_gimbal">云台</string>
            ~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:154: Error: "controls_motion_control" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_motion_control">运动控制</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:155: Error: "controls_x_experimental" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_x_experimental">%1$s · 实验性功能</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:156: Error: "controls_motion_control_caps" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_motion_control_caps">运动控制</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:157: Error: "controls_minimize" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_minimize">最小化</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:158: Error: "controls_loop" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_loop">循环</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:159: Error: "controls_repeat_back_and_forth_until_stop" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_repeat_back_and_forth_until_stop">来回重复直到停止。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:160: Error: "controls_clear" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_clear">清除</string>
            ~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:161: Error: "controls_restart" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_restart">重新开始</string>
            ~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:162: Error: "controls_resume" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_resume">继续</string>
            ~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:163: Error: "controls_pause" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_pause">暂停</string>
            ~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:164: Error: "controls_stop" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_stop">停止</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:165: Error: "controls_reset_caps" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_reset_caps">重置</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:166: Error: "controls_set" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_set">设置</string>
            ~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:167: Error: "controls_clear_x" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_clear_x">清除 %1$s</string>
            ~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:168: Error: "controls_a_b" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_a_b">A → B</string>
            ~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:169: Error: "controls_b_c" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_b_c">B → C</string>
            ~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:170: Error: "controls_resume_caps" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_resume_caps">继续</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:171: Error: "controls_pause_caps" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_pause_caps">暂停</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:172: Error: "controls_stop_caps" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_stop_caps">停止</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:173: Error: "controls_expand_motion_control" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_expand_motion_control">展开运动控制</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:174: Error: "controls_lut" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_lut">LUT</string>
            ~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:175: Error: "controls_done" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_done">完成</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:176: Error: "controls_couldn_t_delete_lut" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_couldn_t_delete_lut">无法删除 LUT</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:177: Error: "controls_the_lut_could_not_be_deleted" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_the_lut_could_not_be_deleted">该 LUT 无法删除。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:178: Error: "controls_ok" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_ok">确定</string>
            ~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:179: Error: "controls_clear_x_2" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_clear_x_2">清除 %1$s？</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:180: Error: "controls_this_removes_the_stored_lut_from" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_this_removes_the_stored_lut_from">将从此设备移除已保存的 LUT，此操作不可撤销。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:181: Error: "controls_clear_lut" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_clear_lut">清除 LUT</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:182: Error: "controls_cancel" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_cancel">取消</string>
            ~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:183: Error: "controls_import_cube" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_import_cube">导入 .cube</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:184: Error: "controls_exposure" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_exposure">曝光</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:185: Error: "controls_ev" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_ev">" EV"</string>
            ~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:186: Error: "controls_split_comparison" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_split_comparison">分屏对比</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:187: Error: "controls_split" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_split">分屏</string>
            ~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:188: Error: "controls_left_right" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_left_right">左 / 右</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:189: Error: "controls_top_bottom" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_top_bottom">上 / 下</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:190: Error: "controls_show_x_media" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_show_x_media">显示 %1$s 媒体</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:191: Error: "controls_caching_x_x" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_caching_x_x">正在缓存 %1$s %2$s</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:192: Error: "controls_retry" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_retry">重试</string>
            ~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:193: Error: "controls_listing_clips_on_camera" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_listing_clips_on_camera">正在列出相机中的片段…</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:194: Error: "controls_querying_card_storage" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_querying_card_storage">正在查询存储卡存储…</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:195: Error: "controls_x_clip_x_found_so_far" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_x_clip_x_found_so_far">目前已找到 %1$s 个片段%2$s</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:196: Error: "controls_filters" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_filters">筛选</string>
            ~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:197: Error: "controls_clear_all" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_clear_all">全部清除</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:198: Error: "controls_filter" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_filter">筛选</string>
            ~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:199: Error: "controls_back" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_back">返回</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:200: Error: "controls_media" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_media">媒体</string>
            ~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:201: Error: "controls_focus_pull" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_focus_pull">跟焦</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:202: Error: "controls_edit" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_edit">编辑</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:203: Error: "controls_next" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_next">下一步</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:204: Error: "controls_run" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_run">运行</string>
            ~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:205: Error: "controls_add_points" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_add_points">添加点位</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:206: Error: "controls_no_marks_yet" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_no_marks_yet">尚无标记点。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:207: Error: "controls_new_hold" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_new_hold">新增保持点</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:208: Error: "controls_deleting_x_x" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_deleting_x_x">正在删除 %1$s %2$s…</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:209: Error: "controls_x_of_x" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_x_of_x">%1$s / %2$s</string>
            ~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:210: Error: "controls_keep_originals_downloaded_for_playback" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_keep_originals_downloaded_for_playback">保留已下载的原始文件以供回放。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:211: Error: "controls_originals_and_playback_proxies_downloaded_from" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_originals_and_playback_proxies_downloaded_from">从相机下载的原始文件与回放代理文件。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:212: Error: "controls_remove_downloaded_picture_files_while_keeping" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_remove_downloaded_picture_files_while_keeping">移除已下载的图片文件，同时保留片段列表。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:213: Error: "controls_checking" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_checking">正在检查…</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:214: Error: "controls_could_not_read_the_cache" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_could_not_read_the_cache">无法读取缓存。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:215: Error: "controls_could_not_clear_the_cache_try" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_could_not_clear_the_cache_try">无法清除缓存，请重试。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:216: Error: "controls_clear_cache" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_clear_cache">清除缓存？</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:217: Error: "controls_delete_x_item_x_from_the" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_delete_x_item_x_from_the">从相机删除 %1$s 个项目%2$s？</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:218: Error: "controls_delete" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_delete">删除</string>
            ~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:219: Error: "controls_new_x_project" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_new_x_project">新建 %1$s 项目</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:220: Error: "controls_creates_a_blank_project_in_your" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_creates_a_blank_project_in_your">在你的工作区中创建一个空白项目。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:221: Error: "controls_project_name" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_project_name">项目名称</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:222: Error: "controls_create" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_create">创建</string>
            ~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:223: Error: "controls_leave_camera_wi_fi" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_leave_camera_wi_fi">离开相机 Wi-Fi？</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:224: Error: "controls_we_ll_hop_to_home_wi" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_we_ll_hop_to_home_wi">将切换到家用 Wi-Fi 或移动网络，以便登录并选择项目。完成后相机将自动重连。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:225: Error: "controls_hop" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_hop">切换</string>
            ~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:226: Error: "controls_x_image_preview" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_x_image_preview">%1$s 图片预览</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:227: Error: "controls_return_to_multiview" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_return_to_multiview">返回多画面</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:228: Error: "controls_operator_setup" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_operator_setup">操作员设置</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:229: Error: "controls_display_mode_unavailable" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_display_mode_unavailable">显示模式不可用</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:230: Error: "controls_waiting_for_live_view" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_waiting_for_live_view">等待监看画面</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:231: Error: "controls_photo_preview_for_x" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_photo_preview_for_x">%1$s 照片预览</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:232: Error: "controls_preparing_image" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_preparing_image">正在准备图片…</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:233: Error: "controls_back_to_media" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_back_to_media">返回媒体</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:234: Error: "controls_hide_photo_info" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_hide_photo_info">隐藏照片信息</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:235: Error: "controls_show_photo_info" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_show_photo_info">显示照片信息</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:236: Error: "controls_delete_all" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_delete_all">全部删除</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:237: Error: "controls_delete_photo_from_the_camera_card" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_delete_photo_from_the_camera_card">从相机存储卡删除照片</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:238: Error: "controls_share_photo" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_share_photo">分享照片</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:239: Error: "controls_remove_from_favorites" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_remove_from_favorites">取消收藏</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:240: Error: "controls_add_to_favorites" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_add_to_favorites">加入收藏</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:241: Error: "controls_delete_this_photo_from_the_camera" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_delete_this_photo_from_the_camera">从相机删除这张照片？</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:242: Error: "controls_preview_of_x" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_preview_of_x">%1$s 预览</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:243: Error: "controls_no_shooting_data_in_this_file" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_no_shooting_data_in_this_file">此文件无拍摄参数数据</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:244: Error: "controls_media_unavailable" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_media_unavailable">媒体不可用</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:245: Error: "controls_this_media_is_no_longer_available" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_this_media_is_no_longer_available">该媒体已不可用。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:246: Error: "controls_close" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_close">关闭</string>
            ~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:247: Error: "controls_no_media_service_is_available_for" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_no_media_service_is_available_for">此相机无可用媒体服务。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:248: Error: "controls_view_assist" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_view_assist">监看辅助</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:249: Error: "controls_apply_this_monitor_tool_to_the" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_apply_this_monitor_tool_to_the">将该监看工具应用到所显示的画面。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:250: Error: "controls_show_the_native_monitor_in_hdr" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_show_the_native_monitor_in_hdr">显示屏支持时，以 HDR 显示原生监看画面。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:251: Error: "controls_picture" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_picture">画面</string>
            ~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:252: Error: "controls_processing" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_processing">处理</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:253: Error: "controls_link_speed" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_link_speed">链路速度</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:254: Error: "controls_card_read_speed" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_card_read_speed">存储卡读取速度</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:255: Error: "controls_test_link_speed" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_test_link_speed">测试链路速度</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:256: Error: "controls_testing" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_testing">正在测试…</string>
            ~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:257: Error: "controls_test" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_test">测试</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:258: Error: "controls_coming_soon" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_coming_soon">敬请期待…</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:259: Error: "controls_gyro_logging" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_gyro_logging">陀螺仪记录</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:260: Error: "controls_log_gyro_with_camera_recordings" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_log_gyro_with_camera_recordings">随相机录制同步记录陀螺仪</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:261: Error: "controls_mount_this_phone_firmly_to_the" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_mount_this_phone_firmly_to_the">将本机牢固固定到相机上，导出的日志可在 Gyroflow 中同步。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:262: Error: "controls_status" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_status">状态</string>
            ~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:263: Error: "controls_phone_mount" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_phone_mount">手机安装方向</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:264: Error: "controls_choose_the_phone_s_position_relative" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_choose_the_phone_s_position_relative">选择本机相对相机的位置。一个镜头内保持安装方向不变；旋转整套设备无需重新选择。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:265: Error: "controls_configure" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_configure">配置</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:266: Error: "controls_open" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_open">打开</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:267: Error: "controls_remote_shutter" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_remote_shutter">远程快门</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:268: Error: "controls_auto_rotate_feed" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_auto_rotate_feed">自动旋转画面</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:269: Error: "controls_gyro_logs" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_gyro_logs">陀螺仪日志</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:270: Error: "controls_saved_motion_logs" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_saved_motion_logs">已保存的运动日志</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:271: Error: "controls_share_a_log_with_the_matching" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_share_a_log_with_the_matching">与对应的相机视频一起分享日志，然后在 Gyroflow 中选择镜头与安装方向。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:272: Error: "controls_share_a_log_with_the_matching_2" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_share_a_log_with_the_matching_2">与对应的相机视频一起分享日志，然后在 Gyroflow 中选择镜头。每条新日志均包含已配置的手机安装方向。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:273: Error: "controls_show_the_camera_s_exposure_meter" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_show_the_camera_s_exposure_meter">在 DISP 1 中于画面左边缘显示相机曝光表。自动/手动模式直接采用相机读数，不更改曝光设置。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:274: Error: "controls_anamorphic_desqueeze" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_anamorphic_desqueeze">变形宽银幕解压</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:275: Error: "controls_enabled" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_enabled">已启用</string>
            ~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:276: Error: "controls_look" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_look">色彩风格</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:277: Error: "controls_choose_look" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_choose_look">选择色彩风格</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:278: Error: "controls_false_color" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_false_color">伪色</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:279: Error: "controls_scale" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_scale">刻度</string>
            ~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:280: Error: "controls_reference_key" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_reference_key">参考基准色</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:281: Error: "controls_reference_display" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_reference_display">参考监看屏</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:282: Error: "controls_peaking" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_peaking">峰值</string>
            ~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:283: Error: "controls_sensitivity" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_sensitivity">灵敏度</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:284: Error: "controls_color" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_color">颜色</string>
            ~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:285: Error: "controls_mono_background" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_mono_background">黑白背景</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:286: Error: "controls_zebra" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_zebra">斑马纹</string>
            ~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:287: Error: "controls_units" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_units">单位</string>
            ~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:288: Error: "controls_highlight" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_highlight">高光</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:289: Error: "controls_midtone" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_midtone">中间调</string>
            ~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:290: Error: "controls_midtone_marks" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_midtone_marks">中间调标记</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:291: Error: "controls_threshold" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_threshold">阈值</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:292: Error: "controls_colour" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_colour">颜色</string>
            ~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:293: Error: "controls_waveform" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_waveform">波形图</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:294: Error: "controls_mode" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_mode">模式</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:295: Error: "controls_brightness" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_brightness">亮度</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:296: Error: "controls_parade" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_parade">分量图</string>
            ~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:297: Error: "controls_histogram" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_histogram">直方图</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:298: Error: "controls_vectorscope" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_vectorscope">矢量图</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:299: Error: "controls_trace_zoom" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_trace_zoom">轨迹缩放</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:300: Error: "controls_traffic_lights" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_traffic_lights">红绿灯</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:301: Error: "controls_opacity" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_opacity">不透明度</string>
            ~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:302: Error: "controls_safe_border_clip" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_safe_border_clip">安全边界高光裁切</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:303: Error: "controls_safe_border_crush" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_safe_border_crush">安全边界暗部裁切</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:304: Error: "controls_middle_gray" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_middle_gray">中灰</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:305: Error: "controls_panel" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_panel">面板</string>
            ~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:306: Error: "controls_hdr_display" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_hdr_display">HDR 显示</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:307: Error: "controls_save_current_settings" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_save_current_settings">保存当前设置</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:308: Error: "controls_save" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_save">保存</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:309: Error: "controls_save_preset" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_save_preset">保存预设</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:310: Error: "controls_saves_the_camera_s_current_exposure" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_saves_the_camera_s_current_exposure">保存相机当前的曝光与白平衡。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:311: Error: "controls_delete_preset" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_delete_preset">删除预设？</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:312: Error: "controls_x_is_removed_from_this_phone" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_x_is_removed_from_this_phone">将从本机移除 %1$s，相机不受影响。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:313: Error: "controls_recall" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_recall">调取</string>
            ~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:314: Error: "controls_rename_preset" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_rename_preset">重命名预设</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:315: Error: "controls_saves_the_monitor_as_it_is" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_saves_the_monitor_as_it_is">按当前监看状态保存，相机不受影响。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:316: Error: "controls_save_over_preset" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_save_over_preset">覆盖保存到预设？</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:317: Error: "controls_x_takes_the_monitor_as_it" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_x_takes_the_monitor_as_it">%1$s 将采用当前监看状态。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:318: Error: "controls_join_the_same_camera_wi_fi" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_join_the_same_camera_wi_fi">先与分享端加入同一相机 Wi-Fi。在该手机上打开 操作员设置 → 分享 → 显示 Wi-Fi 码，用相机扫码加入网络后返回此处。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:319: Error: "controls_no_shared_feeds_on_this_network" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_no_shared_feeds_on_this_network">此网络上无共享画面。请确认两台设备已加入同一相机 Wi-Fi，且已开启“分享此画面”。如被询问，请允许本地网络访问。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:320: Error: "controls_watch_a_feed" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_watch_a_feed">观看一路画面</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:321: Error: "controls_already_joined_choose_the_shared_feed" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_already_joined_choose_the_shared_feed">已加入？在下方选择共享画面。仅在分享端手机上保持应用内的相机连接。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:322: Error: "controls_find_shared_feeds" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_find_shared_feeds">查找共享画面</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:323: Error: "controls_this_feed_needs_a_passcode" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_this_feed_needs_a_passcode">此画面需要通行码。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:324: Error: "controls_passcode" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_passcode">通行码</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:325: Error: "controls_join" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_join">加入</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:326: Error: "controls_reconnecting_x_of_x" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_reconnecting_x_of_x">正在重连… %1$s / %2$s</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:327: Error: "controls_joining" is translated here but not found in default locale [ExtraTranslation]
    <string name="controls_joining">正在加入…</string>
            ~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:330: Error: "monitor_settings_language" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_settings_language">语言</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:331: Error: "monitor_settings_language_system" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_settings_language_system">系统默认</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:332: Error: "monitor_view_assists" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_view_assists">监看辅助</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:333: Error: "monitor_ev" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_ev">EV</string>
            ~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:334: Error: "monitor_your_cameras" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_your_cameras">你的相机</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:335: Error: "monitor_no_cameras_saved_yet" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_no_cameras_saved_yet">尚未保存任何相机</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:336: Error: "monitor_cancel" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_cancel">取消</string>
            ~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:337: Error: "monitor_cancel_connecting_to_x" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_cancel_connecting_to_x">取消连接 %1$s</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:338: Error: "monitor_scanning" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_scanning">扫描中</string>
            ~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:339: Error: "monitor_rename_setup" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_rename_setup">重命名连接配置</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:340: Error: "monitor_forget_x_setup" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_forget_x_setup">忽略 %1$s 配置</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:341: Error: "monitor_add_setup" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_add_setup">添加配置</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:342: Error: "monitor_remove_from_favorites" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_remove_from_favorites">取消收藏</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:343: Error: "monitor_add_to_favorites" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_add_to_favorites">加入收藏</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:344: Error: "monitor_x_frames" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_x_frames">%1$s 帧</string>
            ~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:345: Error: "monitor_grid_view" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_grid_view">网格视图</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:346: Error: "monitor_list_view" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_list_view">列表视图</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:347: Error: "monitor_sort_clips" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_sort_clips">排序片段</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:348: Error: "monitor_filter" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_filter">筛选</string>
            ~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:349: Error: "monitor_temp" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_temp">临时</string>
            ~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:350: Error: "monitor_storage" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_storage">存储</string>
            ~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:351: Error: "monitor_camera" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_camera">相机</string>
            ~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:352: Error: "monitor_lens" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_lens">镜头</string>
            ~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:353: Error: "monitor_more" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_more">更多 ⌄</string>
            ~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:354: Error: "monitor_disp_2_clean" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_disp_2_clean">DISP 2 纯净</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:355: Error: "monitor_disp_1_live" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_disp_1_live">DISP 1 监看</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:356: Error: "monitor_disp" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_disp">DISP</string>
            ~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:357: Error: "monitor_false_color" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_false_color">伪色</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:358: Error: "monitor_recenter_focus" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_recenter_focus">重置对焦</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:359: Error: "monitor_orientation" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_orientation">方向</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:360: Error: "monitor_show_db_values" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_show_db_values">显示 dB 值</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:361: Error: "monitor_horizontal" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_horizontal">水平</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:362: Error: "monitor_vertical" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_vertical">垂直</string>
            ~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:363: Error: "monitor_thirds" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_thirds">三分法</string>
            ~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:364: Error: "monitor_phi_grid" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_phi_grid">黄金螺旋</string>
            ~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:365: Error: "monitor_diagonal" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_diagonal">对角线</string>
            ~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:366: Error: "monitor_frame_scale" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_frame_scale">画面缩放</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:367: Error: "monitor_mask_outside_frame" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_mask_outside_frame">遮挡画面外区域</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:368: Error: "monitor_mask_opacity" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_mask_opacity">遮挡不透明度</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:369: Error: "monitor_guide_opacity" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_guide_opacity">辅助线不透明度</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:370: Error: "monitor_custom_ratio" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_custom_ratio">自定义比例</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:371: Error: "monitor_x_size" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_x_size">%1$s 尺寸</string>
            ~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:372: Error: "monitor_ratio" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_ratio">比例</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:373: Error: "monitor_1_00_2_00_in_0" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_1_00_2_00_in_0">1.00×–2.00×，步长 0.01。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:374: Error: "monitor_direction" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_direction">方向</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:375: Error: "monitor_traffic_lights" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_traffic_lights">红绿灯</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:376: Error: "monitor_show" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_show">显示</string>
            ~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:377: Error: "monitor_crush_clip_compensation" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_crush_clip_compensation">暗部/高光裁切补偿</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:378: Error: "monitor_sensitivity" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_sensitivity">灵敏度</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:379: Error: "monitor_color" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_color">颜色</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:380: Error: "monitor_mono_background" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_mono_background">黑白背景</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:381: Error: "monitor_scale" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_scale">刻度</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:382: Error: "monitor_read" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_read">读取</string>
            ~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:383: Error: "monitor_reference_key" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_reference_key">参考基准色</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:384: Error: "monitor_reference_display" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_reference_display">参考监看屏</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:385: Error: "monitor_units" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_units">单位</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:386: Error: "monitor_highlight" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_highlight">高光</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:387: Error: "monitor_midtone" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_midtone">中间调</string>
            ~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:388: Error: "monitor_midtone_marks" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_midtone_marks">中间调标记</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:389: Error: "monitor_threshold" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_threshold">阈值</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:390: Error: "monitor_waiting_for_picture" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_waiting_for_picture">等待画面</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:391: Error: "monitor_privacy" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_privacy">隐私</string>
            ~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:392: Error: "monitor_terms" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_terms">条款</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:393: Error: "monitor_no_level_data" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_no_level_data">无电平数据</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:394: Error: "monitor_destination" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_destination">目标</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:395: Error: "monitor_coming_soon" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_coming_soon">敬请期待</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:396: Error: "monitor_share" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_share">分享</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:397: Error: "monitor_back" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_back">返回</string>
            ~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:398: Error: "monitor_options" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_options">选项</string>
            ~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:399: Error: "monitor_hop_to_internet" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_hop_to_internet">切换到网络</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:400: Error: "monitor_project" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_project">项目</string>
            ~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:401: Error: "monitor_loading_projects" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_loading_projects">正在加载项目…</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:402: Error: "monitor_retry" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_retry">重试</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:403: Error: "monitor_select_a_project" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_select_a_project">选择项目</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:404: Error: "monitor_no_projects" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_no_projects">无项目</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:405: Error: "monitor_create_new_project" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_create_new_project">新建项目</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:406: Error: "monitor_export" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_export">导出</string>
            ~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:407: Error: "monitor_filename" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_filename">文件名</string>
            ~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:408: Error: "monitor_file" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_file">文件</string>
            ~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:409: Error: "monitor_destination_x" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_destination_x">目标：%1$s</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:410: Error: "monitor_collapse" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_collapse">收起</string>
            ~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:411: Error: "monitor_nothing_in_this_tab_to_filter" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_nothing_in_this_tab_to_filter">此标签页下无可筛选内容。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:412: Error: "monitor_clear_all_filters" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_clear_all_filters">清除全部筛选</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:413: Error: "monitor_start_new_session" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_start_new_session">开始新会话</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:414: Error: "monitor_show_x_media" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_show_x_media">显示 %1$s 媒体</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:415: Error: "monitor_step_x_of_x" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_step_x_of_x">步骤 %1$s / %2$s</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:416: Error: "monitor_pair_a_camera" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_pair_a_camera">配对相机</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:417: Error: "monitor_target" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_target">目标</string>
            ~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:418: Error: "monitor_report_a_problem" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_report_a_problem">反馈问题</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:419: Error: "monitor_share_diagnostics" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_share_diagnostics">分享诊断</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:420: Error: "monitor_watch_a_feed" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_watch_a_feed">观看一路画面</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:421: Error: "monitor_preparing_playback" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_preparing_playback">正在准备回放…</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:422: Error: "monitor_mode" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_mode">模式</string>
            ~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:423: Error: "monitor_brightness" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_brightness">亮度</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:424: Error: "monitor_raise_trace_intensity_in_bright_light" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_raise_trace_intensity_in_bright_light">强光下提高轨迹强度。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:425: Error: "monitor_encoded_code_percentage_source_calibration_unavailable" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_encoded_code_percentage_source_calibration_unavailable">编码码值百分比。源设备校准不可用。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:426: Error: "monitor_guide_lines" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_guide_lines">辅助线</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:427: Error: "monitor_trace_zoom" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_trace_zoom">轨迹缩放</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:428: Error: "monitor_magnifies_only_the_chroma_trace_the" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_magnifies_only_the_chroma_trace_the">仅放大色度轨迹，刻度网格保持原始大小。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:429: Error: "monitor_raise_trace_intensity_when_the_chroma" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_raise_trace_intensity_when_the_chroma">色度轨迹难以辨认时提高轨迹强度。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:430: Error: "monitor_safe_clip" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_safe_clip">安全高光裁切</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:431: Error: "monitor_safe_crush" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_safe_crush">安全暗部裁切</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:432: Error: "monitor_middle_gray" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_middle_gray">中灰</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:433: Error: "monitor_opacity" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_opacity">不透明度</string>
            ~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:434: Error: "monitor_share_selected" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_share_selected">分享所选</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:435: Error: "monitor_delete_selected" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_delete_selected">删除所选</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:436: Error: "monitor_x_selected" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_x_selected">已选 %1$s</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:437: Error: "monitor_select_all" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_select_all">全选</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:438: Error: "monitor_all" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_all">全部</string>
            ~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:439: Error: "monitor_share_2" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_share_2">分享</string>
            ~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:440: Error: "monitor_camera_battery_x_percent" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_camera_battery_x_percent">相机电量 %1$s%</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:441: Error: "monitor_camera_battery_unavailable" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_camera_battery_unavailable">相机电量不可用</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:442: Error: "monitor_ramp" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_ramp">渐变曲线</string>
            ~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:443: Error: "monitor_preset_ramp_x" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_preset_ramp_x">预设渐变曲线  %1$s</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:444: Error: "monitor_sign_in" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_sign_in">登录</string>
            ~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:445: Error: "monitor_log_out" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_log_out">退出登录</string>
            ~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:446: Error: "monitor_not_configured" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_not_configured">未配置</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:447: Error: "monitor_signed_out" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_signed_out">已退出登录</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:448: Error: "monitor_connected" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_connected">已连接</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:449: Error: "monitor_connection" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_connection">连接</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:450: Error: "monitor_current_transport" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_current_transport">当前传输方式</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:451: Error: "monitor_phase" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_phase">阶段</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:452: Error: "monitor_camera_wi_fi" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_camera_wi_fi">相机 Wi-Fi</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:453: Error: "monitor_saved" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_saved">已保存</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:454: Error: "monitor_none" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_none">无</string>
            ~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:455: Error: "monitor_layout_for" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_layout_for">布局适用</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:456: Error: "monitor_ev_meter" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_ev_meter">EV 表</string>
            ~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:457: Error: "monitor_enabled" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_enabled">已启用</string>
            ~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:458: Error: "monitor_lut" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_lut">LUT</string>
            ~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:459: Error: "monitor_look" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_look">色彩风格</string>
            ~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:460: Error: "monitor_choose_look" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_choose_look">选择色彩风格</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:461: Error: "monitor_open" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_open">打开</string>
            ~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:462: Error: "monitor_remote_shutter" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_remote_shutter">远程快门</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:463: Error: "monitor_auto_rotate_feed" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_auto_rotate_feed">自动旋转画面</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:464: Error: "monitor_input_orientation" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_input_orientation">输入与方向</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:465: Error: "monitor_gimbal" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_gimbal">云台</string>
            ~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:466: Error: "monitor_joystick_sensitivity" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_joystick_sensitivity">摇杆灵敏度</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:467: Error: "monitor_head_tracking_experimental" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_head_tracking_experimental">头部追踪（实验性功能）</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:468: Error: "monitor_on_screen_joystick" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_on_screen_joystick">屏幕虚拟摇杆</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:469: Error: "monitor_size" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_size">尺寸</string>
            ~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:470: Error: "monitor_invert_pan" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_invert_pan">反转水平方向</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:471: Error: "monitor_invert_tilt" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_invert_tilt">反转俯仰方向</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:472: Error: "monitor_dead_zone" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_dead_zone">死区</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:473: Error: "monitor_response_curve" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_response_curve">响应曲线</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:474: Error: "monitor_controller" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_controller">控制器</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:475: Error: "monitor_gimbal_joystick" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_gimbal_joystick">云台摇杆</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:476: Error: "monitor_gamepad" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_gamepad">游戏手柄</string>
            ~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:477: Error: "monitor_short_confirmation_pulses_for_switches_settings" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_short_confirmation_pulses_for_switches_settings">开关、设置与控件操作时给出短促确认震动。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:478: Error: "monitor_prevents_auto_lock_while_this_app" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_prevents_auto_lock_while_this_app">应用打开期间保持屏幕常亮，监看画面不应自动锁屏。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:479: Error: "monitor_touch_safety" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_touch_safety">触控与安全</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:480: Error: "monitor_record_confirmation" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_record_confirmation">录制确认</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:481: Error: "monitor_ask_before_starting_or_stopping_recording" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_ask_before_starting_or_stopping_recording">开始或停止录制前先确认，防止误触。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:482: Error: "monitor_haptics" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_haptics">震动反馈</string>
            ~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:483: Error: "monitor_keep_screen_awake" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_keep_screen_awake">保持屏幕常亮</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:484: Error: "monitor_panel" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_panel">面板</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:485: Error: "monitor_hdr_display" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_hdr_display">HDR 显示</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:486: Error: "monitor_recording_border" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_recording_border">录制边框</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:487: Error: "monitor_device_battery" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_device_battery">设备电量</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:488: Error: "monitor_operator_setup" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_operator_setup">操作员设置</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:489: Error: "monitor_disconnect" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_disconnect">断开连接</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:490: Error: "monitor_active_link" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_active_link">当前链路</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:491: Error: "monitor_no_camera_connected" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_no_camera_connected">未连接相机</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:492: Error: "monitor_full_resolution_caching" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_full_resolution_caching">全分辨率缓存</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:493: Error: "monitor_local_media_cache" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_local_media_cache">本地媒体缓存</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:494: Error: "monitor_cache_limit" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_cache_limit">缓存上限</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:495: Error: "monitor_clear_cache" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_clear_cache">清除缓存</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:496: Error: "monitor_clearing" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_clearing">正在清除…</string>
            ~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:497: Error: "monitor_clear" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_clear">清除</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:498: Error: "monitor_app_information" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_app_information">应用信息</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:499: Error: "monitor_theme" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_theme">主题</string>
            ~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:500: Error: "monitor_protocol_implementation" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_protocol_implementation">协议实现</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:501: Error: "monitor_app_version" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_app_version">应用版本</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:502: Error: "monitor_project_legal" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_project_legal">项目与法律</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:503: Error: "monitor_source_code" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_source_code">源代码</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:504: Error: "monitor_what_this_app_stores_on_this" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_what_this_app_stores_on_this">本应用在本机上存储的内容。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:505: Error: "monitor_licenses" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_licenses">许可证</string>
            ~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:506: Error: "monitor_apache_2_0_and_third_party" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_apache_2_0_and_third_party">Apache 2.0 及第三方声明。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:507: Error: "monitor_notice" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_notice">NOTICE</string>
            ~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:508: Error: "monitor_attribution_shipped_with_the_app" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_attribution_shipped_with_the_app">随应用附带的署名信息。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:509: Error: "monitor_tell_us_what_happened_in_the" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_tell_us_what_happened_in_the">描述在应用中遇到的问题。可选择是否附带技术细节及用于回复的邮箱。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:510: Error: "monitor_help_feedback" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_help_feedback">帮助与反馈</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:511: Error: "monitor_report_status" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_report_status">报告状态</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:512: Error: "monitor_report_id" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_report_id">报告 ID</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:513: Error: "monitor_use_this_id_if_you_follow" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_use_this_id_if_you_follow">后续跟进时请提供此 ID。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:514: Error: "monitor_queued_report" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_queued_report">排队中的报告</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:515: Error: "monitor_remove_the_unsent_report_from_this" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_remove_the_unsent_report_from_this">从此机移除未发送的报告。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:516: Error: "monitor_discard" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_discard">丢弃</string>
            ~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:517: Error: "monitor_automatic_error_reports" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_automatic_error_reports">自动错误报告</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:518: Error: "monitor_off" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_off">关闭</string>
            ~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:519: Error: "monitor_reporting_privacy" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_reporting_privacy">报告隐私</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:520: Error: "monitor_what_reports_contain_retention_and_how" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_what_reports_contain_retention_and_how">报告内容、保留期限及如何申请删除。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:521: Error: "monitor_diagnostic_options" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_diagnostic_options">诊断选项</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:522: Error: "monitor_save_or_remove_reports_on_this" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_save_or_remove_reports_on_this">在本机保存或移除报告</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:523: Error: "monitor_save_diagnostic_report" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_save_diagnostic_report">保存诊断报告</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:524: Error: "monitor_keep_a_copy_or_share_it" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_keep_a_copy_or_share_it">保留副本或分享给技术支持。</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:525: Error: "monitor_save" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_save">保存</string>
            ~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:526: Error: "monitor_delete_saved_feed_reports" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_delete_saved_feed_reports">删除已保存的画面报告</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:527: Error: "monitor_delete" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_delete">删除</string>
            ~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:528: Error: "monitor_parade" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_parade">分量图</string>
            ~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:530: Error: "monitor_filter_format" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_filter_format">FORMAT</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:531: Error: "monitor_filter_resolution" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_filter_resolution">RESOLUTION</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:532: Error: "monitor_filter_size" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_filter_size">SIZE</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:533: Error: "monitor_filter_shape" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_filter_shape">SHAPE</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:534: Error: "monitor_filter_date" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_filter_date">DATE</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:535: Error: "monitor_filter_rating" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_filter_rating">RATING</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:536: Error: "monitor_filter_colour" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_filter_colour">COLOUR</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:537: Error: "monitor_filter_storage" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_filter_storage">STORAGE</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:538: Error: "monitor_filter_session" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_filter_session">SESSION</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:539: Error: "monitor_filter_start" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_filter_start">Start</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:540: Error: "monitor_filter_end" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_filter_end">End</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~
/home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:541: Error: "monitor_filter_follow_latest" is translated here but not found in default locale [ExtraTranslation]
    <string name="monitor_filter_follow_latest">FOLLOW LATEST</string>
            ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

   Explanation for issues of type "ExtraTranslation":
   If a string appears in a specific language translation file, but there is
   no corresponding string in the default locale, then this string is probably
   unused. (It's technically possible that your application is only intended
   to run in a specific locale, but it's still a good idea to provide a
   fallback.)

   Note that these strings can lead to crashes if the string is looked up on
   any locale not providing a translation, so it's important to clean them
   up.

530 errors


> Task :app:minifyPerfWithR8
gradle/actions: Writing build results to /home/runner/work/_temp/.gradle-actions/build-results/__run_3-1797563688518.json

[Incubating] Problems report is available at: file:///home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/build/reports/problems/problems-report.html

FAILURE: Build failed with an exception.

* What went wrong:
Execution failed for task ':app:lintVitalPerf' (registered by plugin 'com.android.internal.application').
> Lint found fatal errors while assembling a release target.
  
  Fix the issues identified by lint, or add the issues to the lint baseline via `gradlew updateLintBaseline`.
  For more details, see https://developer.android.com/studio/write/lint#snapshot
  
  Lint found 530 errors. First failure:
  
  /home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/src/main/res/values-zh-rCN/strings.xml:7: Error: "appkit_announcing_over_bluetooth" is translated here but not found in default locale [ExtraTranslation]
      <string name="appkit_announcing_over_bluetooth">正在通过蓝牙播报</string>
              ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
  
  The full lint text report is located at:
    /home/runner/work/OpenPocketCine-RCPlus/OpenPocketCine-RCPlus/Apps/Android/app/build/intermediates/lint_vital_intermediate_text_report/perf/lintVitalReportPerf/lint-results-perf.txt

* Try:
> Run with --stacktrace option to get the stack trace.
> Run with --info or --debug option to get more log output.
> Run with --scan to get full insights from a Build Scan (powered by Develocity).
> Get more help at https://help.gradle.org.

BUILD FAILED in 7m 22s
521 actionable tasks: 521 executed
Configuration cache entry stored.
```
