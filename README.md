<div align="center" style="text-align:center">
<div align="center" style="text-align:center">
<img src="https://raw.githubusercontent.com/ProfessorFichte/LevelZ-x-Spell-Engine/1.21.1/.media/images/banner.png" alt="LevelZ x Spell Engine">
</div>
<h1>LevelZ and Spell Engine Compatibility!</h1>
<a href="https://www.curseforge.com/minecraft/mc-mods/levelz-x-spell-engine"><img src="https://img.shields.io/badge/curseforge-black?style=for-the-badge&amp;logo=curseforge&amp;labelColor=black&amp;color=grey" alt="CurseForge"></a> <a href="https://modrinth.com/mod/levelz-x-spell-engine"><img src="https://img.shields.io/badge/modrinth-black?style=for-the-badge&amp;logo=modrinth&amp;labelColor=black&amp;color=grey" alt="Modrinth"></a> <a href="https://discord.com/invite/AShKd5XrTu"><img src="https://img.shields.io/discord/1209063880790376468?style=for-the-badge&amp;logo=discord&amp;label=discord&amp;labelColor=black&amp;color=grey" alt="Discord"></a> <a href="https://ko-fi.com/fichteee"><img src="https://img.shields.io/badge/donations-black?style=for-the-badge&amp;logo=kofi&amp;labelColor=black&amp;color=grey" alt="Ko-fi"></a> <a href="https://github.com/ProfessorFichte/LevelZ-x-Spell-Engine"><img src="https://img.shields.io/badge/github-black?style=for-the-badge&amp;logo=github&amp;labelColor=black&amp;color=grey" alt="GitHub"></a>
</div>

---

## 📂 Installation

### Required Mods

<table>
<thead><tr><th>Mod</th><th>Download</th></tr></thead>
<tbody>
<tr><td><b>Fabric API</b></td><td><a href="https://www.curseforge.com/minecraft/mc-mods/fabric-api"><img src="https://img.shields.io/badge/-CurseForge-F16436?style=flat-square&logo=curseforge&logoColor=white" alt="CurseForge"></a> <a href="https://modrinth.com/mod/fabric-api"><img src="https://img.shields.io/badge/-Modrinth-00AF5C?style=flat-square&logo=modrinth&logoColor=white" alt="Modrinth"></a></td></tr>
<tr><td><b>LevelZ</b> </td><td><a href="https://www.curseforge.com/minecraft/mc-mods/levelz"><img src="https://img.shields.io/badge/-CurseForge-F16436?style=flat-square&logo=curseforge&logoColor=white" alt="CurseForge"></a> <a href="https://modrinth.com/mod/levelz"><img src="https://img.shields.io/badge/-Modrinth-00AF5C?style=flat-square&logo=modrinth&logoColor=white" alt="Modrinth"></a></td></tr>
<tr><td><b>Spell Engine</b> </td><td><a href="https://www.curseforge.com/minecraft/mc-mods/spell-engine"><img src="https://img.shields.io/badge/-CurseForge-F16436?style=flat-square&logo=curseforge&logoColor=white" alt="CurseForge"></a> <a href="https://modrinth.com/mod/spell-engine"><img src="https://img.shields.io/badge/-Modrinth-00AF5C?style=flat-square&logo=modrinth&logoColor=white" alt="Modrinth"></a></td></tr>
</tbody></table>

---

## 🕹️ Features

LevelZ x Spell Engine is a small mod that lets [LevelZ](https://modrinth.com/mod/levelz) and [Spell Engine](https://modrinth.com/mod/spell-engine) work together. It lets you put LevelZ skill requirements on spells too.

### Weapon gate

If you hold a weapon LevelZ won't let you use yet, you can't cast spells with it either. Nothing to set up here, it reads whatever item restrictions you already have in LevelZ.

### Spell requirements

Spells can need a LevelZ skill level, several skills at once, or one of several skill groups. The spell tooltip shows what you need, gray once you have it and red while you don't. If you try anyway, you see "Needs Magic Level 8" above the hotbar.

<div align="center" style="text-align:center">
<img src="https://raw.githubusercontent.com/ProfessorFichte/LevelZ-x-Spell-Engine/1.21.1/.media/images/spell_tooltip_requirement.png" alt="Spell tooltip with the line Requires Archery Level 12">
</div>

### Tier requirements

Active spells also get a requirement based on their tier and school, so you don't have to list every spell. Magic, melee and archery spells are covered out of the box.

Everything can be changed or turned off, no datapack needed.

### Change or turn off the requirements

<details>
<summary><b>Show details</b></summary>

Everything this mod ships can be changed, no datapack needed. Open `config/levelz_se_requirements.json` (it's created on the first world start), add what you want and run `/reload`:

```json
{
  "tiers": {
    "archery": { "1": 2, "2": 5, "3": 10, "4": 15 }
  },
  "spells": {
    "rogues:mutilate": { "melee": 8, "agility": 4 },
    "archers:power_shot": {},
    "#mypack:holy_spells": { "magic": 5 }
  }
}
```

- `spells` - the spell needs exactly these skills, no matter what any other rule says. Empty braces mean no requirement at all. Spell tags work too, a single spell wins over a tag.
- `tiers` - new levels for all tier requirements of that skill. This replaces the whole table, so list every tier you need.

What to change for what:

<table>
<thead><tr><th>I want to turn off</th><th>Do this</th></tr></thead>
<tbody>
<tr><td>The requirement of one spell</td><td><code>"archers:power_shot": {}</code> under <code>spells</code></td></tr>
<tr><td>The tier requirements of one skill</td><td><code>"archery": {}</code> under <code>tiers</code></td></tr>
<tr><td>All tier requirements</td><td><code>tierRequirements</code> to <code>false</code> in <code>config/levelz_se.json</code></td></tr>
<tr><td>Everything this mod ships</td><td><code>builtInRequirements</code> to <code>false</code></td></tr>
<tr><td>The weapon gate</td><td><code>restrictCastingByWeaponLevel</code> to <code>false</code></td></tr>
<tr><td>All of it</td><td><code>restrictCastingByWeaponLevel</code>, <code>spellRequirements</code> and <code>tierRequirements</code> to <code>false</code>, and nothing in <code>config/levelz_se_requirements.json</code></td></tr>
</tbody>
</table>

In a datapack you turn off a shipped file with one at the same path: `{ "spells": [] }` for a spell requirement, `{ "skill": "magic", "tiers": {} }` for a tier requirement.

**Don't want to look up spell ids?** Run `/levelz_se export` (needs permission level 2). It writes every current requirement to `config/levelz_se_requirements_export.json` in the same format, so you can copy the lines you want to change.

**Want to start from scratch?** Set `builtInRequirements` to `false` in `config/levelz_se.json` and run `/reload`. Everything this mod ships is gone, only your own file and rules from datapacks and other mods are left. The spell schools are mapped in the shipped tier files, so `tiers` does nothing then unless a datapack brings its own.

The files this mod ships can also be replaced in a datapack with a file at the same path, e.g. `data/levelz_se/levelz_se/spell_requirement/archers/spirit_wolf.json`.

</details>

### When several rules match a spell

<details>
<summary><b>Show details</b></summary>

With `mergeMode: HIGHEST` (default) everything gets combined: all skills from all matching rules are needed, and if two rules ask for the same skill the higher level counts. So a class mod can ship Magic 8 for a spell and your modpack can add Melee 8 in its own file, and the spell needs both.

With `MOST_SPECIFIC`, a rule that names the spell directly beats a rule that only hits it through a tag, which beats tier rules. Only the strongest kind is used.

</details>

### A couple of things worth knowing

<details>
<summary><b>Show details</b></summary>

- LevelZ is Fabric only, so this is too.
- Rules are loaded on the server and sent to players, so `/reload` updates everything. If the reload fails, the old rules stay.
- Spell Engine has no "not allowed" result for a cast, so a blocked cast is sent as "on cooldown" and the HUD swaps that message for the skill one.
- If several skills are missing, the message lists all of them. `any_of` shows up as "Requires Archery Level 10 or Agility Level 6 and Luck Level 4".

</details>

---

## For Developers

### Spell requirement files

<details>
<summary><b>Show details</b></summary>

Rule files go in a datapack (or a mod) under:

```
data/NAMESPACE/levelz_se/spell_requirement/NAME.json
```

```json
{
  "spells": ["paladins:judgement", "#mypack:holy_spells"],
  "skills": { "melee": 8, "magic": 8 },
  "any_of": [ { "archery": 10 }, { "agility": 6, "luck": 4 } ]
}
```

<table>
<thead><tr><th>Field</th><th>Required</th><th>What it does</th></tr></thead>
<tbody>
<tr><td><code>spells</code></td><td>yes</td><td>Spell ids, or spell tags with a <code>#</code> in front</td></tr>
<tr><td><code>skills</code></td><td>no</td><td>All of these must be reached</td></tr>
<tr><td><code>any_of</code></td><td>no</td><td>At least one of these groups must be reached (a group can have several skills)</td></tr>
<tr><td><code>replace</code></td><td>no</td><td><code>true</code> throws away every non-replace rule for these spells, tier rules included</td></tr>
</tbody>
</table>

So two skills on one spell is just two entries in `skills`. The skill names are LevelZ's skill keys: constitution, melee, defense, archery, agility, magic, mining, smithing, farming, cooking, bartering, luck (or whatever your LevelZ setup has). A typo gets a warning in the log and that skill is ignored, so it never locks a spell. In `any_of` that means the group with the typo counts as reached.

</details>

### Tier requirement files

<details>
<summary><b>Show details</b></summary>

```
data/NAMESPACE/levelz_se/tier_requirement/NAME.json
```

```json
{
  "schools": ["spell_power:fire", "spell_power:frost"],
  "spells": ["#mypack:extra_magic_spells"],
  "skill": "magic",
  "tiers": { "1": 1, "2": 3, "3": 6, "4": 12 }
}
```

A spell counts if its school is in `schools` or it's in `spells`. Passives and modifiers never count, not even in a spell requirement file. Tiers above the highest entry use the highest one, tier 0 has no requirement.

The mod ships three of these (`levelz_se:magic`, `melee`, `archery`). To change them, put a file with the same path in your datapack, e.g. `data/levelz_se/levelz_se/tier_requirement/magic.json`.

</details>

### Magic skill buff

<details>
<summary><b>Show details</b></summary>

Ships a small overlay that adds `spell_power:generic` scaling to LevelZ's "magic" skill (+0.2 per level), next to that skill's normal bonuses. It's not called `default.json` on purpose, a file with the same path would hide LevelZ's real one and all the other skills with it. It needs `"replace": true`, because LevelZ counts every skill entry it reads and refuses to load if the ids don't add up.

</details>

### Config

<details>
<summary><b>Show details</b></summary>

`config/levelz_se.json`, also editable through Cloth Config:

- `restrictCastingByWeaponLevel` - weapon gate on/off (on)
- `builtInRequirements` - use the requirements this mod ships (on), yours keep working when it's off
- `spellRequirements` - use the spell requirement files (on)
- `tierRequirements` - use the tier requirement files (on)
- `creativeBypass` - creative players ignore everything (on)
- `mergeMode` - `HIGHEST` or `MOST_SPECIFIC`
- `showMetRequirements` - also show requirements you already have in tooltips (on)

On a server the server's settings apply to every player, also after `/reload`. Only `showMetRequirements` is read from each player's own file.

</details>

---

## 🙌 Credits

<details>
<summary><b>Show credits</b></summary>

<table>
<thead><tr><th>Who</th><th>Contribution</th></tr></thead>
<tbody>
<tr><td>Daedelus</td><td>Created the amazing Spell Engine API!</td></tr>
</tbody></table>

</details>

---

<div align="center" style="text-align:center">
<h3>Check out my other RPG-themed mods!</h3>
<!-- BANNERS:own -->
<table>
<tbody>
<tr><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/additional-rpg-jewelry"><img src="https://raw.githubusercontent.com/ProfessorFichte/More-RPG-Library/1.21.1/.media/small_banners/additional_jewelry_banner_275x220.png" alt="Additional RPG Jewelry"></a></td><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/archers-expansion"><img src="https://raw.githubusercontent.com/ProfessorFichte/More-RPG-Library/1.21.1/.media/small_banners/archers_expansion_banner_275x220.png" alt="Archers Expansion"></a></td><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/bard-more-rpg-classes"><img src="https://raw.githubusercontent.com/ProfessorFichte/More-RPG-Library/1.21.1/.media/small_banners/bard_banner_275x220.png" alt="Bard"></a></td></tr>
<tr><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/berserker-rpg-class"><img src="https://raw.githubusercontent.com/ProfessorFichte/More-RPG-Library/1.21.1/.media/small_banners/berserker_banner_275x220.png" alt="Berserker"></a></td><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/elemental-wizards-rpg"><img src="https://raw.githubusercontent.com/ProfessorFichte/More-RPG-Library/1.21.1/.media/small_banners/elemental_wizards_banner_275x220.png" alt="Elemental Wizards"></a></td><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/forcemaster-rpg-class"><img src="https://raw.githubusercontent.com/ProfessorFichte/More-RPG-Library/1.21.1/.media/small_banners/forcemaster_banner_275x220.png" alt="Forcemaster"></a></td></tr>
<tr><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/loot-n-explore"><img src="https://raw.githubusercontent.com/ProfessorFichte/More-RPG-Library/1.21.1/.media/small_banners/loot_n_explore_banner_275x220.png" alt="Loot &amp; Explore"></a></td><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/witcher-rpg-class"><img src="https://raw.githubusercontent.com/ProfessorFichte/More-RPG-Library/1.21.1/.media/small_banners/witcher_banner_275x220.png" alt="Witcher"></a></td><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/more-rpg-classes-skill-tree"><img src="https://raw.githubusercontent.com/ProfessorFichte/More-RPG-Library/1.21.1/.media/small_banners/mrpgc_skilltree_banner_275x220.png" alt="MRPGC Skill Tree Add-On"></a></td></tr>
<tr><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/more-relics-rpg"><img src="https://raw.githubusercontent.com/ProfessorFichte/More-RPG-Library/1.21.1/.media/small_banners/more_relics_banner_275x220.png" alt="More Relics"></a></td></tr>
</tbody>
</table>
<!-- /BANNERS:own -->
</div>

<div align="center" style="text-align:center">
<h3>Discover more of the RPG Series by Daedelus</h3>
<!-- BANNERS:series -->
<table>
<tbody>
<tr><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/archers"><img src="https://media.forgecdn.net/attachments/755/169/archers_full_275.png" alt="Archers"></a></td><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/paladins-and-priests"><img src="https://media.forgecdn.net/attachments/755/170/paladins_full_275.png" alt="Paladins"></a></td><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/wizards"><img src="https://media.forgecdn.net/attachments/755/171/wizards_full_275.png" alt="Wizards"></a></td></tr>
<tr><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/rogues-and-warriors"><img src="https://media.forgecdn.net/attachments/899/332/rogues_full_bg_275.png" alt="Rogues"></a></td><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/jewelry"><img src="https://media.forgecdn.net/attachments/760/387/jewelry_full_275.png" alt="Jewelry"></a></td><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/relics-rpg"><img src="https://media.forgecdn.net/attachments/1103/296/relics_275-png.png" alt="Relics"></a></td></tr>
<tr><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/arsenal-rpg-series"><img src="https://media.forgecdn.net/attachments/1103/295/arsenal_full_275-png.png" alt="Arsenal"></a></td><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/armory-rpg-series"><img src="https://media.forgecdn.net/attachments/1311/866/armory_275-png.png" alt="Armory"></a></td><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/skill-tree"><img src="https://media.forgecdn.net/attachments/1311/865/skilltree_275-png.png" alt="Skill Tree"></a></td></tr>
</tbody>
</table>
<!-- /BANNERS:series -->
</div>

<div align="center" style="text-align:center">
<h3>More RPG content by other Spell Engine devs</h3>
<!-- BANNERS:others -->
<table>
<tbody>
<tr><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/anarchy-rpg"><img src="https://media.forgecdn.net/attachments/1358/177/anarchy-png.png" alt="Anarchy"></a></td><td align="center" style="text-align:center"><a href="https://www.curseforge.com/minecraft/mc-mods/mercenaries-and-artificers"><img src="https://media.forgecdn.net/attachments/1346/857/merc_275-png.png" alt="Mercenaries and Artificers"></a></td><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/death-knights"><img src="https://media.forgecdn.net/attachments/953/998/death_knights_275_2.png" alt="Death Knights"></a></td></tr>
</tbody>
</table>
<!-- /BANNERS:others -->
</div>

---

<div align="center" style="text-align:center">
<p>Questions, bugs or ideas? Join the <a href="https://discord.com/invite/AShKd5XrTu">Discord</a> or open an issue on <a href="https://github.com/ProfessorFichte/LevelZ-x-Spell-Engine/issues">GitHub</a>.</p>
</div>
