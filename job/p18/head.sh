. ./kit.sh; mkdir -p $O t seed; curl -LsSf https://astral.sh/uv/install.sh | sh >/dev/null 2>&1; export PATH=$HOME/.local/bin:$PATH; uv python install 3.15 3.12 >/dev/null 2>&1
for v in 15 12; do mkdir -p /tmp/b$v; ln -s $(uv python find 3.$v) /tmp/b$v/python3; /tmp/b$v/python3 --version; done
TP=$PWD/term.py; export NO_COLOR=1 J=$PWD
printf 'import os, random\nif os.environ.get("CARD_SEED"):\n    random.seed(int(os.environ["CARD_SEED"]))\n' > seed/sitecustomize.py; export PYTHONPATH=$PWD/seed CARD_SEED=${SEED:-53}
clean(){ sed -E 's#"/[^"]*/([a-z_0-9]+\.py)"#"\1"#; s#(/tmp|/home)/[^ ]*/t/v1[25]/[^/ ]*/#/home/ada/cards/#g'; }
# t <name> <program or "" = the one in the folder> <answers>: in its own folder, on both versions. cards.csv comes from $CSV. Called again with the same name it goes on with the files of the last run.
t(){ local v; echo; echo "#### $1 <$3> wrong: ${WRONG:-none}${CLOCK:+, clock $CLOCK}"; for v in 15 12; do d=t/v$v/$1; mkdir -p $d; [ -n "$2" ] && cp $2 $d/cards.py; [ -n "$CSV" ] && [ ! -f $d/cards.csv ] && cp $CSV $d/cards.csv
 (cd $d; PATH=/tmp/b$v:$PATH /usr/bin/python3 $TP ${SEC:-25} "$3" ${CLOCK:+faketime "$CLOCK"} python3 ${RUN:-cards.py} < /dev/null | clean > $J/o$v; [ $v = 15 ] && cp typed $J/typed.$1); done; cat o15; cmp -s o15 o12 && echo "= 3.12" || { echo "!! 3.12:"; diff o15 o12; }; }
f(){ echo "---- $2 ($1)"; cat t/v15/$1/$2; echo; cmp -s t/v15/$1/$2 t/v12/$1/$2 && echo "---- same in 3.12" || { echo "---- 3.12"; cat t/v12/$1/$2; }; }   # a file of a run
c(){ node -e 'const fs=require("fs");let s=fs.readFileSync(process.argv[1],"utf8");const r=(a,b)=>{if(!s.includes(a))throw "not found: "+a;s=s.replace(a,()=>b)};const fn=(n,t)=>{const i=s.indexOf("def "+n+"(");if(i<0)throw "no def "+n;let j=s.indexOf("\n\n\n",i);s=s.slice(0,i)+t+s.slice(j)};const before=(n,t)=>r("def "+n+"(",t+"\n\n\ndef "+n+"(");const L=(f,n)=>{const q=fs.readFileSync(f,"utf8");const i=q.indexOf("def "+n+"(");return q.slice(i,q.indexOf("\n\n\n",i))};eval(process.argv[3]);fs.writeFileSync(process.argv[2],s)' $2 $1.py "$3" || echo "FAILED $1"; }
x(){ cat > x_$1.py; echo; echo "#### x-$1"; cat x_$1.py; echo "---- out"; for v in 15 12; do /tmp/b$v/python3 x_$1.py 2>&1 | sed "s#\"[^\"]*x_$1.py\"#\"try.py\"#;s#[^ ]*/x_$1.py#try.py#;s#x_$1.py#try.py#" > y$v; done; cat y15; cmp -s y15 y12 && echo "---- same" || { echo "---- 3.12"; cat y12; }; }
screen(){ kit_start; kit_code; echo "export PATH=/tmp/b15:\$PATH PYTHONPATH=$PYTHONPATH CARD_SEED=$CARD_SEED; unset NO_COLOR; $RC" >> $K/bashrc; mkdir -p $D/cards; }
# pic <picture> <run of t whose folder and answers are used> <width> <height> <file:line> [command]
pic(){ rm -rf $D/cards; mkdir -p $D/cards; cp -r ${FROM:-t/v15/$2}/. $D/cards/; rm -f $D/cards/typed; rm -rf $D/cards/__pycache__; [ -n "$FRESH" ] && rm -f $D/cards/progress.json; ide_open ${OPEN:-$D/cards} $3 $4 "${5:-cards.py}"; UP=${UP:-0} ide_term; typ "${6:-python3 cards.py}"; key Return 1.5; IFS='|' read -ra A <<< "$(cat typed.$2)"; for a in "${A[@]}"; do if [ "$a" = '^C' ]; then key ctrl+c 0.6; else [ "$a" = - ] || typ "$a"; key Return 0.6; fi; done; sleep 0.5; snap $1; ide_close; }
e(){ node $J/ed.js "$@"; }
# td <name> <folder with the program or ""> <answers> [command]: like t, with all files of a folder; files of an earlier run with the same name stay
td(){ if [ -n "$2" ]; then for v in 15 12; do mkdir -p t/v$v/$1; cp -r $2/. t/v$v/$1/; done; fi; RUN="${4:-cards.py}" t "$1" "" "$3"; }
# tf <name> <file>: run one file of the folder, without a terminal, on both versions
tf(){ echo; echo "#### $1: python3 $2"; for v in 15 12; do (cd t/v$v/$1; /tmp/b$v/python3 $2 2>&1 | clean > $J/y$v); done; cat y15; cmp -s y15 y12 && echo "---- same" || { echo "---- 3.12"; cat y12; }; }
