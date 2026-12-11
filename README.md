# Passable Leaves

Passable leaves for Minecraft 1.7.10 on the GT New Horizons stack.

Players and mobs walk through leaves. Leaves slow movement, cushion falls so there is no fall damage, and play the grass footstep sound. Implemented as a small Mixin on `Block#getCollisionBoundingBoxFromPool`.

## Build

```bash
./gradlew build
```

The jar is written to `build/libs/`.

## License

See `LICENSE`.
