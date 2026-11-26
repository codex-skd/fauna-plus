# Plan de ruta - Port Fauna Plus (NeoForge 1.21.1)

Fuente: Better Animals Plus 1.19.3 (CC BY-NC-SA 4.0), en `C:/Users/llagu/Downloads/Ancient Warfare 2 PORT/betteranimalsplus-1.19` (multi-loader: common/fabric/forge, Architectury).
Licencia del mod: CC BY-NC-SA 4.0 (no comercial, share-alike). Mod independiente.
Dependencia: IMDLib (itsmeow, MIT), commit `2ac0ebc`. No viene dentro de la fuente de Better Animals Plus: es una libreria externa de la que dependen 86 ficheros del mod original.

Ultima actualizacion: 2026-11-26.

## Tandas

| # | Tanda | Estado |
|---|---|---|
| 0 | Scaffold NeoForge 21.1.259 (build OK) | Hecho |
| 1 | IMDLib (libreria base) portada a `com.skd.faunaplus.imdlib` | Hecho y limpiado, compila; validacion runtime en Tanda 2 |
| 2 | Infraestructura minima (main con IEventBus, pestana creativa, entidad piloto Pheasant, lang, toml) | Hecho; `runServer` arranca (2026-11-26). Red, mixins y resto de init pasan a la Tanda 3 |
| 3 | Entidades (40+), por grupos de 5-8 | En curso: faisán y G1a (ardilla, tejón; sin proyectil de tierra `TODO(badger-dirt)`) compilan y `runServer` arranca (2026-11-26); G1a comprobado en `runClient` por el usuario (OK); G1b (ciervo, alce, oso negro neutral) portado y compila, `runServer` arranca sin errores (2026-11-26; sin cabezas `TODO(head)` Tanda 4, sin loot `TODO(loot)` Tanda 6, sin brillo navideño del ciervo `TODO(glow)`); comprobado en `runClient` por el usuario (OK) |
| 4 | Bloques e items propios | Pendiente |
| 5 | Client (render, modelos, texturas, sonidos) | Pendiente |
| 6 | Data gen (loot, lang, item models) | Pendiente |
| 7 | Build + runServer + runClient | Pendiente |
| 8 | CurseForge (beta) bajo CC BY-NC-SA 4.0 | Pendiente |

## Lo hecho hasta ahora

- Tanda 1: 46 Java en `src/main/java/com/skd/faunaplus/imdlib/` (copia de `common` de IMDLib sin Architectury, Fabric ni mixins), mas `docs/THIRD_PARTY_NOTICES.md` con la licencia MIT de IMDLib.
- Sustituciones principales: mixins por eventos de NeoForge y reflexion; config con `ModConfigSpec`; registros con `DeferredRegister` (capa propia `util/registry/`).
- Corregidos los 4 fallos criticos de la revision: registro de spawn placements a tiempo, `BiomeModifier` propio (`IMDBiomeModifier` + `data/fauna_plus/neoforge/biome_modifier/spawns.json`), pestanas creativas por `BuildCreativeModeTabContentsEvent` y datos de contenedores con data components. Tag `data/fauna_plus/tags/worldgen/biome/is_modified.json` creado.
- Copia local de IMDLib (solo referencia, fuera del repo): `G:/Proyectos/Mods_Minecraft/fauna_plus/imdlib-source`.

## Cierre de la Tanda 1 (2026-11-25)

- Hecho: cabeceras de atribucion MIT en los 47 ficheros de `imdlib/` (`8cd1706`); Access Transformer para `ModelPart.cubes` en lugar de reflexion (`8988209`); `ClassLoadHacks` sin `Class#newInstance`; Javadoc de "registrar en el constructor" en `Registrar`, `RegistrarManager` e `IMDDataComponents`.
- Hecho: `mod_license=CC BY-NC-SA 4.0`, `mod_group_id=com.skd.faunaplus` y `rootProject.name=fauna_plus` (`a0160f8`, `01721eb`). Compila (`compileJava` OK).
- `runServer` (2026-11-26): arranca sin errores del mod tras corregir 2 fallos de IMDLib: `bucketVariant().get()` en el constructor (valor sin enlazar; ahora `IMDDataComponents.init()` separado) y eventos `ServerStarting/Stopped` registrados en el bus del mod en vez de `NeoForge.EVENT_BUS`. Faisan con modelo, renderer y 3 texturas (`0588fe9`): `runClient` probado por el usuario el 2026-11-26, se ve bien. Aviso pendiente: falta `models/item/pheasant_spawn_egg.json`.
- Descartado: colision de nombres de config SERVER/CLIENT (NeoForge usa `<modid>-client.toml` / `-server.toml` por defecto); logger estatico (cosmetico).

## Pendiente fuera de la Tanda 1

- CHANGELOG: anadir la entrada de IMDLib.
- Verificar permisos de sonidos y texturas del original (riesgo de licencia/assets propios).

## Siguiente paso

Decidir entre cerrar los pendientes de la Tanda 1 con una prueba `runServer`, o pasar a la Tanda 2 (infraestructura: clase principal, registros del mod y config sobre la capa `imdlib`).

## Notas operativas

- Implementacion delegada en OpenCode con modelos free (`opencode-go/hy4-flash-free` funciono; `iceman-contributor-free` y `longcat-2.5-free` fallaron o no respondieron). Prompts en ingles con las restricciones del proyecto.
- `opencode run` es no interactivo: rechaza leer fuera del proyecto. Pasar `OPENCODE_PERMISSION` con `external_directory` acotado (fuentes de referencia, cache de Gradle y carpetas de scratch) antes de lanzarlo.
- Parar a OpenCode si no escribe nada en ~10 min. Prompts acotados (ficheros exactos, prohibir buscar en `~/.gradle`): deepseek-v4.1-flash se colgo 30 min explorando con un prompt amplio; glm-5.3-flash con prompt acotado fue bien. `session-services.ps1 start` fallo con comandos entrecomillados: usar un `.ps1` envoltorio. `opencode run` no puede escribir en `%TEMP%` (external_directory).
- Antes de `runClient`: `options.txt` con `lang:es_es`, `soundCategory_music:0.0` y `guiScale:2`.
- Riesgos: volumen grande (portar por tandas de 5-8 entidades); licencia NC (sin Rewards en CurseForge).
