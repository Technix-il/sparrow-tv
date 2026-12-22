#!/usr/bin/env bash
# Copy the single-file app into each platform project. Generated copies are git-ignored.
set -euo pipefail
cd "$(dirname "$0")/.."
mkdir -p android/app/src/main/assets webos tizen
cp index.html manifest.webmanifest sw.js android/app/src/main/assets/
cp -r assets android/app/src/main/assets/
mkdir -p webos/assets/themes tizen/assets/themes
cp assets/themes/*.webp webos/assets/themes/; cp assets/poster-jerusalem.webp webos/assets/
cp assets/themes/*.webp tizen/assets/themes/; cp assets/poster-jerusalem.webp tizen/assets/
cp index.html webos/index.html; cp assets/icon.png webos/icon.png; cp assets/icon.png webos/largeIcon.png
cp index.html tizen/index.html; cp assets/icon.png tizen/icon.png
echo "platforms prepared"
