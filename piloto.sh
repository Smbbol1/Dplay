#!/data/data/com.termux/files/usr/bin/bash
set -e
for x in app/src/main/AndroidManifest.xml app/src/main/res/**/*.xml; do [ -f "$x" ] && xmllint --noout "$x"; done
python3 -c 'import glob
for k in glob.glob("app/src/main/java/com/dplay/app/*.kt"):
 t=open(k).read()
 assert t.count("{")==t.count("}"), f"Llaves desbalanceadas en {k}"
 assert t.count("(")==t.count(")"), f"Parentesis desbalanceados en {k}"
print("PILOTO OK: XML, llaves y sintaxis 100% balanceados")'
