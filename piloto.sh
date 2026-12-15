#!/data/data/com.termux/files/usr/bin/bash
set -e
for f in app/src/main/AndroidManifest.xml app/src/main/res/**/*.xml; do [ -f "$f" ] && xmllint --noout "$f"; done
mkdir -p .piloto_tmp
ERR=$(kotlinc app/src/main/java/com/dplay/app/*.kt -d .piloto_tmp -nowarn 2>&1 | grep "error:" | grep -vE "unresolved reference|cannot infer type|function invocation|variable expected" || true)
rm -rf .piloto_tmp
if [ -n "$ERR" ]; then echo "$ERR"; exit 1; else echo "PILOTO OK: 0 errores de sintaxis"; fi
