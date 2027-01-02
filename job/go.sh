W=$PWD; mkdir un; (cd un; unzip -q ../p.zip; node --version; for f in 1-read 2-options 3-months 4-traps; do echo "## $f"; node $f.mjs; echo "[end $?]"; done
echo "## docker save"; docker run --rm -v "$PWD:/w" -w /w node:26.0.0 node 0-save.mjs 2>/dev/null; cat appointment.json)
cat > b.html <<'H'
<pre id=o></pre><script>const o=[],S="2027-01-15T09:00:00-08:00[America/Vancouver]",N="2027-11-07T01:30:00-05:00[America/New_York]";
for(const s of [S,N])for(const offset of [undefined,"reject","use","ignore","prefer"]){let r;try{r=String(Temporal.ZonedDateTime.from(s,offset?{offset}:{}))}catch(e){r=String(e)}o.push(offset+" => "+r)}
try{o.push("Havana "+Temporal.Instant.from("2027-01-02T17:00Z").toZonedDateTimeISO("America/Havana"))}catch(e){o.push(String(e))}
document.getElementById("o").textContent=o.join("\n");document.title=o.join(" || ")</script>
H
echo "## chrome"; google-chrome --version; google-chrome --headless --no-sandbox --dump-dom "file://$W/b.html" 2>/dev/null | head -14
echo "## firefox"; firefox --version; (geckodriver --port 4444 >/dev/null 2>&1 &); sleep 3
python3 -m http.server 8000 >/dev/null 2>&1 & sleep 1
S=$(curl -s -XPOST localhost:4444/session -d '{"capabilities":{"alwaysMatch":{"moz:firefoxOptions":{"args":["-headless"]}}}}' | python3 -c 'import json,sys;print(json.load(sys.stdin)["value"]["sessionId"])')
curl -s -XPOST localhost:4444/session/$S/url -d '{"url":"http://localhost:8000/b.html"}'; curl -s localhost:4444/session/$S/title | python3 -c 'import json,sys;print(json.load(sys.stdin)["value"].replace(" || ","\n"))'; curl -s -XDELETE localhost:4444/session/$S
echo "## edge"; microsoft-edge --version
