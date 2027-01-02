set -u; W="$PWD"; n(){ docker run --rm -v "$W:/w" -w /w node:$1 node "${@:2}" 2>&1; }
for v in 26.0.0 26.1.0 26.15.1 24.24.0; do docker pull -q node:$v >/dev/null; done
for j in 25 25.0.1_8-jdk; do docker pull -q eclipse-temurin:$j >/dev/null; done; docker pull -q python:3.15-slim >/dev/null; docker pull -q postgres:18 >/dev/null
date -u
echo "##### SAVE 26.0.0"; n 26.0.0 0-save.mjs; cat appointment.json; cp appointment.json out/ 2>/dev/null || { mkdir -p out; cp appointment.json out/; }
for v in 26.0.0 26.1.0 26.15.1; do echo "##### READ $v"; n $v 1-read.mjs; done
echo "##### SAVE 26.15.1 then read"; cp appointment.json old.json; n 26.15.1 0-save.mjs; cat appointment.json; n 26.15.1 1-read.mjs; cp old.json appointment.json
echo "##### OPTIONS 26.15.1"; n 26.15.1 2-options.mjs
echo "##### MONTHS 26.15.1"; n 26.15.1 3-months.mjs
echo "##### TRAPS 26.15.1"; n 26.15.1 4-traps.mjs
echo "##### NODE24"; n 24.24.0 4-traps.mjs | head -8; n 24.24.0 -p "process.versions.tz+' '+typeof Temporal"
echo "##### STACK"; n 26.15.1 -e "Temporal.ZonedDateTime.from('2027-01-15T09:00:00-08:00[America/Vancouver]')"
echo "##### JAVA"; for j in 25.0.1_8-jdk 25; do docker run --rm -v "$W:/w" -w /w eclipse-temurin:$j java Read.java 2>&1; done
echo "##### PYTHON"; docker run --rm python:3.15-slim python -c "
import sys,datetime as d
print(sys.version.split()[0])
try: print(d.datetime.fromisoformat('2027-01-15T09:00:00-08:00[America/Vancouver]'))
except Exception as e: print(repr(e))"
echo "##### POSTGRES"; docker run -d --name pg -e POSTGRES_PASSWORD=x postgres:18 >/dev/null; sleep 12; docker exec pg psql -U postgres -tA -c "show server_version" -c "select timestamptz '2027-01-15T09:00:00-08:00[America/Vancouver]'" 2>&1
echo "##### CHROME"; google-chrome --version
printf '<pre id=o></pre><script>let r;const S="2027-01-15T09:00:00-08:00[America/Vancouver]";try{r=String(Temporal.ZonedDateTime.from(S))}catch(e){r=String(e)}document.getElementById("o").textContent=r+"\\n"+Temporal.ZonedDateTime.from(S,{offset:"prefer"})</script>' > c.html
google-chrome --headless --no-sandbox --dump-dom "file://$W/c.html" 2>/dev/null | head -2
echo "##### HAVANA at 17:00 UTC"; n 26.15.1 havana.mjs; docker run --rm eclipse-temurin:25 sh -c 'echo "System.out.println(java.time.Instant.parse(\"2027-01-02T17:00:00Z\").atZone(java.time.ZoneId.of(\"America/Havana\")));" | jshell -s -'
echo "##### ALL RULES"; for v in 26.0.0 26.1.0 26.5.0 26.8.0 26.10.0 26.12.0 26.13.0 26.14.0 26.15.1; do n $v -p "process.versions.node+' '+process.versions.tz" | tail -1; done
