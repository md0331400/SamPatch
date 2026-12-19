# SamPatch rebrand notes

SamPatch is a rebrand of the upstream APatch manager
(https://github.com/bmax121/APatch), developed by Ami Sayem.
Package: `com.amisayem.sampatch`. License: GPL-3.0 (see LICENSE).

## What changed

- Package renamed `me.bmax.apatch` -> `com.amisayem.sampatch` everywhere,
  including the places a blind rename usually misses:
  - JNI dynamic registration class paths in `app/src/main/cpp/apjni.cpp`
  - `apd/src/late_load.rs` default manager package + MainActivity component
  - Manifest `zygotePreloadName` and the `...magica.LAUNCH` intent action
    (also in `BootCompletedReceiver.java`)
  - Hardcoded `ori.img` paths in `APatchCli.kt` and `PatchEngine.kt`
  - AIDL package, ProGuard keep rules, Gradle namespace + applicationId
- App name, launcher label, theme name, all locale strings, installer
  script messages, bugreport/log/patched-image file names, User-Agent.
- Launcher icon: SamPatch artwork (orange layered emblem on black) as
  adaptive foreground + monochrome silhouette, black background.
- About screens (both UI modes): "Developer: Ami Sayem" and
  "Based on APatch (GPL-3.0)" under the KernelPatch credit.
- Update checking disabled: `UPDATE_GITHUB_REPO` in `Downloader.kt` is
  empty. Set it to SamPatch's own GitHub repo when releases exist there;
  name each release with the integer versionCode. Never point it at the
  upstream APatch repo (different package/signing = separate app install).
- CI: artifact names SamPatch-Release/SamPatch-Debug, upstream Telegram
  post step removed. Release signing still uses repo secrets
  `SIGNING_KEY`, `KEY_STORE_PASSWORD`, `ALIAS`, `KEY_PASSWORD`.
- Gradle version helpers fall back gracefully without a `.git` directory,
  so building from a source ZIP does not fail at configuration time.

## What intentionally did NOT change

- Root engine logic: `apd` Rust daemon, JNI/supercall, shell scripts,
  KernelPatch binary downloads (`kpimg`, `kptools`, `kpatch`, jailbreak
  `.ko` files), prebuilt `libbusybox.so` / `libbootctl.so`.
- On-device paths `/data/adb/ap/`, `/data/adb/apd`, `/data/adb/modules/`
  (module/config compatibility with the existing backend).
- Community module repository `repo.apatch.dev`, documentation links to
  apatch.dev, upstream credit links in About (GitHub/Telegram/Weblate).
- Internal names: `APatchTheme`, `UiMode.APatch` (stored value `"apatch"`),
  SuperKey KeyStore alias, log tags, `su -v` output suffix `:APatch`
  (root-checker protocol string).
- `docs/` still contains the upstream APatch documentation.

## Binary assets

Six binary files (prebuilt `.so` libraries, launcher icon PNGs, Gradle
wrapper jar) are stored in the repo as base64 text under `binary-assets/`
(mirroring their original paths, with a `.b64` suffix), because the
initial push went through a text-only channel. They must not live inside
`app/src/main/res/` — the Android resource compiler rejects non-resource
files there. `scripts/decode-binaries.sh` restores the originals;
CI runs it automatically before building. For a local build, run it once
after cloning. The fastlane icon symlink is not in the repo; it pointed
at `app/src/main/ic_launcher-playstore.png`.

## Build

Push to GitHub and let `.github/workflows/build.yml` build debug +
release APKs (Java 21, Rust + cargo-ndk, NDK; KernelPatch binaries are
downloaded during the build, so network access is required). Local build
needs the same toolchain; a low-RAM PC should use GitHub Actions.

## Device test checklist (build success is not enough)

1. Install SamPatch on an ARM64 device, set SuperKey, patch boot image
   (or jailbreak mode), reboot, confirm root state on Home.
2. Grant/revoke superuser for an app; check `su` in terminal.
3. Install an APM module and a KPM module; toggle, reboot, verify.
4. Module WebUI opens; module shortcut works.
5. Unpatch/uninstall flow restores the original boot image.
6. Do not run SamPatch and APatch managers at the same time: both share
   the `/data/adb/ap` backend. Settings/SuperKey do not migrate between
   the two packages.
