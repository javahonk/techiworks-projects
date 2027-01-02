. ./kit.sh; kit_start; kit_code; cp -r coherence-bytes $D/; cd $D/coherence-bytes; timeout 150 mvn -q -B compile exec:java > $D/c.log 2>&1; echo "exit $?"; grep -vE 'Interrupted|Warning' $D/c.log | cut -c1-420 | head -50
UP=2 ide 11072-coherence-byte-array $D/coherence-bytes src/main/java/shop/ByteCache.java:42 'mvn -q compile exec:java | grep -vE "Coherence|Copyright|Edition"' 980 620 90
X=$(find ~/.m2 -name "coherence-26.10.jar"); unzip -p $X coherence-cache-config.xml | grep -A3 -E "<cache-name>|profile" | head -60
say end; exit 0
