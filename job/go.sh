J11=$JAVA_HOME_11_X64; J17=$JAVA_HOME_17_X64; J21=$JAVA_HOME_21_X64; J25=$JAVA_HOME
r(){ echo; echo "#### $1"; shift; "$@" 2>&1; echo "exit $?"; }
node mk.js
r "ReceiptOld on 11" $J11/bin/java ReceiptOld.java
r "Voucher on 17" $J17/bin/java Voucher17.java
r "Voucher on 25" $J25/bin/java Voucher25.java
mkdir g; $J17/bin/javac -g -d g Address.java; r "Address -g on 17" $J17/bin/java -cp g Address
mkdir pv; $J17/bin/javac --enable-preview --release 17 -d pv PreviewSwitch.java; r "preview class on 25" $J25/bin/java --enable-preview -cp pv PreviewSwitch
docker run --rm -v $PWD:/w -w /w eclipse-temurin:8-jdk sh -c 'java -version; mkdir /tmp/o; javac -d /tmp/o ReceiptOld.java && java -cp /tmp/o ReceiptOld' > e8.txt 2>&1; echo; echo "#### ReceiptOld on 8"; cat e8.txt
. ./kit.sh; kit_start; kit_code redhat.java
mkdir -p /tmp/demo/shop; cp Payments.java Receipt17.java FinalSwitch.java /tmp/demo/shop
cat > /tmp/kit/env <<X
X
export PATH=$J17/bin:$PATH JAVA_HOME=$J25
sed -i "1i export PATH=$J17/bin:\$PATH" /tmp/kit/bashrc
SET='"java.jdt.ls.java.home":"'$J25'","java.configuration.runtimes":[{"name":"JavaSE-25","path":"'$J25'","default":true}],"java.help.showReleaseNotes":false,"java.help.firstView":"none","java.server.launchMode":"Standard","redhat.telemetry.enabled":false,' BOOT=40 
export SET BOOT
ide_open /tmp/demo/shop 760 560 Payments.java:7; sleep 25; key ctrl+alt+p 2; key ctrl+alt+n 0.3; snap sealed-error; ide_close
BOOT=8; ide_open /tmp/demo/shop 760 640 Receipt17.java:10; ide_term; ide_run 'java -version 2>&1 | head -1' 20; ide_run 'java Receipt17.java' 40; snap receipt-run; ide_close
ls -la out; exit 0
