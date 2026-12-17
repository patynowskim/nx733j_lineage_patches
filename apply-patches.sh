#!/usr/bin/env bash
# Apply NX733J LineageOS 24.0 (Android 17) framework/SDK/Settings patches on top of a clean repo sync.
set -euo pipefail
ROOT=${1:-/home/mp/lineage-24.0}
HERE=$(cd "$(dirname "$0")" && pwd)

REPOS=(
  "build/soong:build_soong.patch"
  "external/dng_sdk:external_dng_sdk.patch"
  "external/google-highway:external_google-highway.patch"
  "external/libjxl:external_libjxl.patch"
  "external/skia:external_skia.patch"
  "frameworks/av:frameworks_av.patch"
  "frameworks/base:frameworks_base.patch"
  "lineage-sdk:lineage-sdk.patch"
  "packages/apps/Launcher3:packages_apps_Launcher3.patch"
  "packages/apps/LineageParts:packages_apps_LineageParts.patch"
  "packages/apps/Settings:packages_apps_Settings.patch"
  "packages/modules/Permission:packages_modules_Permission.patch"
  "packages/overlays/Lineage:packages_overlays_Lineage.patch"
  "system/vold:system_vold.patch"
)

for item in "${REPOS[@]}"; do
  rel=${item%%:*}
  patch_file="$HERE/${item#*:}"
  [ -s "$patch_file" ] || continue
  echo "== applying $item -> $ROOT/$rel =="
  git -C "$ROOT/$rel" apply --check "$patch_file"
  git -C "$ROOT/$rel" apply "$patch_file"
done

if [ -d "$HERE/frameworks_base_untracked" ]; then
  echo "== copying untracked files -> $ROOT/frameworks/base =="
  cp -a "$HERE/frameworks_base_untracked/." "$ROOT/frameworks/base/"
fi

if [ -d "$HERE/packages_apps_Settings_untracked" ]; then
  echo "== copying untracked files -> $ROOT/packages/apps/Settings =="
  cp -a "$HERE/packages_apps_Settings_untracked/." "$ROOT/packages/apps/Settings/"
fi
