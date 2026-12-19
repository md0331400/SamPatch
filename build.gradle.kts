plugins {
    alias(libs.plugins.agp.app) apply false
    alias(libs.plugins.kotlin) apply false
    alias(libs.plugins.kotlin.compose.compiler) apply false
}

// app/src/main/cpp/version is the single source of the KernelPatch version;
// apd/build.rs derives its copy from it as well.
project.ext.set("kernelPatchVersion", getKernelPatchVersion())

extra.set("androidMinSdkVersion", 26)
extra.set("androidTargetSdkVersion", 36)
extra.set("androidCompileSdkVersion", 37)
extra.set("androidBuildToolsVersion", "36.1.0")
extra.set("androidCompileNdkVersion", "29.0.14206865")
extra.set("managerVersionCode", getVersionCode())
extra.set("managerVersionName", getVersionName())
extra.set("branchName", getBranch())
fun Project.exec(command: String) = providers.exec {
    commandLine(command.split(" "))
}.standardOutput.asText.get().trim()

fun getGitCommitCount(): Int {
    // Fallback keeps source-ZIP builds (no .git directory) working;
    // CI checkouts with full history produce the real count.
    return runCatching { exec("git rev-list --count HEAD").trim().toInt() }
        .getOrDefault(0)
}

fun getGitDescribe(): String {
    return runCatching { exec("git rev-parse --verify --short HEAD").trim() }
        .getOrDefault("dev")
        .ifEmpty { "dev" }
}

fun getVersionCode(): Int {
    val props = java.util.Properties().apply {
        File(rootDir, "version.properties").inputStream().use { load(it) }
    }
    val epoch = props.getProperty("managerVersionEpoch").toInt()
    return epoch + getGitCommitCount()
}

fun getKernelPatchVersion(): String {
    val header = File(rootDir, "app/src/main/cpp/version").readText()
    fun part(name: String) = Regex("""#define $name (\d+)""")
        .find(header)?.groupValues?.get(1)
        ?: error("$name not found in app/src/main/cpp/version")
    return "${part("MAJOR")}.${part("MINOR")}.${part("PATCH")}"
}

fun getBranch(): String {
    return runCatching { exec("git rev-parse --abbrev-ref HEAD").trim() }
        .getOrDefault("main")
        .ifEmpty { "main" }
        .replace(Regex("[^A-Za-z0-9._-]"), "-")
}

fun getVersionName(): String {
    return getGitDescribe()
}

// Surface the root build failure as a GitHub Actions annotation so it is
// visible on the run page without opening the full log.
gradle.buildFinished {
    val failure = failure
    if (failure != null) {
        var cause: Throwable? = failure
        var depth = 0
        while (cause != null && depth < 6) {
            val msg = (cause.message ?: cause.javaClass.name)
                .replace("\n", " | ")
                .take(500)
            println("::error::BUILD_FAILURE[$depth] ${cause.javaClass.simpleName}: $msg")
            cause = cause.cause
            depth++
        }
    }
}

tasks.register("printVersion") {
    doLast {
        println("Version code: ${project.extra["managerVersionCode"]}")
        println("Version name: ${project.extra["managerVersionName"]}")
    }
}
