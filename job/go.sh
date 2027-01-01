R=$PWD; unset JAVA_TOOL_OPTIONS
java -version 2>&1 | head -1
one() { # kind dir classpath
 cd $R/$1/$2; C=$(cat run.txt); javac -nowarn -cp "$3" -d o *.java > c.txt 2>&1; E=$?
 if [ $E != 0 ]; then echo "@@@ $2 COMPILE $E"; grep -v '^Note' c.txt; else
 echo "@@@ $2 $1"; timeout 8 java -Djava.awt.headless=true -cp "o:.:$3" $C > r.txt 2>&1 < /dev/null; E=$?; head -c 2500 r.txt; echo; echo "@@end $E"; fi; }
cd $R; for d in $(ls run); do cd $R; printf 'Hello from the file\nsecond line\n' > run/$d/example.txt; cp run/$d/example.txt run/$d/example.bin; echo 'greeting=Hello, world!' > run/$d/MessagesBundle.properties; echo 'greeting=Bonjour' > run/$d/MessagesBundle_fr_FR.properties; one run $d ""; done
cd $R; for d in $(ls ce); do cd $R/ce/$d; echo "@@@ $d CE"; javac Main.java 2>&1; echo "@@end 0"; done
cd $R/fixkey; javac *.java; echo "== solved"; java LostKeySolved
