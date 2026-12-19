<div align="center">

<h1 align="center">SamPatch</h1>

**Android Root Manager** · Developer: **Ami Sayem**

Package: `com.amisayem.sampatch`

</div>

SamPatch is a kernel-based root manager for Android: patch the kernel and
Android system, manage superuser access, and run APM and KPM modules.

- A kernel-based root solution for Android devices.
- APM: Support for modules similar to Magisk.
- KPM: Support for modules that allow you to inject any code into the kernel
  (provides kernel function `inline-hook` and `syscall-table-hook`).
- SamPatch is based on [APatch](https://github.com/bmax121/APatch) and relies
  on [KernelPatch](https://github.com/bmax121/KernelPatch/).
- The UI and the APModule source code have been derived and modified from
  [KernelSU](https://github.com/tiann/KernelSU).

## Supported Versions

- Only supports the ARM64 architecture.
- Only supports Android kernel versions 3.18 - 6.12

## Requirement

Kernel configs:

- `CONFIG_KALLSYMS=y` and `CONFIG_KALLSYMS_ALL=y`
- `CONFIG_KALLSYMS=y` and `CONFIG_KALLSYMS_ALL=n`: Initial support

## Security Alert

The **SuperKey** has higher privileges than root access.
Weak or compromised keys can lead to unauthorized control of your device.
It is critical to use robust keys and safeguard them from exposure to
maintain the security of your device.

## Building

The manager APK is built with Gradle (Java 21, Android SDK, NDK) plus the
Rust `apd` daemon via `cargo-ndk`. The GitHub Actions workflow in
`.github/workflows/build.yml` builds debug and release APKs; release
signing uses the `SIGNING_KEY`, `KEY_STORE_PASSWORD`, `ALIAS` and
`KEY_PASSWORD` repository secrets. KernelPatch binaries (`kpimg`,
`kptools`, jailbreak `.ko` files) are downloaded during the build.

In-app update checking is disabled until SamPatch has its own GitHub
Releases repository; see `UPDATE_GITHUB_REPO` in
`app/src/main/java/com/amisayem/sampatch/util/Downloader.kt`.

## Credits

- [APatch](https://github.com/bmax121/APatch): The upstream project SamPatch
  is based on.
- [KernelPatch](https://github.com/bmax121/KernelPatch/): The core.
- [Magisk](https://github.com/topjohnwu/Magisk): magiskpolicy.
- [KernelSU](https://github.com/tiann/KernelSU): App UI, and Magisk module
  like support.

## License

SamPatch is licensed under the GNU General Public License v3
[GPL-3](http://www.gnu.org/copyleft/gpl.html), same as the upstream
APatch project.
