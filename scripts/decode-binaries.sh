#!/usr/bin/env bash
# SamPatch binary assets are stored in the repo as base64 text under
# binary-assets/ (mirroring their real paths) because they were pushed
# through a text-only channel. This script restores the original binary
# files. CI runs it before building; run it once after cloning locally.
set -euo pipefail
cd "$(dirname "$0")/.."
for f in \
  app/libs/arm64-v8a/libbootctl.so \
  app/libs/arm64-v8a/libbusybox.so \
  app/src/main/ic_launcher-playstore.png \
  app/src/main/res/drawable-nodpi/ic_launcher_foreground.png \
  app/src/main/res/drawable-nodpi/ic_launcher_monochrome.png \
  gradle/wrapper/gradle-wrapper.jar
do
  src="binary-assets/$f.b64"
  mkdir -p "$(dirname "$f")"
  if [ -f "$src" ]; then
    base64 -d "$src" > "$f"
  else
    # Large files are stored split into .b64.part1, .part2, ... chunks.
    cat "$src".part* | base64 -d > "$f"
  fi
  echo "decoded $f"
done
