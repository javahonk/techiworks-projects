#!/bin/bash
# second round: web.xml on Tomcat, JSF with PrimeFaces, FIX
set +e
R=$PWD; mkdir -p out; M="mvn -B -ntp -q"; t(){ echo; echo "#### $1"; }
(cd jsf; t jsf2-build; $M package 2>&1 | tail -20
 mkdir -p /tmp/jsfw && cp target/shop.war /tmp/jsfw/
 docker run -d --name jsf -p 8080:8080 -v /tmp/jsfw:/usr/local/tomcat/webapps tomcat:11-jdk25 >/dev/null; sleep 16
 npm init -y >/dev/null; PUPPETEER_SKIP_DOWNLOAD=1 npm i puppeteer-core >/dev/null 2>&1
 node drive.js $R/out 2>&1; t jsf2-server; docker logs jsf 2>&1 | grep -E 'target of|SEVERE' | head)
exit 0
