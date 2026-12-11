"""Make the app's copy of the page: web/index.html minus everything marked web-only.

Anything between a line containing WEB-ONLY:start and a line containing WEB-ONLY:end
(HTML, CSS or JS comment, whole lines, markers included) is left out of app/assets/index.html.
Run this instead of copying the file by hand:  python tools/make_app_page.py
"""
import pathlib, re, sys

root = pathlib.Path(__file__).resolve().parent.parent
src = (root / "web" / "index.html").read_text(encoding="utf-8").split("\n")
out, skipping, opened = [], False, 0
for n, line in enumerate(src, 1):
    if "WEB-ONLY:start" in line:
        if skipping: sys.exit(f"nested WEB-ONLY:start on line {n}")
        skipping, opened = True, n
        continue
    if "WEB-ONLY:end" in line:
        if not skipping: sys.exit(f"WEB-ONLY:end without start on line {n}")
        skipping = False
        continue
    if not skipping: out.append(line)
if skipping: sys.exit(f"WEB-ONLY:start on line {opened} is never closed")
text = "\n".join(out)
for must_be_gone in [r"\brenderWork\b", r'id="p-work"', r'data-go="work"', r"\bpomoStart\b", r"\bptasks\b"]:
    if re.search(must_be_gone, text): sys.exit(f"web-only code left in the app page: {must_be_gone}")
(root / "app" / "assets" / "index.html").write_text(text, encoding="utf-8", newline="\n")
print(f"app/assets/index.html written: {len(src) - len(out)} web-only lines left out")
