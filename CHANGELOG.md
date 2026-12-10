# Changelog

## 0.0.0-beta.1

- Initial Forge release of this line: port of Fauna Plus to Minecraft 26.3 on Forge 66.1.9 (Java 25), from the
  NeoForge 26.3 code base (features: 48 entities, items, blocks, loot, recipes, advancements, 12 languages).
- Registration, config, biome spawns, network channel and client armor extensions rebuilt on the Forge API;
  the squirrel-kill advancement counter is stored in the player's persistent data.
- 26.3 specifics: mob spawns are applied through the new natural-mob-spawns environment attribute, advancements use the
  26.3 predicate format, and the conditional `ultimate_succening` advancement uses Forge's `forge:condition` key.
