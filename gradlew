#!/bin/sh
APP_HOME=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
DIST_URL="https://services.gradle.org/distributions/gradle-9.2.1-bin.zip"
CACHE="${GRADLE_USER_HOME:-$HOME/.gradle}/wrapper/dists/gradle-9.2.1-bin/local"
if [ ! -x "$CACHE/gradle-9.2.1/bin/gradle" ]; then
  mkdir -p "$CACHE"
  ZIP="$CACHE/gradle.zip"
  if command -v curl >/dev/null 2>&1; then curl -fL "$DIST_URL" -o "$ZIP" || exit 1
  elif command -v wget >/dev/null 2>&1; then wget "$DIST_URL" -O "$ZIP" || exit 1
  else echo "Install Gradle 9.2.1 or curl/wget." >&2; exit 1
  fi
  unzip -q "$ZIP" -d "$CACHE" || exit 1
  rm -f "$ZIP"
fi
exec "$CACHE/gradle-9.2.1/bin/gradle" "$@"
