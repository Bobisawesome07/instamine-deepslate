# instamine-deepslate

A NeoForge mod for Minecraft 1.21.1 that makes deepslate break at the same speed as stone.

It only affects deepslate, and it still respects the correct tool requirement.

## Requirements

- Java 21
- Gradle (use the included wrapper)

## Build

```bash
./gradlew build
```

The compiled jar will be in `build/libs/`.

## Run in dev

```bash
./gradlew runClient
```

You can also use `runServer` for a local server.

## Project layout

- `src/main/java/` - mod source code
- `src/main/resources/` - resources, mixins, and language files
- `run/` - local development game directory
