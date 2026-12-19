# Dirt Cheap Golems

![Dirt Cheap Golems Banner](docs/assets/banner.jpg)

[Português (Brasil)](README.pt-BR.md)

> Turn the blocks nobody wants (dirt, sand, netherrack, gravel, basalt, end stone, moss, cobblestone, snow, soul sand) into tiny servant golems. They work hard, wear out, and you build more.

**Minecraft 26.3 · Forge 66.0.9 · NeoForge 26.3.0.119 · Fabric (Fabric API 0.170.0) · v2.2.0**

Every survival world ends up with chests full of dirt, sand, netherrack, gravel, basalt, end stone, cobblestone, snow, moss and soul sand. Dirt Cheap Golems gives those blocks a job: two blocks and a cheap core become a small golem that farms, defends, lights up, slows, taunts or keeps watch over your base. The catch: **golems are disposable**. They wear out as they work, as time passes and when the weather turns against them, so you keep coming back for more blocks.

---

## Golem Core

The only crafted item in the mod. It brings a pillar of blocks to life.

![Crafting Recipe](docs/assets/crafting.png)

| | | |
|:-:|:-:|:-:|
| | Clay Ball | |
| Clay Ball | Redstone Dust | Clay Ball |
| | Clay Ball | |

**Yields 2 Golem Cores.**

## Creating a golem

1. Stack **two blocks of the same material**, one on top of the other.
2. Use a **Golem Core** on either block.
3. The pillar disappears and the golem appears where the bottom block was. That spot becomes its **home**.

- Mixed pillars (e.g. dirt on top of sand) do nothing, and the core is not consumed. Use a normal click: **sneaking never creates a golem** (see [Commanding golems](#commanding-golems)).
- In creative mode the core is not consumed.
- Players who can't build at that spot (adventure mode, spawn protection) can't create golems.

| Material | Golem |
|---|---|
| Dirt, Coarse Dirt | Dirt Golem |
| Sand, Red Sand | Sand Golem |
| Netherrack | Netherrack Golem |
| End Stone | End Stone Golem |
| Gravel | Gravel Golem |
| Basalt, Polished Basalt, Smooth Basalt, Deepslate, Cobbled Deepslate (mixable) | Basalt Golem |
| Moss Block, Pale Moss Block | Moss Golem |
| Cobblestone, Mossy Cobblestone, Stone, Andesite, Diorite, Granite, Tuff (mixable) | Cobblestone Golem |
| Snow Block, Packed Ice, Blue Ice (mixable) | Ice Golem |
| Soul Sand, Soul Soil (mixable) | Soul Sand Golem |

## Commanding golems

The Golem Core also has a **command mode**, used while **sneaking**:

| Action | Result |
|---|---|
| Click a block (not sneaking) | **Activation**: creates a golem from a pillar |
| Sneak + click a block **with an inventory** (chest, barrel, shulker box, modded storage) | **Links** that block to the core (enchantment glint and tooltip show the target) |
| Sneak + click any other block | Nothing. It never creates a golem |
| Sneak + click a golem | Gives the golem an **order** (e.g. switches the Basalt Golem's mode) |
| Sneak + click the air | **Clears** the link |

> **Changed in 2.0.0:** sneak-clicking a pillar **no longer creates a golem**. Use a normal click.

Commands never consume the core. The link is stored on the item stack, so it applies to every core in that stack. The Golem Core recipe also shows up in the recipe book.

---

## The golems

**At a glance**

| Golem | Role | Effect on hostile mobs | Weakness |
|---|---|---|---|
| Dirt | Harvests and replants crops | none | Rain and water |
| Sand | Stationary turret | Slowness II, Sand in Eyes | none |
| Netherrack | Walking light, kamikaze | Fire damage, burning | Water and rain (turns to Stone) |
| End Stone | Flies, collects items into a container | none | none |
| Gravel | Artillery, leaps and buries | Slowness I, buried in gravel | none |
| Basalt / Deepslate | Shield for its owner | Absorbs their projectiles | none |
| Moss | Uses bone meal on growing plants | none | Nether and rainless biomes |
| Cobblestone | Tank, pulls aggro | Forced to target it | Very slow |
| Ice | Slowing aura, freezes water | Slowness II | Hot biomes, fire, lava |
| Soul Sand | Stationary lookout | Glowing (seen through walls) | Sunlight |


### Dirt Golem: the Farmhand

![Dirt Golem](docs/assets/dirt_golem.jpg)

Wanders around its home looking for **mature crops** (wheat, carrots, potatoes, beetroot), harvests them and **replants** using one seed from the drops. Everything else stays on the ground for you to collect. It never tramples farmland.

- **Wears out:** 1 integrity per harvest.
- **Weakness:** it **melts in rain** (−2 integrity/s) and in water (−4/s). When it starts raining it looks for a covered spot nearby and stops harvesting until the rain is over.
- **Crumbles into:** 50% chance of 1 Dirt.

### Sand Golem: the Turret

![Sand Golem](docs/assets/sand_golem.jpg)

A stationary defense tower. It **never moves** and can't be knocked back. It fires sand blasts at **hostile mobs** within 12 blocks that it can see. Blasts fly through players, villagers and other friendly mobs.

Each hit deals 1 damage and applies:
- **Slowness II** for 4 s.
- **Sand in Eyes** for 3 s: the mob **loses its target** and its follow range drops by **75%**.

- **Wears out:** 2 integrity per shot (about 45 shots).
- **Weakness:** none. It's the sturdiest golem; it pays with every shot.
- **Crumbles into:** 50% chance of 1 Sand.

### Netherrack Golem: the Thermal Kamikaze

![Netherrack Golem](docs/assets/netherrack_golem.jpg)

A **walking light** (light level 12) that patrols your base. When a hostile mob comes within 10 blocks, it charges, hugs it and, after a short hiss, releases a **thermal blast**: 4 fire damage and 5 s of burning to every hostile mob within 3 blocks.

- The blast **never breaks blocks** or starts fires, and never hurts players, golems or passive mobs.
- The golem is immune to fire and lava.
- **Wears out:** 34 integrity per blast. **3 blasts and it's ash.**
- **Weakness:** if it touches **water or rain**, it instantly turns into a block of **Stone**.
- **Crumbles into:** 1 Charcoal.

### End Stone Golem: the Collector

![End Stone Golem](docs/assets/end_stone_golem.jpg)

A **flying** golem that hovers 0.5 to 1.5 blocks above the ground when idle. Link a container to a core (sneak + click a chest), then create the golem with a core from that same stack: it **collects dropped items within its home radius and teleports them into the linked container**.

- The container must be within **32 blocks of the golem's home**, in the same dimension.
- It ignores items that still have a pickup delay (like a player's just-thrown drops).
- If the container is broken, the link is cleared and it stops collecting.
- **Wears out:** 1 integrity per **4 items**.
- **Crumbles into:** 50% chance of 1 End Stone.

### Gravel Golem: the Artillery

![Gravel Golem](docs/assets/gravel_golem.jpg)

A mobile artillery piece. It throws **flint shards** at **hostile mobs** up to **16 blocks** away, preferring targets **lower** than itself (walls and towers are its home turf). Shards fly through players, villagers and other non-hostiles.

Each hit deals 3 damage and applies **Slowness I** for 3 s.

- **Leap:** when a hostile gets close, or sits below it within reach, the golem **leaps** onto it and **buries it under falling gravel**. Gravel is only placed into air and respects the `mobGriefing` game rule and the `leapPlacesBlocks` config option; otherwise it drops gravel items instead.
- **Wears out:** 3 integrity per shot.
- **Crumbles into:** 50% chance of 1 Gravel.

### Basalt / Deepslate Golem: the Shield

![Basalt Golem](docs/assets/basalt_golem.jpg)

A living shield for **its owner**, the player who created it. Build a pillar from any mix of basalt, polished basalt, smooth basalt, deepslate or cobbled deepslate. Golems from spawn eggs have no owner and stay in GUARD.

Two modes, switched by **sneak + core on the golem** (**only the owner** can do this):
- **FOLLOW:** follows the owner and moves to intercept ranged threats aimed at them.
- **GUARD:** holds position near its home.

It **absorbs hostile-mob projectiles** that come within 2.5 blocks. Cost per projectile: arrow or trident 4, small fireball 6, ghast fireball 15 (it does **not** explode), anything else 4. A melee hit costs 2.

- **Crumbles into:** 50% chance of its **source block** (the bottom block of the pillar).

### Moss Golem: the Gardener

Walks to growing crops, saplings, stems, sweet berry bushes and cocoa around its home and uses **bone meal** on them (one plant every 3 seconds). It leaves grass and flowers alone, so your base doesn't turn into a meadow.

- **Wears out:** 1 integrity per bone meal.
- **Weakness:** dries out (−1 per second) in the Nether and in biomes where it never rains (desert, savanna, badlands).
- **Crumbles into:** 50% chance of 1 Moss Block.

### Cobblestone Golem: the Taunter

A slow, sturdy tank (40 health, 6 armor). Every second, hostile mobs within 8 blocks that are targeting something else **switch their target to it**, pulling them off players and other golems. It never attacks. Bosses ignore the taunt.

- **Wears out:** 1 integrity per taunted mob, plus 1 per melee hit received.
- **Weakness:** very slow.
- **Crumbles into:** 50% chance of 1 Cobblestone.

### Ice Golem: the Freezer

Every second it gives hostile mobs within 5 blocks **Slowness II** for 3 seconds. Still water under its feet turns into frosted ice, like Frost Walker.

- **Wears out:** 1 integrity per pulse that slowed at least one mob.
- **Weakness:** melts in hot biomes (−1 per second: desert, savanna, badlands, the Nether) and faster on fire or in lava (−3 per second).
- **Crumbles into:** 50% chance of 4 Snowballs.

### Soul Sand Golem: the Lookout

Stands still and watches. Every 2 seconds, hostile mobs within 16 blocks get **Glowing** for 5 seconds, so you can see them through walls.

- **Wears out:** 1 integrity per pulse that revealed at least one mob.
- **Weakness:** wears out in sunlight (−1 per second during the day under open sky). Put it under a roof.
- **Crumbles into:** 50% chance of 1 Soul Sand.

---

## Integrity: why golems don't last

Each golem has **integrity** (0–100), separate from its health.

- It **only goes down**: by working, by its weakness, and passively (−1 every 30 s, roughly 50 minutes if idle).
- Healing and potions restore health, **never** integrity. There is no repair.
- **Cracks** appear on the golem at 66 and at 33 integrity.
- At 0 integrity, or when its health runs out, the golem **crumbles** and may drop part of its material.

Golems stay within **16 blocks of their home**, and they never attack players, other golems or passive mobs.

## Configuration

Every balancing number is in `config/dirtcheapgolems-common.toml`, with safe limits: passive decay, home radius, cost of each action, ranges, damage, effect durations and drop chances.

Which blocks create each golem is controlled by block tags and can be changed with a datapack:

| Tag | Default |
|---|---|
| `#dirtcheapgolems:materials/dirt` | `dirt`, `coarse_dirt` |
| `#dirtcheapgolems:materials/sand` | `sand`, `red_sand` |
| `#dirtcheapgolems:materials/netherrack` | `netherrack` |
| `#dirtcheapgolems:materials/end_stone` | `end_stone` |
| `#dirtcheapgolems:materials/gravel` | `gravel` |
| `#dirtcheapgolems:materials/basalt` | `basalt`, `polished_basalt`, `smooth_basalt`, `deepslate`, `cobbled_deepslate` |
| `#dirtcheapgolems:materials/moss` | `moss_block`, `pale_moss_block` |
| `#dirtcheapgolems:materials/cobblestone` | `cobblestone`, `mossy_cobblestone`, `stone`, `andesite`, `diorite`, `granite`, `tuff` |
| `#dirtcheapgolems:materials/ice` | `snow_block`, `packed_ice`, `blue_ice` |
| `#dirtcheapgolems:materials/soul_sand` | `soul_sand`, `soul_soil` |

---

## Development

Requires JDK 21+ to launch Gradle; the build uses a Java 25 toolchain (downloaded automatically). On Windows use `gradlew.bat`.

The project is multiloader, one Gradle module each:

| Module | Contents |
|---|---|
| `common` | All game logic, assets, data and the GameTests, against vanilla Minecraft only (no loader API) |
| `forge` | Forge entry point, `ForgePlatform` and datagen |
| `neoforge` | NeoForge entry point and `NeoForgePlatform` |
| `fabric` | Fabric entry points and `FabricPlatform` |

What the common code needs from a loader (registration, config folder, item inventories, mob griefing, death event) goes through `common/.../platform/Platform.java`. The config is the mod's own TOML file (`config/dirtcheapgolems-common.toml`), the same layout Forge used, so existing files keep their values.

| Command | What it does |
|---|---|
| `gradlew build` | Compiles and builds one jar per loader in `forge/build/libs`, `neoforge/build/libs`, `fabric/build/libs` |
| `gradlew :common:test` | JUnit tests (pure logic) |
| `gradlew :forge:runData` | Datagen: translations and GameTest instances into `common/src/generated/resources` |
| `gradlew :<loader>:runGameTestServer` | Runs all GameTests on a dedicated server of that loader; exits non-zero on failure |
| `gradlew :<loader>:runClient` / `gradlew :<loader>:runServer` | Dev client / dedicated server (`forge`, `neoforge` or `fabric`) |

The same GameTests run on all three loaders. **Run `gradlew :forge:runData` before the GameTest servers whenever a GameTest is added or renamed.** See [`gametest/README.md`](common/src/main/java/com/josebieco/dirtcheapgolems/gametest/README.md) for how tests are registered.

Releases: publishing a GitHub release (or pushing a `v*` tag) runs `.github/workflows/release.yml`, which builds, runs the GameTests on all three loaders and attaches the Forge, NeoForge and Fabric jars to the release.

Golem and golem core models and textures are made in Blockbench (`art/*.bbmodel`); crack overlays come from `python tools/gen_cracks.py`, spawn egg textures from `python tools/gen_spawn_egg.py` and the effect icon from `python tools/gen_textures.py`.

## Author

José Eduardo Saroba Bieco

## License

[MIT](LICENSE.txt)
