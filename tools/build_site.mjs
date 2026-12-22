// Makes the published copy of web/ in _site/: same page with the CSS and JS minified (web/ stays readable).
//   npm install --no-save esbuild@0.28.2 && node tools/build_site.mjs
import { transform } from "esbuild";
import { cpSync, mkdirSync, readFileSync, rmSync, writeFileSync } from "node:fs";

rmSync("_site", { recursive: true, force: true }); mkdirSync("_site");
for (const f of ["fonts", "icons", "manifest.webmanifest", "sw.js"]) cpSync("web/" + f, "_site/" + f, { recursive: true });

const src = readFileSync("web/index.html", "utf8");
const m = src.match(/^([\s\S]*?<style>)([\s\S]*?)(<\/style>[\s\S]*?<script>)([\s\S]*?)(<\/script>[\s\S]*)$/);
if (!m || m[5].includes("<script")) throw new Error("web/index.html should have one <style> and one <script>");
const css = (await transform(m[2], { loader: "css", minify: true })).code;
const js = (await transform(m[4], { loader: "js", minify: true, charset: "utf8" })).code;
const html = t => t.replace(/<!--[\s\S]*?-->/g, "").replace(/\n\s+/g, "\n");
const out = html(m[1]) + css.trim() + html(m[3]) + js.trim() + m[5];
writeFileSync("_site/index.html", out);
console.log(`index.html ${Math.round(src.length / 1024)} KB -> ${Math.round(out.length / 1024)} KB`);
