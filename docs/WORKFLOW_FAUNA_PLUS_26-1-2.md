# Flujo de trabajo — Fauna Plus (NeoForge)

> Version del workflow: 1.21.0 (codex-docs)

## Especifico del mod

| Campo | Valor |
|---|---|
| Mod ID | fauna_plus |
| Clase principal | com.skd.faunaplus.FaunaPlus |
| Display name | Fauna Plus |
| Version Minecraft | 26.1.2 |
| Version NeoForge | 26.1.2.78 |
| Rama de trabajo | minecraft/26.1.2/neoforge-26.1.2.78/production |
| Repositorio GitLab | https://gitlab.com/stalking-dragons/minecraft/fauna-plus.git |
| Paquete base | com.skd.faunaplus |
| Licencia | CC BY-NC-SA 4.0 |

Port de Better Animals Plus (1.19) a NeoForge 26.1.2. Mod independiente, no comercial.

## Buenas practicas

- Un commit por cambio logico, build antes del JAR final, CHANGELOG al dia.
- Sin tags git.
- Actualizar grafo tras push.

## Particularidades del port a 26.1.2

- Render: API de render states. `BAPRenderState` (extiende `LivingEntityRenderState`) guarda la entidad; `ModelBAP<T>` conserva el `setupAnim(T, ...)` antiguo y lo invoca desde `setupAnim(BAPRenderState)`. Todos los modelos llaman `super(root)`.
- Atributos: `Attributes.TEMPT_RANGE` se anade a todas las entidades en `EntityRegistrarHandler.onEntityAttributes` (lo exige `TemptGoal`).
- Huevos de spawn: texturas propias por entidad (`textures/item/<id>_spawn_egg.png`), sin `template_spawn_egg`; definiciones en `assets/fauna_plus/items/`.
- Capas de capa (oso/lobo): aproximacion de una pasada (TODO).
- Pruebas: datapack local `fauna_test` (fuera del repo, en `run/saves/.../datapacks`) que invoca las 42 entidades con `PersistenceRequired`.
- Grafo: `.mcsrc/` y `.mcsrc_nf/` (fuentes decompiladas) fuera del grafo via `.graphifyignore`; usar `graphify update .`.
- CurseForge: `GAME_VERSIONS=9638,9639,10150,16082` (Client, Server, NeoForge, 26.1.2) verificado por API. La descripcion no se puede escribir por API (pegar `project_description.md` en la web); es neutra y comun a ambas ramas.
- Subida: `SPECTRA_ANNOUNCE=0` si no se quiere anuncio en Discord.
- Huevos lanzables (`EntityModEgg`): en 26.x `getItem()` puede llegar vacio al cliente al romperse el huevo (evento 3); `ItemStackTemplate.fromNonEmptyStack` lanza `IllegalStateException` y expulsa al jugador ("Error de protocolo de red"). Se usa `getDefaultItem()` como respaldo (corregido en NeoForge 26.1.2 beta.4, 26.2 beta.4, 26.3 beta.3, Forge 26.1.2 beta.3 / 26.2 y 26.3 beta.2, Fabric beta.2).
- Config y registro de biomas: NeoForge valida los defaults de la config durante el modloading, cuando aun no hay servidor ni registro dinamico de biomas. Los lookups (`BiomeListBuilder.collect`, `BiomeTypes.getBiomes`, `toBiomes`) usan `IMDLib.getStaticServerInstanceOrNull()` y devuelven vacio sin log; un `spawn_biomes` vacio en la config cae a los biomas por defecto de la entidad, resueltos en runtime (NeoForge 26.1.2 beta.5).
- Logros: los textos de `data/fauna_plus/advancement/*.json` usan claves `advancement.fauna_plus.<logro>.title|description[.N]` (segmentos numerados, se concatenan); cualquier logro nuevo debe anadir sus claves en `en_us` y los 12 idiomas. Revision de traducciones en `docs/lang_review_26_1_2.md`.
