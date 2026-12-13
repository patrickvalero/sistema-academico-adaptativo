#!/bin/sh
set -eu
BASE_DIR="$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)"
MAVEN_USER_HOME="${MAVEN_USER_HOME:-$HOME/.m2}"
WRAPPER_VERSION="3.3.2"
WRAPPER_DIR="$MAVEN_USER_HOME/wrapper/dists/maven-wrapper-$WRAPPER_VERSION"
WRAPPER_JAR="$WRAPPER_DIR/maven-wrapper-$WRAPPER_VERSION.jar"
WRAPPER_URL="https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/$WRAPPER_VERSION/maven-wrapper-$WRAPPER_VERSION.jar"
mkdir -p "$WRAPPER_DIR"
if [ ! -f "$WRAPPER_JAR" ]; then
  if command -v curl >/dev/null 2>&1; then curl -fsSL "$WRAPPER_URL" -o "$WRAPPER_JAR"
  elif command -v wget >/dev/null 2>&1; then wget -q "$WRAPPER_URL" -O "$WRAPPER_JAR"
  else echo "Se necesita curl o wget para descargar Maven Wrapper." >&2; exit 1; fi
fi
exec java -Dmaven.multiModuleProjectDirectory="$BASE_DIR" -classpath "$WRAPPER_JAR" org.apache.maven.wrapper.MavenWrapperMain "$@"
