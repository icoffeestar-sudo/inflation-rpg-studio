#!/usr/bin/env sh
set -eu

APP_HOME="$(CDPATH= cd -- "$(dirname -- "$0")" && pwd -P)"
GRADLE_USER_HOME="${GRADLE_USER_HOME:-$HOME/.gradle}"
WRAPPER_PROP="$APP_HOME/gradle/wrapper/gradle-wrapper.properties"

DIST_URL="$(sed -n 's/^distributionUrl=//p' "$WRAPPER_PROP" | sed 's/\\//g')"
ZIP_NAME="$(basename "$DIST_URL")"
DIST_DIR="$GRADLE_USER_HOME/wrapper/dists/${ZIP_NAME%.zip}"

if [ ! -x "$DIST_DIR/bin/gradle" ]; then
  mkdir -p "$DIST_DIR"
  curl -fsSL "$DIST_URL" -o "$GRADLE_USER_HOME/$ZIP_NAME"
  unzip -qo "$GRADLE_USER_HOME/$ZIP_NAME" -d "$GRADLE_USER_HOME/wrapper/dists"
  EXTRACTED="$(find "$GRADLE_USER_HOME/wrapper/dists" -maxdepth 2 -name gradle -type f | head -n 1)"
  if [ -n "$EXTRACTED" ]; then
    chmod +x "$EXTRACTED"
    exec "$EXTRACTED" "$@"
  fi
fi

exec "$DIST_DIR/bin/gradle" "$@"
