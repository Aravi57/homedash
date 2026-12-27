#!/usr/bin/env bash
# Builds AravisDaybook.apk inside the eclipse-temurin:17-jdk container (no Gradle).
# Usage (from Windows Git Bash / PowerShell, in this folder):
#   docker run --rm -v cardash-sdk:/sdk -v "$PWD":/work -w /work eclipse-temurin:17-jdk bash build.sh
set -euo pipefail

SDK=/sdk
BT=$SDK/build-tools/34.0.0
PLATFORM=$SDK/platforms/android-29/android.jar

if [ ! -x "$BT/aapt2" ] || [ ! -f "$PLATFORM" ]; then
  echo "== Installing Android build tools into the cardash-sdk volume (one time)"
  apt-get update -qq && apt-get install -y -qq unzip curl >/dev/null
  mkdir -p $SDK/cmdline-tools
  curl -sSL -o /tmp/clt.zip https://dl.google.com/android/repository/commandlinetools-linux-11076708_latest.zip
  unzip -q -o /tmp/clt.zip -d $SDK/cmdline-tools
  rm -rf $SDK/cmdline-tools/latest && mv $SDK/cmdline-tools/cmdline-tools $SDK/cmdline-tools/latest
  (yes | $SDK/cmdline-tools/latest/bin/sdkmanager --sdk_root=$SDK --licenses >/dev/null) || true
  $SDK/cmdline-tools/latest/bin/sdkmanager --sdk_root=$SDK "build-tools;34.0.0" "platforms;android-29" | tail -2
fi

OUT=build
rm -rf $OUT && mkdir -p $OUT/classes $OUT/res $OUT/dex

echo "== Compiling resources"
$BT/aapt2 compile --dir app/res -o $OUT/res/res.zip
$BT/aapt2 link -o $OUT/unsigned.apk -I $PLATFORM \
  -A app/assets --manifest app/AndroidManifest.xml $OUT/res/res.zip \
  --min-sdk-version 24 --target-sdk-version 29

echo "== Compiling Java"
javac --release 8 -encoding UTF-8 -classpath $PLATFORM -d $OUT/classes \
  $(find app/src -name '*.java') 2>&1 | grep -v "bootstrap classpath" || true
ls $OUT/classes/com/aravi/homedash/DashboardActivity.class >/dev/null

echo "== Dexing"
$BT/d8 --release --min-api 24 --lib $PLATFORM --output $OUT/dex \
  $(find $OUT/classes -name '*.class')
command -v zip >/dev/null || (apt-get update -qq && apt-get install -y -qq zip >/dev/null)
(cd $OUT/dex && zip -q ../unsigned.apk classes.dex)

echo "== Signing"
# The keystore and its password stay on this PC only (both are in .gitignore).
# keystore.pass holds the password on one line; a new one is made with the keystore.
if [ ! -f keystore.jks ]; then
  [ -f keystore.pass ] || head -c 18 /dev/urandom | base64 | tr -d '/+=' > keystore.pass
  KS_PASS=$(tr -d '\r\n' < keystore.pass)
  keytool -genkeypair -keystore keystore.jks -storepass "$KS_PASS" -keypass "$KS_PASS" \
    -alias cardash -keyalg RSA -keysize 2048 -validity 10000 \
    -dname "CN=HomeDash" >/dev/null 2>&1
fi
[ -f keystore.pass ] || { echo "keystore.pass is missing (one line: the keystore password)"; exit 1; }
KS_PASS=$(tr -d '\r\n' < keystore.pass)
$BT/zipalign -f 4 $OUT/unsigned.apk $OUT/aligned.apk
$BT/apksigner sign --ks keystore.jks --ks-pass "pass:$KS_PASS" --key-pass "pass:$KS_PASS" \
  --out AravisDaybook.apk $OUT/aligned.apk
$BT/apksigner verify AravisDaybook.apk
ls -l AravisDaybook.apk
echo "== Done"
