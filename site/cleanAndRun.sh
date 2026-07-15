#!/bin/bash

if [ "$(basename "$PWD")" = "site" ]; then
     pwd
     cd ..
     rm -rf build .kotlin .gradle site/.gradle site/.kotlin site/build site/.kobweb/server
     ./gradlew --stop
     ./gradlew clean build
     cd site
     kobweb run
 else
     echo "Current folder is not site — it is: $(basename "$PWD")"
fi