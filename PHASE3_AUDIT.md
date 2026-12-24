# SamPatch Phase 3 — Functional Audit Report

Static audit of the SamPatch source (package `com.amisayem.sampatch`).
Root/su/module behavior on a real rooted device cannot be verified from
source and is **not** claimed here; see the device checklist below.

## Feature-by-feature (static wiring)

| Area | Verdict |
|---|---|
| Placeholder/mock UI | None. All buttons/switches wired to real logic; empty `onClick` only on disabled "Patching…" states and sheet click-consume. |
| Home root status | Real: collects native `kpStateLiveData`, not hardcoded. |
| Superuser grant/revoke/exclude | Wired to native repo + config persist. **Bug found & fixed:** native failure was silent (log only); now shows a toast. |
| APM/KPM install/remove/enable | Traced to `APatchCli` shell/native calls; empty states handled in both UI modes. |
| Patch flow | Real `PatchEngine`; **fixed:** malformed module metadata (`extra["type"]`) could crash; now reports an error. |
| Settings persistence | SharedPreferences via repository; theme defaults = orange accent, dynamic color off. |
| Update check | Intentionally disabled (`UPDATE_GITHUB_REPO = ""`) until SamPatch has its own Releases repo. |
| Package ID consistency | Clean: zero `me.bmax` outside docs/notes; JNI `FindClass`, `apd` late-load package, manifest all `com.amisayem.sampatch`. |
| Security | Only launcher activity + boot receiver exported. WebUI/FileProvider/Magica not exported. No hardcoded secrets. Notes: FileProvider `root-path` is broad (upstream design); module WebUI gets root bridge by design (KernelSU/APatch model). |
| Crash risks | **Fixed:** `WebUIActivity` force-unwrapped intent extras. Remaining force-unwraps are guarded/low risk. |
| Automated tests | No Android unit/UI tests exist; 2 Rust tests in `apd`. Lint configured non-blocking. CI build is the main automated gate. |

## Bugs fixed in Phase 3

1. Superuser toggle failure now shows user-visible toast
   (`SuperUserViewModel.kt`, new string `su_toggle_failed`).
2. `WebUIActivity` finishes gracefully instead of crashing when launched
   without `id`/`name` extras.
3. `PatchEngine` reports an error instead of crashing on missing/unknown
   extra `type` in module metadata.

## Not verified (needs real rooted device)

Actual root grant/deny prompts, `su` in terminal apps, APM/KPM module
load + reboot persistence, patch/unpatch of a real boot image, jailbreak
mode, WebUI of a real module, OTA survival.

## Device test checklist (Sayem)

1. Install SamPatch-Release, open: icon/name/orange theme correct?
2. Home shows correct root/KernelPatch status for your device state.
3. SuperKey set/auth works; wrong key rejected.
4. Grant su to a terminal app → `su -v` works; revoke → denied.
5. Install one APM module, enable, reboot, still active; remove it.
6. Load one KPM module, check status; unload.
7. Open a module WebUI if available.
8. Settings persist after force-stop/reopen (theme, language).
9. Do NOT run APatch manager and SamPatch together (shared `/data/adb/ap`).
10. Report any crash with the screen name + what you tapped.
