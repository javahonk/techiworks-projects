. ./kit.sh
java -version 2>&1 | head -1; nproc; mkdir -p /tmp/demo/interview; cd /tmp/demo/interview; unzip -q $JOB/8622-project.zip; ls | tr "\n" " "; echo; mkdir -p /tmp/err
for f in *.java; do c=${f%.java}; [ $c = WhichGc ] && continue
echo "== $c"; timeout 100 java $f 2>/tmp/err/x; r=$?; [ $r = 0 ] || { echo "EXIT $r"; tail -8 /tmp/err/x | cut -c1-500; }; echo "=="; done
echo "== gcs"; for o in Serial Parallel G1 Z Shenandoah; do echo "-XX:+Use${o}GC"; java -XX:+Use${o}GC WhichGc.java 2>&1 | sed 's/^/  /' | head -6; done; echo "=="
echo "== WhichGc"; java -XX:+UseG1GC WhichGc.java; echo "=="
echo "== small"; for m in "1 1g" "2 2g"; do set -- $m; echo "$1 processor(s), $2 of memory"; docker run --rm --cpus $1 -m $2 -v "$PWD:/w" -w /w eclipse-temurin:25 java WhichGc.java 2>/dev/null | sed 's/^/  /'; done; echo "=="
docker run --rm eclipse-temurin:25 java -version 2>&1 | head -1
[ -f $JOB/shots.sh ] || exit 0
echo "#### pictures"; kit_start; kit_code; D=/tmp/demo/interview; . $JOB/shots.sh; term_save terminal; say end; exit 0
