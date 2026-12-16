# NX733J (Nubia Z70S Ultra) LineageOS Patches

Patches and `local_manifests` for building LineageOS (`lineage-23.2`, Android 16) on Nubia Z70S Ultra (`NX733J`, `SM8750`).

## Repositories
- Device tree: [`patynowskim/android_device_nubia_nx733j`](https://github.com/patynowskim/android_device_nubia_nx733j)
- Vendor stub: [`patynowskim/proprietary_vendor_nubia_nx733j`](https://github.com/patynowskim/proprietary_vendor_nubia_nx733j)
- Framework/SDK/Settings patches: this repository

## Usage
1. Copy `nx733j.xml` to `.repo/local_manifests/nx733j.xml` and run `repo sync`.
2. Restore large binary prebuilt APKs (`device/nubia/nx733j/prebuilt/`).
3. Apply platform patches:
   ```bash
   ./apply-patches.sh /path/to/lineage-23.2
   ```
4. Build:
   ```bash
   source build/envsetup.sh
   breakfast nx733j
   m bacon
   ```
