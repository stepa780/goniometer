#!/bin/sh
# Copies the web app (repo root) into the Android assets, swapping Google Fonts for the bundled Inter
# so the app works fully offline. Run before every build.
set -e
cd "$(dirname "$0")"
W=app/src/main/assets/www
rm -rf "$W" && mkdir -p "$W"
cp ../icon.svg ../icon-192.png fonts/inter.woff2 "$W"/
python3 - "$W" <<'PY'
import sys,re
s=open('../index.html',encoding='utf-8').read()
s=re.sub(r'<link rel="preconnect" href="https://fonts\.gstatic\.com"[^>]*>\n?','',s)
s=re.sub(r'<link rel="stylesheet" href="https://fonts\.googleapis\.com[^>]*>',
 '<style>@font-face{font-family:Inter;font-style:normal;font-weight:100 900;font-display:swap;src:url(inter.woff2) format("woff2")}</style>',s)
s=re.sub(r'<link rel="manifest"[^>]*>\n?','',s)
assert 'googleapis' not in s
open(sys.argv[1]+'/index.html','w',encoding='utf-8').write(s)
PY
echo "web app copied to $W"
