. ./kit.sh; mkdir -p $O t; curl -LsSf https://astral.sh/uv/install.sh | sh >/dev/null 2>&1; export PATH=$HOME/.local/bin:$PATH; uv python install 3.15 3.12 >/dev/null 2>&1
for v in 15 12; do mkdir -p /tmp/b$v; ln -s $(uv python find 3.$v) /tmp/b$v/python3; /tmp/b$v/python3 --version; done
TP=$PWD/term.py; export NO_COLOR=1
# t <name> <program> <answers, ~ = space>
t(){ mkdir -p t/$1; cp $2 t/$1/cards.py; echo; echo "#### $1 <$3>"; (cd t/$1; PATH=/tmp/b15:$PATH /usr/bin/python3 $TP 15 "${3//\~/ }" python3 cards.py < /dev/null | sed 's#"/[^"]*/cards.py"#"cards.py"#' | tee o15; PATH=/tmp/b12:$PATH /usr/bin/python3 $TP 15 "${3//\~/ }" python3 cards.py < /dev/null | sed 's#"/[^"]*/cards.py"#"cards.py"#' > o12; cmp -s o15 o12 && echo "= 3.12" || { echo "!! 3.12:"; cat o12; }); }
# c <name> <base> <node code on s>
c(){ node -e 'const fs=require("fs");let s=fs.readFileSync(process.argv[1],"utf8");const r=(a,b)=>{if(!s.includes(a))throw "not found: "+a;s=s.replace(a,()=>b)};eval(process.argv[3]);fs.writeFileSync(process.argv[2],s)' $2 $1.py "$3"; }
e(){ echo; echo "#### $1"; echo "$1" > e.py; /tmp/b15/python3 e.py 2>&1 | tail -${2:-1}; }
echo "## lesson 2"
c s21 L1.py 'r("input(\"Think","answer = input(\"Think");s+="print(answer)\n"'; cat s21.py; t s21 s21.py 'the bill'; t s21e s21.py '-'
c s22 s21.py 'r("print(answer)","print(f\"You said: {answer}\")")'; t s22 s22.py 'the bill'
c s23 s22.py 'r("print(\"la cuenta\")","word = \"la cuenta\"\nmeaning = \"the bill\"\nprint(word)");r("print(\"the bill\")","print(meaning)")'; cat s23.py; t s23 s23.py 'the bill'
t L2 L2.py 'Ada|the bill'; t L2b L2.py 'Ada|the menu'; t L2num L2.py '7|42'; t L2none L2.py '-|-'
c nof L2.py 'r("print(f\"Hola","print(\"Hola")'; t nof nof.py 'Ada|the bill'
c quoted L2.py 'r("print(word)","print(\"word\")")'; t quoted quoted.py 'Ada|the bill'
c wordname L2.py 'r("print(word)","print(wrod)")'; t wordname wordname.py 'Ada|the bill'
c early L2.py 'r("name = input(\"Your name: \")\nprint(f\"Hola, {name}!\")","print(f\"Hola, {name}!\")\nname = input(\"Your name: \")")'; t early early.py 'Ada|the bill'
c capital L2.py 'r("print(word)","print(Word)")'; t capital capital.py 'Ada|the bill'
c turned L2.py 'r("word = \"la cuenta\"","\"la cuenta\" = word")'; t turned turned.py 'Ada|the bill'
c spacename L2.py 'r("meaning = \"the bill\"","the meaning = \"the bill\"")'; t spacename spacename.py 'Ada|the bill'
c twice L2.py 'r("print(word)","word = \"el billete\"\nprint(word)")'; t twice twice.py 'Ada|the bill'
c sol2 L2.py 's+="\ncity = input(\"Where do you want to go: \")\nprint(f\"Buen viaje, {name}! See you in {city}.\")\n"'; t sol2 sol2.py 'Ada|the bill|Madrid'
e 'word = "la cuenta"; copy = word; word = "el billete"; print(copy)'; e 'name = "Ada"; print("Hola, {name}!")'; e 'name = "Ada"; print(f"Hola, name!")'; e 'name = "Ada"; print(name * 2)'
echo; echo "## lesson 3"
c s31 L2.py 'r("print(f\"You said: {answer}\")\nprint(f\"The card: {meaning}\")","if answer == meaning:\n    print(\"Right!\")")'; cat s31.py; for a in 'the bill' 'the menu' 'The Bill' 'the bill~'; do t "s31 $a" s31.py "Ada|$a" ; done
c s32 s31.py 's+="else:\n    print(f\"Not quite. The card: {meaning}\")\n"'; t s32 s32.py 'Ada|The Bill'; t s32m s32.py 'Ada|the menu'
for a in 'the bill' 'The Bill~' '~~THE BILL' 'the menu' '-' 'bill' 'the~~bill' 'the bill.'; do t "L3 $a" L3.py "Ada|$a"; done
c or3 L3.py 'r("if guess == meaning:","if guess == \"the bill\" or \"bill\":")'; for a in 'the bill' 'bill' 'a banana' '-'; do t "or3 $a" or3.py "Ada|$a"; done
c in3 L3.py 'r("if guess == meaning:","if guess in (\"the bill\", \"bill\", \"the check\"):")'; for a in 'bill' 'The Check' 'a banana'; do t "in3 $a" in3.py "Ada|$a"; done
c one L3.py 'r("guess == meaning","guess = meaning")'; t one one.py 'Ada|the bill'
c colon L3.py 'r("if guess == meaning:","if guess == meaning")'; t colon colon.py 'Ada|the bill'
c noindent L3.py 'r("    print(\"Right!\")","print(\"Right!\")")'; t noindent noindent.py 'Ada|the bill'
c nocall L3.py 'r(".lower()",".lower")'; t nocall nocall.py 'Ada|the bill'
c lost L3.py 'r("guess = answer.strip().lower()","guess = answer\nguess.strip().lower()")'; t lost lost.py 'Ada|The Bill'
c outside L3.py 's+="print(\"Well done!\")\n"'; t outside outside.py 'Ada|the menu'
c spaces L3.py 'r("    print(\"Right!\")","    print(\"Right!\")\n   print(\"Well done!\")")'; t spaces spaces.py 'Ada|the bill'
c sol3 L3.py 'r("if guess == meaning:","if guess in (\"the bill\", \"bill\", \"the check\"):");r("elif guess == \"\":","elif guess == word:\n    print(\"That is the Spanish word. I want the English one.\")\nelif guess == \"\":")'; t sol3 sol3.py 'Ada|La Cuenta'; t sol3b sol3.py 'Ada|the check'
e 'print("the bill " == "the bill")'; e 'print("The bill".lower() == "the bill")'; e 'print(" the  bill ".strip() == "the bill")'; e 'print("Tea" < "apple")'
echo; echo "## lesson 4"
t L4 L4.py 'Ada|the bill|the note|the exit|5'; t L4all L4.py 'Ada|the bill|the ticket|the exit|5'; t L4none L4.py 'Ada|-|-|-|5'; t L4one L4.py 'Ada|the bill|x|y|0'; t L4ten L4.py 'Ada|the bill|the note|the exit|ten'; t L4half L4.py 'Ada|the bill|the note|the exit|2.5'; t L4space L4.py 'Ada|the bill|the note|the exit|~5~'
c noint L4.py 'r("int(input(\"New words a day: \"))","input(\"New words a day: \")")'; t noint noint.py 'Ada|the bill|the note|the exit|5'
c plus L4.py 'r("print(f\"{points} of 3 right, {percent} %\")","print(points + \" of 3 right\")")'; t plus plus.py 'Ada|the bill|the note|the exit'
c plus2 L4.py 'r("print(f\"{points} of 3 right, {percent} %\")","print(\"Right: \" + points)")'; t plus2 plus2.py 'Ada|the bill|the note|the exit'
c reset L4.py 'r("print(\"la salida\")","points = 0\nprint(\"la salida\")")'; t reset reset.py 'Ada|the bill|the ticket|the exit|5'
c nozero L4.py 'r("points = 0\n\n","")'; t nozero nozero.py 'Ada|the bill|the note|the exit|5'
c eqplus L4.py 's=s.split("points += 1").join("points =+ 1")'; t eqplus eqplus.py 'Ada|the bill|the ticket|the exit|5'
c outpt L4.py 'r("    points += 1\nelse:\n    print(\"Not quite. The card: the bill\")","else:\n    print(\"Not quite. The card: the bill\")\npoints += 1")'; t outpt outpt.py 'Ada|-|-|-|5'
c noround L4.py 'r("round(points / 3 * 100)","points / 3 * 100")'; t noround noround.py 'Ada|the bill|the note|the exit|5'
c sol4 L4.py 'r("print(f\"In 30 days: {daily * 30} words\")","goal = int(input(\"Words for the trip: \"))\nprint(f\"Days until then: {goal / daily}\")\nprint(f\"Full weeks: {goal // daily // 7}\")")'; t sol4 sol4.py 'Ada|the bill|the note|the exit|5|300'; t sol4z sol4.py 'Ada|the bill|the note|the exit|0|300'
for x in 'print("5" * 30)' 'print(5 * 30)' 'print(int("5") * 30)' 'print("1" + "1")' 'print(1 + 1)' 'print(7 / 2)' 'print(7 // 2)' 'print(7 % 2)' 'print(2 / 3 * 100)' 'print(round(2 / 3 * 100))' 'print(round(2.5))' 'print(round(3.5))' 'print(6 / 2)' 'print(int(6.9))' 'print(type(input))' 'print("Right: " + str(2))' 'print("Right:", 2)' 'print(0.1 + 0.2)' 'print(int("2.5"))' 'print(int("five"))' 'print(float("2.5"))'; do e "$x"; done
kit_start; kit_code; echo 'export PATH=/tmp/b15:$PATH; unset NO_COLOR' >> $K/bashrc; mkdir -p $D/cards
TREE=
pic(){ cp $2 $D/cards/cards.py; ide_open $D/cards $3 $4 cards.py; UP=${UP:-0} ide_term; typ 'python3 cards.py'; key Return 1.2; IFS='|' read -ra A <<< "$5"; for a in "${A[@]}"; do [ "$a" = - ] || typ "$a"; key Return 0.9; done; snap $1; ide_close; }
pic l2-run L2.py 620 640 'Ada|the bill'; pic l2-nof nof.py 620 640 'Ada|the bill'; UP=2; pic l3-right L3.py 660 760 'Ada|The Bill'; pic l3-or or3.py 660 760 'Ada|a banana'; UP=4; pic l4-run L4.py 660 900 'Ada|the bill|the note|the exit|5'; pic l4-noint noint.py 660 900 'Ada|the bill|the note|the exit|5'
say end; exit 0
