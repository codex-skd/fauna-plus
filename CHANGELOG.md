# Changelog

## 0.0.0-beta.3

- Fixed: the brown bear's head kept spinning while it stood up to attack.
- Fixed: the black bear stayed upright the whole time its target was near. It now rises just before each attack and
  drops when it hits, with the same attack reach as the brown bear.

## 0.0.0-beta.2

- Fixed: the "Doing Your Duty" advancement could not be obtained because it also required a criterion that the mod never
  triggers. Killing a fox now completes it.

## 0.0.0-beta.1

- Initial Fabric release of this line: port of Fauna Plus to Minecraft 1.20.1 on Fabric (Loader 0.19.5, Fabric API
  0.92.6+1.20.1, Java 17), from the Forge 1.20.1 code base and the Fabric 1.21.1 loader layer (48 entities, items,
  blocks, loot, recipes, advancements, 12 languages).
- Registration, spawn placements (accessor mixin), biome spawns/features (Fabric biome API), network (Fabric API channel),
  attachments, cape renderers and a JSON config (`config/fauna_plus/*.json`, one section per mob) rebuilt on the Fabric API.
- The mod ships its own `fauna_plus:is_*` biome tags, with the same vanilla biomes as the Forge 1.20.1 version.
- Advancement titles and descriptions are translatable in all the included languages.

## 0.0.0-beta.2 (Forge line, historical)

- Fixed: trillium patches did not generate in regular swamps (only in mangrove swamps). The biome modifier used a
  biome tag that does not exist on Forge 1.20.1; it now uses `#forge:is_swamp`.
- Fixed: meat was not recognised. Brown bears accept it as food again, and tamed feral wolves and coyotes are healed
  by it. The meats of the mod now count as meat too.
- Fixed: "Taxidermist", "Big Game Hunter", "Really Big Game Hunter" and "Bug Collector" failed to load.
- The title of "I am the Walrus" is now gold, and "The Ultimate Succening" no longer logs an error when Whisperwoods
  is not installed.

## 0.0.0-beta.1 (Forge line, historical)

- Initial Forge release of this line: port of Fauna Plus to Minecraft 1.20.1 on Forge 47.4.23 (Java 17), down-ported
  from the Forge 1.21.1 code base (features: 48 entities, items, blocks, loot, recipes, advancements, 12 languages).
- Data components replaced by item NBT, armor materials as plain `ArmorMaterial` objects, classic `SimpleChannel`
  network, 1.20.1 data/advancement formats; the squirrel-kill counter stays in the player's persistent data.

## 0.0.0-beta.3

- Fixed a server crash ("Ticking entity", `NullPointerException` in `EntityShark.aiStep`) when a shark was hurt
  while carrying a victim and its target had just been cleared. The shark now releases whatever it carries.

## 0.0.0-beta.2

- Added translations for 11 more languages: Spanish (Mexico), Portuguese (Brazil), French, German, Italian,
  Russian, Polish, Japanese, Korean, Simplified Chinese and Traditional Chinese (all 241 strings).
- The "Size" tooltip of butterflies, dragonflies and jellyfish in bottles is now translatable
  (`tooltip.fauna_plus.size`).

## 0.0.0-beta.1

- Initial scaffold.
- Embedded port of IMDLib (MIT, by itsmeow) under `com.skd.faunaplus.imdlib`, adapted to NeoForge 1.21.1.
- Added Fauna Plus creative tab.
- Added pheasant, squirrel, badger, deer, moose and neutral black bear, with spawn eggs.
- Added goose sounds and the walrus tune (sound events from Better Animals Plus).
- Added entity loot tables, recipes, item tags and 24 advancements (with a custom `fauna_plus:custom` trigger).
- Bear attacks now apply enchantment effects.
- Added the remaining land animals: brown bear, hostile bear variants, boar, gazelle,
  rideable reindeer (with holiday eye-glow variants), coyote, feral wolf (tameable with a
  dragon head) and lammergeier, plus the badger dirt projectile.
- Added birds: goose, turkey, songbird, hoatzin and quetzal, with throwable
  pheasant, turkey, goose and golden goose eggs.
- Added small creatures: crab, horseshoe crab, crayfish, bobbit worm, butterfly and
  dragonfly (catchable in bottles), tarantula (with hair projectile), crocodile and alligator.
- Added aquatic mobs with water buckets: arapaima, barracuda, piranha, nautilus, lamprey,
  freshwater eel, saltwater eel, flying fish and jellyfish.
- Added large marine mobs: shark (11 species), whale (10 species), octopus, giant squid,
  colossal squid and walrus.
- Added spawn eggs for all 42 spawnable mobs.
- Added items: food (raw/cooked venison, pheasant, crab meat, crayfish, turkey legs,
  eel meat, calamari, fried egg, horseshoe crab blood, quetzal feather), antler, blubber,
  wolf and bear pelts/skins, wolf and bear capes, tarantula hair and bottled bugs.
- Added blocks: 30 decorative mob heads (boar, bears, coyote, deer, feral wolf, gazelle,
  moose, reindeer), the trillium flower and raw/cooked turkey blocks.
- Added block loot tables (including head drops and turkey cooking blocks) to round out
  the 64 total loot tables.
