# Changelog

## 0.0.0-beta.7

- Fixed: the brown bear's head kept spinning while it stood up to attack.
- Fixed: the black bear stayed upright the whole time its target was near. It now rises just before each attack and
  drops when it hits, with the same attack reach as the brown bear.

## 0.0.0-beta.6

- Fixed: the "Doing Your Duty" advancement could not be obtained because it also required a criterion that the mod never
  triggers. Killing a fox now completes it.

## 0.0.0-beta.5

- Fixed the 12 "Failed to access biome registry" warnings (with full stack traces) logged on every launch: biome lookups no longer log while the world registries are not available yet, and an empty `spawn_biomes` config now falls back to each animal's default biomes, resolved when the server starts.
- All advancement titles and descriptions are now translatable and available in the 12 default languages (113 new strings; the English text is unchanged).
- Reviewed and corrected existing translations in all 12 languages.

## 0.0.0-beta.4

- Fixed a client crash ("Network protocol error" disconnect, `IllegalStateException: Stack must be non-empty` in `EntityModEgg.handleEntityEvent`) when a thrown goose, golden goose, pheasant or turkey egg broke: the particle item now falls back to the egg's default item when the synced stack is empty.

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
- This branch is the port to Minecraft 26.1.2 (NeoForge 26.1.2.78, Java 25): client rendering rebuilt on the
  render-state API, armor on equipment assets, spawn eggs with their own textures, flying fish bucket
  variants selected by item definition and the `tempt_range` attribute added to every mob.
- Embedded port of IMDLib (MIT, by itsmeow) under `com.skd.faunaplus.imdlib`, adapted to NeoForge 26.1.2.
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
