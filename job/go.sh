. ./kit.sh; mkdir -p $O; java -version 2>&1
mkdir -p t; cd t
good='void main() {
    IO.println("Chain & Spoke");
    IO.println("Receipt 118");
}'
r(){ local n=$1; mkdir -p $n; [ -n "$2" ] && printf '%s\n' "$2" > $n/Till.java; shift 2; echo; echo "#### $n> $*"; (cd $n; [ -f Till.java ] && cat Till.java; echo "----"; "$@" 2>&1; echo "exit $?"); }
R="java Till.java"
r good "$good" $R
r semi "${good/;/}" $R
r quote "${good/Spoke\"/Spoke}" $R
r paren "${good/Spoke\")/Spoke\"}" $R
r brace "$(echo "$good" | head -3)" $R
r openbrace "${good/ \{/}" $R
r upper "${good/println/Println}" $R
r lowerio "${good/IO./io.}" $R
r typo "${good/println/printn}" $R
r bigmain "${good/main/Main}" $R
r bigvoid "${good/void/Void}" $R
r noquotes "${good/\"Receipt 118\"/Receipt 118}" $R
r curly "${good/\"Chain & Spoke\"/“Chain & Spoke”}" $R
r single "${good/\"Chain & Spoke\"/\'Chain & Spoke\'}" $R
r empty " " $R
r two 'void main() { IO.println("Chain & Spoke"); IO.println("Receipt 118"); }' $R
r own 'void main() {
    IO.println("Bikes by Ada");
    IO.println("Receipt 1");
}' $R
r solution 'void main() {
    IO.println("Chain & Spoke");
    IO.println("Receipt 118");
    IO.println("");
    IO.println("Thank you, ride safely!");
}' $R
r nofile "" $R
r noending "$good" java Till
r nospace "$good" javaTill.java
r wrongname "" true; echo "$good" > wrongname/Till.java.txt; r wrongname "" $R; r wrongname "" ls
r lowname "$good" java till.java
r javac "$good" ls; (cd javac; java Till.java; ls)
echo "#### time"; (cd good; time java Till.java)
echo "#### java 21"; docker run --rm -v $PWD/good:/w -w /w eclipse-temurin:21-jdk java Till.java 2>&1 | grep -v -i pull; docker run --rm eclipse-temurin:21-jdk java -version 2>&1
cd ..; kit_start; kit_code
mkdir -p $D/till; cp t/good/Till.java $D/till/
TREE=1 ide run-linux $D/till Till.java 'java Till.java' 760 520 30
cp -r t/semi/Till.java $D/till/; ide semi-linux $D/till Till.java:2 'java Till.java' 760 560 30
exit 0
