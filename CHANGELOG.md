# Changelog

## 0.0.0-beta.4

- Fixed: the brown bear's head kept spinning while it stood up to attack.
- Fixed: the black bear stayed upright the whole time its target was near. It now rises just before each attack and
  drops when it hits, with the same attack reach as the brown bear.

## 0.0.0-beta.3

- Fixed: the "Doing Your Duty" advancement could not be obtained because it also required a criterion that the mod never
  triggers. Killing a fox now completes it.

## 0.0.0-beta.2

- Added translations for 11 more languages: Spanish (Mexico), Portuguese (Brazil), French, German, Italian,
  Russian, Polish, Japanese, Korean, Simplified Chinese and Traditional Chinese (all 241 strings).
- The "Size" tooltip of butterflies, dragonflies and jellyfish in bottles is now translatable
  (`tooltip.fauna_plus.size`).
- Fixed a client crash ("Network protocol error" disconnect, `IllegalStateException: Stack must be non-empty` in `EntityModEgg.handleEntityEvent`) when a thrown goose, golden goose, pheasant or turkey egg broke: the particle item now falls back to the egg's default item when the synced stack is empty.

## 0.0.0-beta.1

- Initial Forge release of this line: port of Fauna Plus to Minecraft 26.3 on Forge 66.1.9 (Java 25), from the
  NeoForge 26.3 code base (features: 48 entities, items, blocks, loot, recipes, advancements, 12 languages).
- Registration, config, biome spawns, network channel and client armor extensions rebuilt on the Forge API;
  the squirrel-kill advancement counter is stored in the player's persistent data.
- 26.3 specifics: mob spawns are applied through the new natural-mob-spawns environment attribute, advancements use the
  26.3 predicate format, and the conditional `ultimate_succening` advancement uses Forge's `forge:condition` key.
