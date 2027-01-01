# Atto

Patches for apps I like, compatible with [Morphe](https://morphe.software).

## How to use these patches

Add this repository as a patch source in Morphe Manager:

https://github.com/shazzaam7/atto

<a href="https://morphe.software/add-source?github=shazzaam7/atto">
  <img src=".github/assets/add-to-morphe.svg" alt="Add to Morphe" height="48">
</a>

## Patches list

<!-- PATCHES_START -->

<!-- Do not modify this section by hand. The patch list is generated when release.yml creates a new release.

     This section shows one row for each app. The details of each patch are in PATCHES.md,
     which is generated at the same time.

     If you wish to manually keep this list updated then remove the PATCHES_START and PATCHES_END
     comment blocks entirely. -->

#### A list of patches will automatically be shown here after the first patches release is created.

<!-- PATCHES_END -->

## Development

### Requirements

- [Android Studio](https://developer.android.com/studio) with Android SDK Platform 37, build-tools and platform-tools
- [Morphe Desktop](https://github.com/MorpheApp/morphe-desktop) for patching and installing apps
- A physical Android device with USB debugging enabled, or an emulator

Open this repository as a project in Android Studio. The project uses Android Studio's embedded JDK.

### Build

From Android Studio, run the Gradle task `:patches:buildAndroid`. From a terminal, run:

```powershell
.\gradlew.bat :patches:buildAndroid
```

The patch bundle is written to `patches/build/libs/patches-*.mpp`.

For a faster edit loop, enable **Developer options** in Morphe Desktop and add a local folder source
pointing to `patches/build/libs`. Morphe Desktop then loads the newest bundle after each rebuild.

### Branches and releases

- Make changes on the `dev` branch.
- Use semantic commit messages: `feat:` and `fix:` create pre-releases from `dev`; `chore:` does not create a release.
- Merge `dev` into `main` for stable releases. Do not squash the merge.
- Releases are created by the `release.yml` workflow. Do not create or edit releases manually.

### Debugging

Use Morphe's `Logger` and logcat as the primary way to diagnose extension behavior. In Morphe Desktop,
**Settings → Advanced → Diagnostics** can capture logs from a connected device. From a terminal:

```powershell
adb logcat | Select-String "morphe|AndroidRuntime"
```

To attach Android Studio's debugger to extension code:

1. Build and patch the target app with the non-default **Enable Android debugging** patch selected.
2. Install and launch the patched app.
3. Set breakpoints in `extensions/extension/src/main/java/...`.
4. In Android Studio, choose **Run → Attach Debugger to Android Process** and select the app process.

Kotlin patch code under `patches/` runs on the computer inside Morphe Desktop/Manager during patching,
not inside the patched app. Use logs or debug Morphe Desktop itself when diagnosing patch-time behavior.

## Documentation

- [Morphe development documentation](https://github.com/MorpheApp/morphe-documentation/blob/main/docs/morphe-development/README.md)
- [Patches](https://github.com/MorpheApp/morphe-patcher/blob/main/docs/2_2_patch_anatomy.md)
- [Fingerprints](https://github.com/MorpheApp/morphe-patcher/blob/main/docs/2_2_1_fingerprinting.md)
- [Advanced APIs](https://github.com/MorpheApp/morphe-patcher/blob/main/docs/4_apis.md)
- [Conventions](https://github.com/MorpheApp/morphe-patcher/blob/main/docs/3_structure_and_conventions.md)
- [Morphe patches library](https://github.com/MorpheApp/morphe-patches-library)
- [Morphe patches](https://github.com/MorpheApp/morphe-patches)
