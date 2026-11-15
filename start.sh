#!/bin/bash

./gradlew :beidou-bot:shadowJar --configuration-cache shadowJar

java -jar build/libs/Beidou-*.jar --token "$DISCORD_TOKEN"