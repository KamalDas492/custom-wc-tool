#!/bin/bash

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
SRC="$SCRIPT_DIR/src/CustomWC.java"
DEST="$SCRIPT_DIR/bin"
RESOURCES="$SCRIPT_DIR/resources"

if [ ! -f "$DEST/CustomWC.class" ] ||  [ "$SRC" -nt "$DEST/CustomWC.class" ]; then
	mkdir -p "$DEST"
	javac -d "$DEST" "$SRC"
	if [ $? -ne 0 ]; then
		echo "Compilation failed"
		exit 1
	fi
fi

java -cp "$DEST" CustomWC "$RESOURCES" "$@"

#echo "java -cp "$DEST" CustomWC "$RESOURCES" "$@""

