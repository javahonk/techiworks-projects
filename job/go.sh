#!/bin/bash
# Smoke test after a change of main: main is cloned as a reader does it, three projects are built from their place there.
git clone -q --depth 1 https://github.com/javahonk/techiworks-projects.git r && cd r || exit 1
git log -1 --format='main is %h %s'; ls
bad=0; for d in tutorials/spring-boot-4/06-settings-outside-the-code examples/java/create-pdf-with-openpdf examples/javascript-react/react-with-spring-boot; do
  m=mvn; [ -f $d/mvnw ] && m=./mvnw; (cd $d && $m -B -ntp -q verify > /tmp/b.txt 2>&1) && echo "OK $d" || { echo "FAIL $d"; tail -20 /tmp/b.txt; bad=1; }; done
(cd examples/java/create-pdf-with-openpdf && mvn -B -q compile exec:java && ls -l price-list.pdf) || bad=1
exit $bad
