#!/bin/sh
cd "$(dirname "$0")/.." || exit 1
exec java -jar lib/asm-1.0.0.jar "$@"
