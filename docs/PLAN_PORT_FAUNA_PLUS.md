# Plan de ruta - Port Fauna Plus (NeoForge 1.21.1)

Fuente: Better Animals Plus 1.19.3 (CC BY-NC-SA 4.0), en `C:/Users/llagu/Downloads/Ancient Warfare 2 PORT/betteranimalsplus-1.19` (multi-loader: common/fabric/forge, Architectury).
Licencia del mod: CC BY-NC-SA 4.0 (no comercial, share-alike). Mod independiente.
Dependencia: IMDLib (itsmeow, MIT), commit `2ac0ebc`. No viene dentro de la fuente de Better Animals Plus: es una libreria externa de la que dependen 86 ficheros del mod original.

Ultima actualizacion: 2026-12-03 (Tanda 7 hecha).

## Tandas

| # | Tanda | Estado |
|---|---|---|
| 0 | Scaffold NeoForge 21.1.259 (build OK) | Hecho |
| 1 | IMDLib (libreria base) portada a `com.skd.faunaplus.imdlib` | Hecho y limpiado, compila; validacion runtime en Tanda 2 |
| 2 | Infraestructura minima (main con IEventBus, pestana creativa, entidad piloto Pheasant, lang, toml) | Hecho; `runServer` arranca (2026-11-26). Red, mixins y resto de init pasan a la Tanda 3 |
| 3 | Entidades (40+), por grupos de 5-8 | Hecha (2026-12-02): G1-G6 comprobados en `runClient` por el usuario. Detalle por grupo en «Plan de ruta para retomar» |
| 4 | Bloques e items propios | Hecha y probada en `runClient` por el usuario (2026-12-03, datapack `fauna_test:tanda4/*`). Detalle: 4a hecho (2026-12-02, ítems simples y comida); siguen 4b huevos, 4c cabezas, 4d bloques, 4e capas |
| 5 | Client (render, modelos, texturas, sonidos) | Hecha y probada en `runClient` por el usuario (2026-12-03, `25d6f91`): los 7 sonidos del original (ganso y `walrus_tune`) se usan tal cual, decisión del usuario de reutilizar todo del mod original (CC BY-NC-SA 4.0; autor de `walrus_tune` no especificado upstream). Render, modelos y texturas ya estaban hechos en las Tandas 3-4 |
| 6 | Datos: loot, recetas, logros y encantamientos (JSON a mano, sin datagen) | Hecha (2026-12-03), compila y `runServer` carga sin errores; sin probar en `runClient`. 6a loot (`11a4eed`), 6b recetas y tags (`e7a0ffe`), 6c encantamientos del oso (`c68141c`), 6d trigger y 24 logros (`badc930`), 6e eventos de logros (`f71f773`). Pendiente: `squid.json` (inyección en el calamar vanilla, requiere modificador global de loot); `no_bam` y jukebox portátil no se portan |
| 7 | Build + runServer + runClient | Hecha (2026-12-03): `clean build` OK (jar 1,8 MB), `runServer` arranca sin errores del mod (solo ruido conocido: `defineId` de IMDLib y avisos de vanilla), JSON de datos validados (sin referencias rotas) y `runClient` probado por el usuario con la lista `temp/TEST_TANDA7.md`: todo OK (entidades, loot, recetas, logros, sonidos). Pendiente menor: 10 ítems sin nombre en `en_us.json` (8 `advancement_icon_*` y 2 variantes de cubo del pez volador) |
| 8 | CurseForge (beta) bajo CC BY-NC-SA 4.0 | Pendiente |

## Lo hecho hasta ahora

- Tanda 1: 46 Java en `src/main/java/com/skd/faunaplus/imdlib/` (copia de `common` de IMDLib sin Architectury, Fabric ni mixins), mas `docs/THIRD_PARTY_NOTICES.md` con la licencia MIT de IMDLib.
- Sustituciones principales: mixins por eventos de NeoForge y reflexion; config con `ModConfigSpec`; registros con `DeferredRegister` (capa propia `util/registry/`).
- Corregidos los 4 fallos criticos de la revision: registro de spawn placements a tiempo, `BiomeModifier` propio (`IMDBiomeModifier` + `data/fauna_plus/neoforge/biome_modifier/spawns.json`), pestanas creativas por `BuildCreativeModeTabContentsEvent` y datos de contenedores con data components. Tag `data/fauna_plus/tags/worldgen/biome/is_modified.json` creado.
- Copia local de IMDLib (solo referencia, fuera del repo): `G:/Proyectos/Mods_Minecraft/fauna_plus/imdlib-source`.

## Cierre de la Tanda 1 (2026-11-25)

- Hecho: cabeceras de atribucion MIT en los 47 ficheros de `imdlib/` (`8cd1706`); Access Transformer para `ModelPart.cubes` en lugar de reflexion (`8988209`); `ClassLoadHacks` sin `Class#newInstance`; Javadoc de "registrar en el constructor" en `Registrar`, `RegistrarManager` e `IMDDataComponents`.
- Hecho: `mod_license=CC BY-NC-SA 4.0`, `mod_group_id=com.skd.faunaplus` y `rootProject.name=fauna_plus` (`a0160f8`, `01721eb`). Compila (`compileJava` OK).
- `runServer` (2026-11-26): arranca sin errores del mod tras corregir 2 fallos de IMDLib: `bucketVariant().get()` en el constructor (valor sin enlazar; ahora `IMDDataComponents.init()` separado) y eventos `ServerStarting/Stopped` registrados en el bus del mod en vez de `NeoForge.EVENT_BUS`. Faisan con modelo, renderer y 3 texturas (`0588fe9`): `runClient` probado por el usuario el 2026-11-26, se ve bien. Modelo de ítem del huevo del faisán añadido en `c98d8f5`.
- Descartado: colision de nombres de config SERVER/CLIENT (NeoForge usa `<modid>-client.toml` / `-server.toml` por defecto); logger estatico (cosmetico).

## Pendiente fuera de la Tanda 1

- CHANGELOG: anadir la entrada de IMDLib.
- Verificar permisos de sonidos y texturas del original (riesgo de licencia/assets propios).

## Plan de ruta para retomar (pausa del desarrollo, 2026-11-26)

Estado al pausar: rama `minecraft/1.21.1/neoforge-21.1.259/production`, limpia y al día con el remoto (incluye este plan de ruta, `bb2eb8c`). Hechas las Tandas 0-2 y, de la Tanda 3, faisán, G1a y G1b (probados en `runClient`). Sin procesos abiertos.

### Pendientes inmediatos (antes de seguir con grupos nuevos)
1. ~~Aviso WARN `ArrayIndexOutOfBounds` en `IVariantTypes.registerTypeKey`~~ Resuelto (2026-11-27): las claves de datos de IMDLib se definen al crear el contenedor, tras forzar la carga de las superclases de la entidad; probado en `runClient` sin el aviso. Queda un WARN informativo de vanilla `defineId called for ... from class EntityTypeContainer` (uno por entidad), propio del diseño de IMDLib.
2. ~~`TODO(badger-dirt)`~~ Hecho (2026-11-27): proyectil `badgerdirt` y objetivo de cavar y lanzar; probado en `runClient` por el usuario (OK). Pendiente el logro "Get Badgered" (`TODO(advancement)`, con el resto de logros).
3. ~~`TODO(glow)` ciervo navideño~~ Hecho (2026-11-27): `LayerEyes`/`LayerEyesCondition` en `client/renderer/layers/` (reutilizables para lobo salvaje, coyote y reno); compila, sin probar en cliente (solo se ve del 24 al 26 de diciembre). Pendiente `MobType.WATER` del alce.
4. ~~CHANGELOG y licencias~~ Hecho (2026-11-27): CHANGELOG con IMDLib y G1; el `LICENSE` del original cubre código y assets (CC BY-NC-SA 4.0, sin licencias aparte ni créditos de sonidos de terceros). Añadidos `LICENSE`, créditos en README y `neoforge.mods.toml` (Cybercat5555, its_meow, Wolverbyte). Revisar el origen de `walrus_tune.ogg` al portar la morsa (G6).

### Tanda 3: entidades que faltan (grupos confirmados por el usuario, 2026-11-27)
Hechas: Pheasant, Squirrel, Badger, Deer, Moose, BearNeutral. Faltan 36, agrupadas por la infraestructura que comparten (cada base se porta una sola vez):
- **G1c (terrestres sencillos):** Bear (hostil), Boar, Gazelle, Reindeer. Sin bases nuevas; el reno reutiliza `LayerEyesCondition`.
  - G1c-a hecho (2026-11-28): oso pardo (`brownbear`), jabalí y gacela, con huevos y lang; comprobados en `runClient` por el usuario (OK). Sin cabezas, loot ni logros (`TODO`); el golpe del oso no aplica efectos de encantamiento (`EnchantmentHelper.doPostAttackEffects` pendiente).
  - G1c-b hecho (2026-11-28): reno montable con salto, 8 variantes (4 navideñas con brillo `LayerEyesCondition`, "Rudolph"), nieve por config de cliente `create_snow`; comprobado en `runClient` por el usuario (OK). Sin cabeza ni logro de montar (`TODO`). G1c completo.
- **G2 (domesticables):** Coyote, FeralWolf, Lammergeier. Bases `EntityTameableBetterAnimalsPlus`, `EntityTameableWithTypes`, `EntityTameableWithSelectiveTypes`, `EntityTameableFlying(WithTypes)` y `ClientConfigurationPacket` (con `CustomPacketPayload`).
  - G2a hecho (2026-11-28): bases domesticables (sin las voladoras), `EntityTypeContainerBAPTameable` + `EntityRegistrarHandlerBAP.addTame`, `network/ClientConfigurationPacket` + `ModNetwork` (envío al entrar el jugador), coyote y lobo salvaje (tag `feral_wolf_tame_armor`); comprobados en `runClient` por el usuario (OK). Sin cabezas, loot ni logros (`TODO`); comer cuerna pendiente del ítem (`TODO(item)`).
  - G2b hecho (2026-11-28): bases `EntityTameableFlying(WithTypes)`, `EntityAIFollowOwnerFlying`, `LammerMoveHelper` y quebrantahuesos (4 variantes); comprobado en `runClient` por el usuario (OK). G2 completo.
- **G3 (aves):** Goose, Turkey, Songbird, Hoatzin, Quetzal + huevos (goose, golden goose, turkey, pheasant). `EntityModEgg` y `HonkPacket`.
  - G3a hecho (2026-11-28): ganso (con `WaterfowlNavigator` y capa de ítem en el pico) y pavo; huevos `TODO(egg-laying)` (Tanda 4) y sonidos del ganso `TODO(sound)` (Tanda 5); `HonkPacket` no se porta (solo lo usaba un adorno de desarrollo). Comprobado en `runClient` por el usuario (OK). Siguiente: G3b (cantor, hoatzin, quetzal).
  - G3b hecho (2026-11-28): pájaro cantor (10 variantes, modelo pequeño para `small_*`), hoatzín y quetzal; comprobado en `runClient` por el usuario (OK). G3 completo salvo los huevos (Tanda 4).
  - G4a hecho (2026-11-29): base `EntityCrabLikeBase`, cangrejo y cacerola de mar (con cubo), cangrejo de río y gusano bobbit; respiración bajo el agua por la etiqueta `minecraft:can_breathe_under_water` y `minecraft:aquatic` para el gusano; sangre de cacerola `TODO(item)` (Tanda 4); exclusión de la medusa pendiente de G5. Comprobado en `runClient` por el usuario y con el datapack de pruebas (`temp/test_datapack/build.py`, `/function fauna_test:group/<grupo>`, resultados `[FAUNA_TEST]` en `run/logs/latest.log`).
  - G4b hecho (2026-11-29): bases `EntityAnimalWithTypesAndSize(Containable)`, mariposa y libélula (con botella); `MobType.ARTHROPOD` por la etiqueta `minecraft:arthropod`. Comprobado en `runClient` por el usuario con el datapack de pruebas. Nota: `/summon` con NBT no llama a `finalizeSpawn` y deja el tamaño a 0 (igual que el original); el datapack invoca sin NBT.
  - G4c hecho (2026-11-29): base `EntityCrocidilian` (con `HybridMoveController` y `HybridPathNavigator`, también para morsa y pulpo en G6), tarántula con pelo (proyectil) y ojos, cocodrilo y aligátor; etiquetas `minecraft:arthropod`/`aquatic`; `STEP_HEIGHT` 1 en cocodrilos. Comprobado en `runClient` por el usuario con el datapack. G4 completo.
  - G5a hecho (2026-11-29): 9 bases `EntityWaterMob*` (incluida la de respirar aire, para G6), `WaterMoveHelper`, arapaima (renderer añadido: el original no tenía), barracuda, piraña (tipo de daño `fauna_plus:piranha`) y nautilo, con cubo; peces en `minecraft:can_breathe_under_water` y `aquatic`. Comprobado en `runClient` por el usuario con el datapack.
  - G5b hecho (2026-11-30): base `EntityEelBase` y `EfficientMoveTowardsTargetGoal`, lamprea (persecución y enganche corregidos a mano), anguila de agua dulce, anguila de agua salada, pez volador y medusa, todos con cubo; exclusión de la medusa en el gusano bobbit; etiquetas `aquatic` y `can_breathe_under_water`. Comprobado en `runClient` por el usuario con el datapack. El `FALTA flying_fish` de esa prueba no se reproduce con `runServer` (vivo a los 100 ticks en agua, en tierra y junto a una pared): fue el punto de aparición. G5 completo.
  - G6a hecho (2026-12-01): base `EntitySharkBase`, `IPeacefulAware`, `OceanBiomeHelper` y tiburón con 11 especies (modelo y escala por especie, especie según el bioma oceánico, peregrino y ballena pacíficos); logro `TODO(advancement)`. Portado con OpenCode glm-5.3-flash. Comprobado en `runClient` por el usuario con el datapack.
  - G6b hecho (2026-12-01): ballena con 10 especies y 9 modelos (el cachalote albino usa el del cachalote), especie según el bioma oceánico, caja por especie, `ModMathHelper.interpolateRotation`; alcance de ataque rehecho con `canPerformAttack` (1.21.1). Portado con OpenCode glm-5.3-flash. Comprobado en `runClient` por el usuario con el datapack.
  - G6c hecho (2026-12-02): bases `EntityBAPCephalopod` y `EntityBAPSquid`, pulpo (4 especies, hambre, amigo, movimiento híbrido), calamar gigante y calamar colosal (atacan y se agarran a jugadores); logro `TODO(advancement)`. Portado con OpenCode glm-5.3-flash. Comprobado en `runClient` por el usuario con el datapack.
  - G6d hecho (2026-12-02): morsa anfibia (cría, ataque que atraviesa armadura 1 de cada 3 golpes con el tipo de daño `fauna_plus:walrus`, etiqueta `aquatic`); huevo frito `TODO(item)` (Tanda 4), `walrus_tune` `TODO(sound)` (Tanda 5) y logro `TODO(advancement)`. Portado con OpenCode glm-5.3-flash. Comprobado en `runClient` por el usuario con el datapack. G6 completo: Tanda 3 terminada.
- **G4 (pequeños, invertebrados y reptiles):** Butterfly, Dragonfly, Crab, HorseshoeCrab, Crayfish, Tarantula, BobbitWorm, Alligator, Crocodile. Bases `EntityAnimalWithTypesAndSize(Containable)`, `EntityCrabLikeBase`, `EntityCrocidilian` y proyectil `EntityTarantulaHair`. 9 entidades: partir en dos si hace falta.
- **G5 (peces y agua dulce):** Arapaima, Barracuda, Piranha, Lamprey, FreshwaterEel, SaltwaterEel, FlyingFish, Jellyfish, Nautilus. Bases `EntityWaterMob*` (con cubo) y `EntityEelBase`. 9 entidades: partir en dos si hace falta.
- **G6 (marinos grandes):** Shark, Whale, Walrus, Octopus, GiantSquid, ColossalSquid. Bases `EntitySharkBase`, `EntityBAPCephalopod`, `EntityBAPSquid`, `EntityWaterMobPathingWithTypesAirBreathing`; revisar origen de `walrus_tune.ogg`.
Método por grupo: portar con OpenCode (prompt acotado) → `compileJava` → `runServer` → usuario prueba en `runClient` (`/summon fauna_plus:<id>` + huevo en pestaña) → commit + nota en este plan.

### Después de la Tanda 3
- Tanda 4: bloques e items propios y cabezas (`TODO(head)`). Tanda 5: client (sonidos). Tanda 6: datagen y loot (`TODO(loot)`). Tanda 7: build + `runServer` + `runClient` completos. Tanda 8: CurseForge beta bajo CC BY-NC-SA 4.0 (sin Rewards).

### Cómo retomar
1. Leer este plan, `git status` y `git log -10`; memoria `fauna-plus-port-state.md`.
2. Preguntar el modelo de OpenCode (glm-5.3-flash fue bien con prompt acotado; deepseek-v4.1-flash se colgó con uno amplio) y confirmar el siguiente grupo.
3. Preparar `run/options.txt` antes de `runClient`; cerrar procesos al terminar.

## Siguiente paso

Tanda 4a y 4b hechas (2026-12-02; 4b: huevos lanzables y puesta de huevos de faisán, pavo y ganso, sin probar en cliente). 4a: `ModItems` con 20 ítems (comida, cuerna, grasa, pluma de quetzal, sangre de cacerola), `TODO(item)` resueltos (cuerna en coyote/lobo, huevo frito en morsa, sangre en cacerola). Portado con OpenCode glm-5.3-flash; compila, sin probar en cliente. 4c-1 hecho (infraestructura de cabezas + cabeza del jabalí; `runServer` arranca sin errores, falta probar el render en `runClient`: `/give @s fauna_plus:boarhead_gray`). 4c-2 hecho (2026-12-02): cabezas de oso pardo, oso negro, ciervo, lobo salvaje, coyote, reno, alce y gacela (27 bloques); compila y `runServer` arranca, falta probar el render en `runClient`. 4d hecho (2026-12-02): bloques trillium (con block entity, renderer y generación en pantanos por biome modifier) y pavo crudo/asado con 8 mordiscos; compila y `runServer` arranca, falta probar en `runClient`; recetas del pavo pendientes (Tanda 6). 4e hecho (2026-12-02): 6 pellejos de lobo, 3 pieles de oso, 8 ítems de icono de logro y 9 capas (armadura de pecho con modelo propio vía `IClientItemExtensions`, materiales en `ModArmorMaterials`); compila y `runServer` arranca, falta probar en `runClient`; recetas y drops pendientes (Tanda 6). Tanda 4 completa y comprobada en cliente. Siguiente: Tanda 5 (sonidos) cuando el usuario lo autorice, 4d bloques, 4e capas.

## Notas operativas

- Implementacion delegada en OpenCode. Desde el 2026-11-21 hay cuota de OpenCode Go: elegir entre los modelos de `~/.claude/reference/opencode-go-models/MODELOS_ELEGIDOS.md` y preguntar el modelo en cada delegación (al principio, sin cuota, se usaron modelos free como `opencode-go/hy4-flash-free`). Prompts en ingles con las restricciones del proyecto.
- `opencode run` es no interactivo: rechaza leer fuera del proyecto. Pasar `OPENCODE_PERMISSION` con `external_directory` acotado (fuentes de referencia, cache de Gradle y carpetas de scratch) antes de lanzarlo.
- Parar a OpenCode si no escribe nada en ~10 min. Prompts acotados (ficheros exactos, prohibir buscar en `~/.gradle`): deepseek-v4.1-flash se colgo 30 min explorando con un prompt amplio; glm-5.3-flash con prompt acotado fue bien. `session-services.ps1 start` fallo con comandos entrecomillados: usar un `.ps1` envoltorio. `opencode run` no puede escribir en `%TEMP%` (external_directory).
- Antes de `runClient`: `options.txt` con `lang:es_es`, `soundCategory_music:0.0` y `guiScale:2`.
- Riesgos: volumen grande (portar por tandas de 5-8 entidades); licencia NC (sin Rewards en CurseForge).

## Port a Minecraft 26.1.2 (NeoForge 26.1.2.78)

Repo `fauna_plus/neoforge/26.1.2`, rama `minecraft/26.1.2/neoforge-26.1.2.78/production`, version `0.0.0-beta.1`. Estado a 2026-12-07 (sin push):

| # | Tarea | Estado |
|---|---|---|
| T0-T1 | Scaffold, IMDLib, bloques, items y datos | Hecho; el mundo carga los datos sin errores |
| T2 | 42 entidades, red, eventos y huevos | Hecho |
| T3 | Cliente: render por estados (`BAPRenderState`), modelos, cabezas, Trillium, capes y registro | Hecho; compila |
| T4 | Huevos con textura propia y variantes del cubo del pez volador | Hecho |
| T5 | Prueba en `runClient` y `runServer` | Hecho: 42 entidades aparecen y ejecutan IA (fix `TEMPT_RANGE`); servidor dedicado llega a `Done` sin clases de cliente |
| T6 | Documentacion | README, CHANGELOG y docs actualizados; pendiente subida a CurseForge |

Pendiente: aviso `Failed to access biome registry`, `accesstransformer.cfg` sin probar, capes con aproximaciones (dos pasadas del render antiguo) y 4 peces que no sobrevivieron a la prueba con depredadores (probable depredacion). IDs de `GAME_VERSIONS` de CurseForge sin verificar para 26.1.2.

## Port a Minecraft 26.2 (NeoForge 26.2.0.57)

Repo `fauna_plus/neoforge/26.2`, rama `minecraft/26.2/neoforge-26.2.0.57/production`, version `0.0.0-beta.1`. Derivado de 26.1.2 (2026-12-08): 70 errores de compilacion por cambios de API corregidos con OpenCode `glm-5.3-flash`; `clean build` limpio y `runServer` llega a `Done` sin errores. Pendiente: prueba en `runClient` (render, huevos, tooltip), los mismos avisos que 26.1.2 (`Failed to access biome registry`, `accesstransformer.cfg`, capes) y la nueva `canCutCorner` del navegador de aves acuaticas.

## Port a Minecraft 26.3 (NeoForge 26.3.0.115)

Repo `fauna_plus/neoforge/26.3`, rama `minecraft/26.3/neoforge-26.3.0.115/production`, version `0.0.0-beta.1`. Derivado de 26.2 (2026-12-08): ~57 errores de compilacion (mulPose/rotate, submitModel, SpawnerData, Player.drop, BiomeModifier, FuelValues, Enderman...) corregidos con OpenCode `glm-5.3-flash` en 3 tandas, mas formatos de datos de 26.3 corregidos a mano (worldgen `feature` en vez de `configured_feature`, tipos `offset`/`weighted`, `id`/`properties` en BlockState, recetas con `cookingtime`, predicados de logros como mapa de subpredicados). `clean build` limpio y `runServer` arranca (Done) sin errores nuevos.
