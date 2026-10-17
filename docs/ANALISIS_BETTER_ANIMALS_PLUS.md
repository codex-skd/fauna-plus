# Analisis - Better Animals Plus -> Fauna Plus (NeoForge 1.21.1)

Fuente: C:/Users/llagu/Downloads/Ancient Warfare 2 PORT/betteranimalsplus-1.19
Licencia: CC BY-NC-SA 4.0 (no comercial, share-alike). Mod independiente, no puede entrar en Warhost (GPL).

## Tamano

- 254 Java, ~31k lineas.
- Multi-loader: common / fabric / forge.
- 40+ entidades (mamiferos, aves, peces, artropodos, etc.).
- Modelos a mano (no GeckoLib), texturas propias, sonidos.

## Cambios 1.19 -> 1.21.1 (resumen)

- Entity attributes, goals, rendering (ModelPart, LayerDefinition).
- Block entities / items / loot tables / data components (1.20.5+).
- Biome modifiers para spawns.
- Multi-loader: elegir solo NeoForge (como el resto del ecosistema).

## Plan propuesto

1. Scaffolding NeoForge 21.1.259 (hecho).
2. Portar common a NeoForge, modulo por modulo (entidades, items, bloques).
3. Adaptar render (ModelPart) y animaciones.
4. Datagen loot/lang/item models.
5. Build + runServer + runClient.
6. CurseForge (beta) bajo CC BY-NC-SA 4.0.

## Riesgos

- Volumen grande; conviene portar por tandas (5-10 entidades por iteracion).
- Licencia NC: no Rewards en CurseForge.
- Assets propios: verificar permisos de sonidos/texturas.
