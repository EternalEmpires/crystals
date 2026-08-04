# Crystals

Crystals is a secondary currency for [Eternal Empires](https://eternalempires.net), tracked separately from [economy](https://github.com/eternalempires/economy)'s regular balance — commonly used for premium/donation-granted currency rather than money players earn through gameplay. Unlike Economy, every command here is a staff/admin operation on another player's balance; there's no player-facing way to spend or transfer crystals within this plugin itself, that's left to whatever shop or reward system consumes the API.

## What it does

Each player has a `CrystalsPlayer` tracking a single `long` balance. Staff can set, add to, remove from, or look up any player's balance. `takeCrystals` and `setCrystals` throw `CrystalsNegativeException` if the operation would leave the balance negative, so a shop or reward plugin spending crystals gets a clear failure instead of silently allowing a negative balance.

### Commands

| Command | Description | Permission |
|---|---|---|
| `/crystals set <player> <amount>` | Set a player's crystal balance | `crystals.command.crystals.set` |
| `/crystals add <player> <amount>` | Add to a player's crystal balance | `crystals.command.crystals.add` |
| `/crystals take <player> <amount>` | Remove from a player's crystal balance | `crystals.command.crystals.take` |
| `/crystals lookup <player>` | Show a player's crystal balance | `crystals.command.crystals.lookup` |

## The API

`CrystalsPlayerProvider.getPlayerByUUID(uuid)` resolves a `CrystalsPlayer`, which exposes the balance and the add/take/set operations. This is what a donation webhook, a shop plugin, or a reward system would call to grant or spend crystals.

## Modules

- **`api`** — the public `CrystalsPlayer`/`CrystalsPlayerProvider` interfaces and `CrystalsNegativeException`. No implementation, published for other plugins to depend on.
- **`common`** — the MongoDB-backed implementation via Morphia.
- **`paper`** — the Paper plugin: the admin commands.
- **`velocity`** — the Velocity platform module, so crystal balances are consistent across the network.

## Requirements

Java 21, a MongoDB instance, [multilanguage](https://github.com/eternalempires/multilanguage), and either Paper 1.21+ or Velocity depending on which module you run.

## Building

```bash
./gradlew build
```

To get a plugin jar, build the platform module's shadow jar, e.g.:

```bash
./gradlew paper:shadowJar
```

The resulting jar is written to `paper/build/libs/` (or `velocity/build/libs/`).

## Configuration

On first run, `database.yml` is generated, configuring the MongoDB connection used to store crystal balances.

## Using the API from another plugin

If you're building a shop, reward system, or donation webhook that grants or spends crystals, depend on `crystals-api`:

```groovy
repositories {
    maven {
        url 'https://packages.eternalempires.net'
    }
}

dependencies {
    compileOnly 'net.eternalempires:crystals-api:VERSION'
}
```

Replace `VERSION` with the release you want to target — see the [Releases](https://github.com/eternalempires/crystals/releases) page for available versions.

## License

See [LICENSE](LICENSE).

## Contributing

See [CONTRIBUTING.md](CONTRIBUTING.md).
