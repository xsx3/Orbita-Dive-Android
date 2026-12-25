#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
SDK="${ANDROID_HOME:-/tmp/orbita-android-sdk}"
BT="$SDK/build-tools/37.0.0"
PLAT="$SDK/platforms/android-37.0/android.jar"
OUT="${BUILD_DIR:-$PWD/build}"
mkdir -p "$OUT/classes" "$OUT/dex" "$OUT/generated"
"$BT/aapt2" compile --dir src/main/res -o "$OUT/res.zip"
"$BT/aapt2" link -I "$PLAT" --manifest AndroidManifest.xml -A src/main/assets --java "$OUT/generated" --min-sdk-version 30 --target-sdk-version 35 -o "$OUT/unsigned.apk" "$OUT/res.zip"
javac --release 8 -classpath "$PLAT:libs/*" -d "$OUT/classes" $(find src/main/java "$OUT/generated" -name '*.java')
"$BT/d8" --min-api 30 --lib "$PLAT" --output "$OUT/dex" $(find "$OUT/classes" -name '*.class') libs/*.jar
(cd "$OUT/dex"; zip -q -j "$OUT/unsigned.apk" classes*.dex)
"$BT/zipalign" -f -p 4 "$OUT/unsigned.apk" "$OUT/aligned.apk"
if [ ! -f "${DIVE_KEYSTORE:-$PWD/dive-debug.keystore}" ];then
 keytool -genkeypair -keystore "${DIVE_KEYSTORE:-$PWD/dive-debug.keystore}" -storepass android -keypass android -alias orbita-dive-private -dname "CN=Orbita Dive Preview,O=XP Sky" -keyalg RSA -keysize 2048 -validity 10000
fi
"$BT/apksigner" sign --ks "${DIVE_KEYSTORE:-$PWD/dive-debug.keystore}" --ks-pass pass:android --key-pass pass:android --ks-key-alias orbita-dive-private --out "$OUT/Orbita-Dive-Android-0.0.16.apk" "$OUT/aligned.apk"
"$BT/apksigner" verify --verbose "$OUT/Orbita-Dive-Android-0.0.16.apk"
"$BT/aapt2" dump badging "$OUT/Orbita-Dive-Android-0.0.16.apk" | head -20
