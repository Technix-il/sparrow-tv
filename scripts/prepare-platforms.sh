#!/usr/bin/env bash
# Copy the single-file app into each platform project. Generated copies are git-ignored.
set -euo pipefail
cd "$(dirname "$0")/.."
mkdir -p android/app/src/main/assets webos tizen
cp index.html manifest.webmanifest sw.js android/app/src/main/assets/
cp -r assets android/app/src/main/assets/
cp index.html webos/index.html; cp assets/icon.png webos/icon.png; cp assets/icon.png webos/largeIcon.png
cp index.html tizen/index.html; cp assets/icon.png tizen/icon.png
echo "platforms prepared"
