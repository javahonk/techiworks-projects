mkdir un; /c/Windows/System32/tar.exe -xf p.zip -C un; cd un; ls; uname; node --version; node -p process.versions.tz
for f in 1-read 2-options 3-months 4-traps 0-save 1-read; do echo "## $f"; node $f.mjs; echo "[end $?]"; done
