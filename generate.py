import json, zipfile
from pathlib import Path

HERE = Path(__file__).resolve().parent
ROOT = HERE
OUT_DIR = ROOT / "build"
MOD_ID = "lotrdl_skin_compat"
VERSION = "1.0.0"
JAR = OUT_DIR / f"{MOD_ID}-{VERSION}.jar"

SKIN_MIXINS = ["CharacterClientMixin", "FastTravelMixin"]
COMMON_SKIN_MIXINS = ["FastTravelMixin"]

MODS_TOML = f'''modLoader="javafml"
loaderVersion="[4,)"
license="GPL-3.0-only"

[[mods]]
modId="{MOD_ID}"
version="{VERSION}"
displayName="LOTR Skin Compat (fork)"
description="Fork of Alexlemex/lotr-epicfight-minecraft-submod. Standalone racial-skin de-override: cancels LOTR's racial player model so vanilla or other-mod skins render. Verified working with NeoForge 21.1.267 and LOTR 0.47.3-preview. If you use Epic Fight, use the parent mod instead - this fork removes all Epic Fight compatibility and is likely incompatible with it."

[[dependencies.{MOD_ID}]]
    modId="lotr"
    type="required"
    versionRange="[0.47.3-preview]"
    ordering="AFTER"
    side="BOTH"
'''

def main():
    fix_classes = HERE / "fix" / "classes"
    all_classes = sorted(fix_classes.rglob("*.class")) if fix_classes.exists() else []
    mixin_classes = [c for c in all_classes if c.parent.name == "mixin"]
    if not mixin_classes:
        raise SystemExit("No compiled mixins found. Run fix/build_fix.py first.")

    toml = MODS_TOML + '\n[[mixins]]\n    config="lotrdl_skin_compat.mixins.json"\n'

    OUT_DIR.mkdir(exist_ok=True)
    with zipfile.ZipFile(JAR, "w", zipfile.ZIP_DEFLATED) as z:
        z.writestr("META-INF/MANIFEST.MF", "Manifest-Version: 1.0\n")
        z.writestr("META-INF/neoforge.mods.toml", toml)
        for c in all_classes:
            z.write(c, c.relative_to(fix_classes).as_posix())
        z.writestr("lotrdl_skin_compat.mixins.json", json.dumps({
            "required": True,
            "minVersion": "0.8",
            "package": "lotrdl_skin_compat.mixin",
            "compatibilityLevel": "JAVA_21",
            "mixins": [m for m in SKIN_MIXINS if m in COMMON_SKIN_MIXINS],
            "client": [m for m in SKIN_MIXINS if m not in COMMON_SKIN_MIXINS],
            "injectors": {"defaultRequire": 1},
        }, indent=2))
        z.writestr("pack.mcmeta", json.dumps({
            "pack": {"pack_format": 34, "description": "LOTR DL Skin De-Override"}
        }, indent=2))

    print("jar:", JAR)

if __name__ == "__main__":
    main()