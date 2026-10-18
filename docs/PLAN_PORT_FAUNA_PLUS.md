# Plan de ruta - Port Fauna Plus (NeoForge 1.21.1)

Fuente: Better Animals Plus 1.19 (CC BY-NC-SA 4.0).
Licencia: CC BY-NC-SA 4.0 (no comercial, share-alike). Mod independiente.

## Tandas

1. imdlib (36 archivos) - portar a 1.21.1 NeoForge.
2. Infraestructura (main, registro, config, eventos, network) - adaptar de Architectury/Fabric a NeoForge.
3. Entidades (40+) - portar por grupos de 5-8.
4. Bloques/items - adaptar.
5. Client (render, modelos, texturas).
6. Data gen (loot, lang, item models).
7. Build + runServer + runClient.
8. CurseForge (beta) bajo CC BY-NC-SA 4.0.

## Estado actual

- Scaffold creado (build OK).
- imdlib copiado, sin portar (errores de compilacion por APIs 1.19).
- common no copiado todavia.

## Siguiente paso

Tanda 1: portar imdlib (imports + APIs) hasta compilar.
