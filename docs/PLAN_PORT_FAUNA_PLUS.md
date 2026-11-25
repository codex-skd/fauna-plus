# Plan de ruta - Port Fauna Plus (NeoForge 1.21.1)

Fuente: Better Animals Plus 1.19.3 (CC BY-NC-SA 4.0), en `C:/Users/llagu/Downloads/Ancient Warfare 2 PORT/betteranimalsplus-1.19` (multi-loader: common/fabric/forge, Architectury).
Licencia del mod: CC BY-NC-SA 4.0 (no comercial, share-alike). Mod independiente.
Dependencia: IMDLib (itsmeow, MIT), commit `2ac0ebc`. No viene dentro de la fuente de Better Animals Plus: es una libreria externa de la que dependen 86 ficheros del mod original.

Ultima actualizacion: 2026-11-19.

## Tandas

| # | Tanda | Estado |
|---|---|---|
| 0 | Scaffold NeoForge 21.1.259 (build OK) | Hecho |
| 1 | IMDLib (libreria base) portada a `com.skd.faunaplus.imdlib` | Hecho, compila, sin probar en runtime |
| 2 | Infraestructura del mod (main, registro, config, eventos, network) | Pendiente |
| 3 | Entidades (40+), por grupos de 5-8 | Pendiente |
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

## Pendiente de la Tanda 1 (antes de darla por cerrada)

- Probar con `runServer` que el `BiomeModifier` carga y que los registros ocurren a tiempo.
- Cabecera de atribucion "Ported from IMDLib (c) 2021 itsmeow, MIT" en los ficheros (45 de 46 no la tienen); obligatorio antes de publicar.
- Reflexion `ModelPart.cubes` por nombre SRG en `RenderUtil` (~l.116): sustituir por Access Transformer.
- Los registros dependen de llamarse durante el constructor del mod: documentarlo o pasar el `IEventBus` explicito (`Registrar`, `RegistrarManager`, `IMDDataComponents`).
- Revisar posible colision de nombre de fichero entre configs SERVER y CLIENT (`ConfigBuilderForge`).
- Detalles menores: `ClassLoadHacks` (`Class#newInstance`, traza perdida), `@Nullable` en los `return null` heredados, logger estatico en lugar de `LogManager.getLogger()` sin nombre.

## Pendiente fuera de la Tanda 1

- `gradle.properties`: `mod_license=MIT` debe ser CC BY-NC-SA 4.0 y `mod_group_id=com.skd.steeped` parece un resto de otro mod (decision del usuario pendiente).
- CHANGELOG: anadir la entrada de IMDLib cuando se cierre la Tanda 1.
- Verificar permisos de sonidos y texturas del original (riesgo de licencia/assets propios).

## Siguiente paso

Decidir entre cerrar los pendientes de la Tanda 1 con una prueba `runServer`, o pasar a la Tanda 2 (infraestructura: clase principal, registros del mod y config sobre la capa `imdlib`).

## Notas operativas

- Implementacion delegada en OpenCode con modelos free (`opencode-go/hy4-flash-free` funciono; `iceman-contributor-free` y `longcat-2.5-free` fallaron o no respondieron). Prompts en ingles con las restricciones del proyecto.
- `opencode run` es no interactivo: rechaza leer fuera del proyecto. Pasar `OPENCODE_PERMISSION` con `external_directory` acotado (fuentes de referencia, cache de Gradle y carpetas de scratch) antes de lanzarlo.
- Parar a OpenCode si no escribe nada en ~10 min.
- Antes de `runClient`: `options.txt` con `lang:es_es`, `soundCategory_music:0.0` y `guiScale:2`.
- Riesgos: volumen grande (portar por tandas de 5-8 entidades); licencia NC (sin Rewards en CurseForge).
