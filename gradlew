#!/usr/bin/env sh
set -eu

GRADLE_VERSION="8.8"
ROOT_DIR=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
BOOT_DIR="$ROOT_DIR/.gradle-bootstrap"
GRADLE_HOME="$BOOT_DIR/gradle-$GRADLE_VERSION"
ZIP_PATH="$BOOT_DIR/gradle-$GRADLE_VERSION-bin.zip"
DIST_URL="https://services.gradle.org/distributions/gradle-$GRADLE_VERSION-bin.zip"

if [ ! -x "$GRADLE_HOME/bin/gradle" ]; then
    echo "[Constant Autosave] Gradle $GRADLE_VERSION not found. Downloading it once..."
    mkdir -p "$BOOT_DIR"

    if command -v curl >/dev/null 2>&1; then
        curl -fL "$DIST_URL" -o "$ZIP_PATH"
    elif command -v wget >/dev/null 2>&1; then
        wget "$DIST_URL" -O "$ZIP_PATH"
    else
        echo "Error: curl or wget is required to download Gradle." >&2
        exit 1
    fi

    if ! command -v unzip >/dev/null 2>&1; then
        echo "Error: unzip is required to extract Gradle." >&2
        exit 1
    fi

    unzip -q -o "$ZIP_PATH" -d "$BOOT_DIR"
    rm -f "$ZIP_PATH"
fi

exec "$GRADLE_HOME/bin/gradle" "$@"
