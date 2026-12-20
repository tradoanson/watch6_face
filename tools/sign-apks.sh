#!/usr/bin/env bash
set -euo pipefail
ks="$1"
root="$2"
signer="$ANDROID_HOME/build-tools/35.0.0/apksigner"
tmp="$(mktemp -d)"
trap 'rm -rf "$tmp"' EXIT
for module in face provider phone; do
  apk="$root/$module.apk"
  "$signer" sign --ks "$ks" --ks-key-alias "$KEY_ALIAS" --ks-pass env:KS_PASS --key-pass env:KEY_PASS --out "$tmp/$module.apk" "$apk"
  "$signer" verify --print-certs "$tmp/$module.apk" > "$tmp/$module-cert.txt"
  grep 'certificate SHA-256 digest:' "$tmp/$module-cert.txt" > "$tmp/$module-digest.txt"
done
diff "$tmp/face-digest.txt" "$tmp/provider-digest.txt"
diff "$tmp/provider-digest.txt" "$tmp/phone-digest.txt"
for module in face provider phone; do
  mv "$tmp/$module.apk" "$root/$module.apk"
done
