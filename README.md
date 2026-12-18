# Mythoria: Lost Realms

Dark-fantasy, singleplayer-focused Fabric expansion for Minecraft 26.3.

## Build
- JDK 25
- Minecraft 26.3
- Fabric Loader 0.19.5+
- Fabric API 0.169.4+26.3
- Fabric Loom 1.17 / Gradle 9.6

Run `gradle build` (or use the included GitHub Actions workflow). The built JAR is placed in `build/libs/`.

## Current foundation (0.1.0)
- Fabric project and CI build workflow
- Initial Mythoria item registrations: Bloodsteel Ingot, Dusk Crystal, Demon Heart, Dragon Relic
- Ashen Tome starter guide with Polish and English item names
- Dark-fantasy naming and rarity tiers

## Planned content roadmap
1. Equipment: Bloodsteel, Gravewarden, Dread Knight and Dragonforged weapon/armor sets.
2. World generation: ruined keeps, catacombs, demon shrines, dragon lairs and cursed villages.
3. Creatures: ash hounds, wraiths, cave stalkers, corrupted knights and tameable dusk ravens.
4. Boss encounters: The Hollow King, Matriarch of Ash, and Vyrm the Last Wyrm.
5. Progression: boss keys, relic crafting, lore pages, advancements and exploration rewards.
6. Presentation: custom models, item textures, particles, sounds and a dedicated tome screen.

## Important
This is the initial source foundation, not the finished feature-complete mod. The advanced mobs, bosses, structures, custom models and full book UI still need implementation and in-game testing. Minecraft 26.3 changed several modding APIs; verify the exact build against the current Fabric toolchain before distributing the JAR.
