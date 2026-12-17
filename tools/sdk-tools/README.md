# SDK tools (aapt2 + zipalign)

Oxygen Customizer compiles overlays on device with `aapt2` and `zipalign`, shipped as
`app/src/main/jniLibs/<abi>/libaapt2.so` and `libzipalign.so`. They are static executables built
from AOSP sources with 16 KB ELF segment alignment, as required by Android on 16 KB page devices.

## Rebuild on GitHub

Actions → **Build SDK tools** → Run workflow. It builds the four ABIs, uploads them as the
`sdk-tools-jniLibs` artifact and, unless disabled, opens a pull request with the new binaries.

## Rebuild locally

Needs Docker, Bash and about 15 GB of free disk space. It overwrites the binaries in `jniLibs`.

```bash
bash tools/sdk-tools/build.sh
```

## Versions

Defaults are at the top of `build.sh` and can be overridden with environment variables:

| Variable       | Meaning                                     |
|----------------|---------------------------------------------|
| `AOSP_TAG`     | AOSP tag the tools are built from           |
| `NDK_VERSION`  | NDK used to compile                         |
| `API_LEVEL`    | minimum Android API of the executables      |
| `UPSTREAM_REF` | pinned commit of lzhiyong/android-sdk-tools |
| `ABIS`         | ABIs to build                               |

A newer AOSP tag can need changes in `patches/` when source files are added, moved or removed.

## Credits

- Build script and patches from [Iconify](https://github.com/Mahmud0808/Iconify) (GPL-3.0), commit
  `9db92ff`.
- CMake project from [lzhiyong/android-sdk-tools](https://github.com/lzhiyong/android-sdk-tools)
  (Apache-2.0).
