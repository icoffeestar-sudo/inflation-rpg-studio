#!/usr/bin/env sh
set -eu

APP_HOME="$(CDPATH= cd -- "$(dirname -- "$0")" && pwd -P)"
GRADLE_USER_HOME="${GRADLE_USER_HOME:-$HOME/.gradle}"
WRAPPER_PROP="$APP_HOME/gradle/wrapper/gradle-wrapper.properties"

DIST_URL="$(sed -n 's/^distributionUrl=//p' "$WRAPPER_PROP" | sed 's/\\//g')"
ZIP_NAME="$(basename "$DIST_URL")"
DIST_ROOT="$GRADLE_USER_HOME/wrapper/dists/${ZIP_NAME%.zip}"
ZIP_PATH="$GRADLE_USER_HOME/$ZIP_NAME"

GRADLE_BIN="$(find "$DIST_ROOT" -path '*/bin/gradle' -type f 2>/dev/null | head -n 1 || true)"

if [ -z "$GRADLE_BIN" ]; then
  mkdir -p "$DIST_ROOT"
  curl -fsSL "$DIST_URL" -o "$ZIP_PATH"
  unzip -qo "$ZIP_PATH" -d "$DIST_ROOT"
  GRADLE_BIN="$(find "$DIST_ROOT" -path '*/bin/gradle' -type f | head -n 1)"
fi

chmod +x "$GRADLE_BIN"
exec "$GRADLE_BIN" "$@"
