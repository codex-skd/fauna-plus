# Changelog

## 0.0.0-beta.7

- Fixed: the brown bear's head kept spinning while it stood up to attack.
- Fixed: the black bear stayed upright the whole time its target was near. It now rises just before each attack and
  drops when it hits, with the same attack reach as the brown bear.

## 0.0.0-beta.6

- Fixed the coniferous forest, mountain peak and mountain slope biome groups always being empty because of wrong tag
  names: badgers, boars, feral wolves, songbirds and squirrels now use their coniferous variants.

## 0.0.0-beta.5

- Fixed: the "Doing Your Duty" advancement could not be obtained because it also required a criterion that the mod never
  triggers. Killing a fox now completes it.

## 0.0.0-beta.4

- Fixed the event-based advancements never being granted (punching a bear, killing a bear bare-handed, being saved by an
  octopus, killing 100 squirrels, making crabs dance) and crabs not dancing to jukeboxes: their event handler was never
  registered.
- Fixed coyotes and feral wolves not showing the smoke particles when a taming attempt fails.

## 0.0.0-beta.3

- Fixed the client setup running twice at startup, which registered the wolf and bear cape renderers twice and could
  crash the client while loading.
- Fixed every mob sharing the same settings in `config/fauna_plus/server.json` (spawn weight, group size, biomes,
  spawn costs, despawning). Each mob now has its own section, e.g. `entities.boar.spawning.spawn_weight`.
- Config files from earlier versions are copied to `.bak` and regenerated with the default values on the next start:
  the old shared values cannot be assigned to a mob, so any custom value has to be entered again.

## 0.0.0-beta.2

- Fixed a server crash ("Ticking entity", `NullPointerException` in `EntityShark.aiStep`) when a shark was hurt
  while carrying a victim and its target had just been cleared. The shark now releases whatever it carries.
- Fixed a client crash ("Network protocol error" disconnect, `IllegalStateException: Stack must be non-empty` in `EntityModEgg.handleEntityEvent`) when a thrown goose, golden goose, pheasant or turkey egg broke: the particle item now falls back to the egg's default item when the synced stack is empty.

## 0.0.0-beta.1

- Initial Fabric release of this line: port of Fauna Plus to Minecraft 26.1.2 on Fabric (Loader 0.19.5, Fabric API 0.155.3+26.1.2, Java 25),
  from the Fabric 26.2 code base and the NeoForge 26.1.2 differences (48 entities, items, blocks, loot, recipes, advancements, 12 languages).
- Registration, spawn placements (accessor mixin), biome spawns/features (Fabric biome API), network (Fabric API payloads),
  attachments, armor renderers and a JSON config (`config/fauna_plus/*.json`) rebuilt on the Fabric API.
- Known gaps: `c:is_coniferous_tree`, `c:is_mountain_peak` and `c:is_mountain_slope` biome tags do not exist on Fabric, so
  those spawn/variant conditions match nothing; taming is no longer cancelable by other mods.

## 0.0.0-beta.2

- Fixed a server crash ("Ticking entity", `NullPointerException` in `EntityShark.aiStep`) when a shark was hurt
  while carrying a victim and its target had just been cleared. The shark now releases whatever it carries.

## 0.0.0-beta.1 (NeoForge line, historical)

- Initial scaffold.
- This branch is the port to Minecraft 26.3 (NeoForge 26.3.0.115, Java 25): client rendering rebuilt on the
  render-state API, armor on equipment assets, spawn eggs with their own textures, flying fish bucket
  variants selected by item definition and the `tempt_range` attribute added to every mob.
- Embedded port of IMDLib (MIT, by itsmeow) under `com.skd.faunaplus.imdlib`, adapted to NeoForge 26.3.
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
