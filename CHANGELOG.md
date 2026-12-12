# Changelog

## 0.0.0-beta.3

- Fixed a server crash ("Ticking entity", `NullPointerException` in `EntityShark.aiStep`) when a shark was hurt
  while carrying a victim and its target had just been cleared. The shark now releases whatever it carries.
- Fixed a client crash ("Network protocol error" disconnect, `IllegalStateException: Stack must be non-empty` in `EntityModEgg.handleEntityEvent`) when a thrown goose, golden goose, pheasant or turkey egg broke: the particle item now falls back to the egg's default item when the synced stack is empty.

## 0.0.0-beta.2

- Fixed: mob spawns and trillium generation did not work on Forge because the biome modifiers were in the
  NeoForge data path. They now live in `data/fauna_plus/forge/biome_modifier` with Forge modifier types.

## 0.0.0-beta.1

- Initial Forge release of this line: port of Fauna Plus to Minecraft 26.1.2 on Forge 64.1.4 (Java 25), from the
  NeoForge 26.1.2 code base (0.0.0-beta.3 features: 48 entities, items, blocks, loot, recipes, advancements, 12 languages).
- Registration, config, biome spawns, network channel and client armor extensions rebuilt on the Forge API;
  the squirrel-kill advancement counter is stored in the player's persistent data.
