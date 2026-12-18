# Mein SMP Mod - Card Powers

NeoForge 1.21.1 mod. Cards are items. You can own **two** at once. Install it on the server **and** every client.

## How cards work
- Cards are ordinary items. Keep them anywhere in your inventory, move them, drop them, trade them.
- You can carry **at most 2 cards**, and never the same card twice. This counts your inventory, the item on
  your cursor, and your ender chest. Bundles and shulker boxes refuse cards, so they cannot be used to cheat.
  Chests in the world are not counted.
- Anything that would break the limit is undone: you cannot pick up a card you already have or a third card,
  and a card you craft that you are not allowed is taken back and its ingredients are returned.
- Everyone gets one random level 1 card the first time they join a world or server.
- Hold a card and press `R` for ability 1 or `V` for ability 2 (level 2+). Abilities only work while that card
  is in your hand, and the card HUD only shows while you hold one.
- Passives work while the card is in your inventory (not the ender chest).

## Dying and killing
- Die to anything except a player (mobs, fall, lava, pets...): you lose one random card, and it is destroyed.
- Die to a player: you lose one random card and the killer takes it, at the level it had.
- You keep your other card through death (it comes back when you respawn, it does not drop).
- If the killer cannot take it (already has 2 cards, or owns that card), they pick one of their cards to
  level up instead. If both of their cards are max level, an Upgrade Card drops where you died.

## Commands
- `/cards info`, `/cards list`, `/cards upgrade` (reopens the picker if you closed it)
- Operators: `/cards give <player> <card>`, `/cards remove <player> <card>`, `/cards level <player> <card> <1-3>`

## Cards and recipes
Every card is a 3x3 recipe: 4 of the corner item, 4 diamonds on the edges, 1 center item.

| Card | Passive | Ability 1 | Ability 2 | Corners / Center |
|---|---|---|---|---|
| Ember | Fire immunity | Flame Burst (20s) | Inferno Dash (35s) | blaze rod / ghast tear |
| Tide | Water breathing, fast swimming | Riptide Wave (20s) | Healing Rain (60s) | prismarine crystals / nautilus shell |
| Gale | No fall damage | Leap (12s) | Cyclone (40s) | breeze rod / phantom membrane |
| Stone | Resistance I while sneaking | Quake (25s) | Bulwark (60s) | obsidian / netherite scrap |
| Shadow | Night vision | Blink (15s) | Vanish (50s) | echo shard / eye of ender |
| Storm | Speed I | Smite (25s) | Thunderclap (45s) | lightning rod / trident |
| Vitality | Two extra hearts | Mend (30s) | Life Drain (60s) | golden apple / totem of undying |
| Hunter | +15% arrow damage | Reveal (30s) | Adrenaline (60s) | spectral arrow / crossbow |

**Upgrade Card** (right-click, then choose a card): diamond blocks in the corners, amethyst shards on the edges,
netherite ingot in the middle.

## Levels
Level 1: passive and ability 1. Level 2: ability 2. Level 3: 25% shorter cooldowns. Higher levels also make
abilities stronger. Vanish hides your armor and held items too.

## Config
`config/meinsmpmod-server.toml` (override per world in `<world>/serverconfig/`): cooldown multiplier, damage multiplier.

## Build
`./gradlew build` (jar in `build/libs/`), or `./gradlew runClient` to test.
