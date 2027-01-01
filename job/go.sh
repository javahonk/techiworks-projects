cd b
for d in *; do cd $d; C=$(cat run.txt); if ! javac -nowarn -d o *.java > c.txt 2>&1; then echo "### $d COMPILE $C: $(grep -m2 error c.txt | tr '\n' ' ')"; else timeout 8 java -Djava.awt.headless=true -cp o $C > r.txt 2>&1 < /dev/null; echo "### $d EXIT $? $C"; head -c 1500 r.txt; echo; fi; cd ..; done
cd ..; mkdir q; cd q; printf 'class Hello {\n    public static void main(String[] args) {\n        System.out.println("Hello from a file without a name");\n    }\n}\n' > .java; javac .java; echo "== javac .java: $?"; java Hello
cat > Slp.java <<'X'
class Slp { public static void main(String[] a) throws Exception { System.out.println(Thread.getAllStackTraces().keySet()); Thread.sleep(20000); } }
X
javac Slp.java; java Slp & sleep 3; jcmd $! Thread.print | grep -E 'GC|G1'; java -XX:+UseSerialGC Slp & sleep 3; jcmd $! Thread.print | grep -E 'GC|G1|VM Thread'
cat > Kw.java <<'X'
class Kw { interface I { final void a(); } class C { final C() {} } int _ = 1; }
X
javac Kw.java
