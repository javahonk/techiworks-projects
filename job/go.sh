for j in p18; do mkdir -p out/$j; echo "== $j $(date +%M:%S)"; (cd $j; bash go.sh > ../out/$j/log.txt 2>&1); cp -r $j/out/. out/$j/ 2>/dev/null; done; echo "== end $(date +%M:%S)"; exit 0
