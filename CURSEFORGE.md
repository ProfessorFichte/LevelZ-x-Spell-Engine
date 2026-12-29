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

<div class="spoiler"><p>Everything this mod ships can be changed, no datapack needed. Open <code>config/levelz_se_requirements.json</code> (it's created on the first world start), add what you want and run <code>/reload</code>:</p><pre><code>{<br>  &quot;tiers&quot;: {<br>    &quot;archery&quot;: { &quot;1&quot;: 2, &quot;2&quot;: 5, &quot;3&quot;: 10, &quot;4&quot;: 15 }<br>  },<br>  &quot;spells&quot;: {<br>    &quot;rogues:mutilate&quot;: { &quot;melee&quot;: 8, &quot;agility&quot;: 4 },<br>    &quot;archers:power_shot&quot;: {},<br>    &quot;#mypack:holy_spells&quot;: { &quot;magic&quot;: 5 }<br>  }<br>}</code></pre><ul><li><code>spells</code> - the spell needs exactly these skills, no matter what any other rule says. Empty braces mean no requirement at all. Spell tags work too, a single spell wins over a tag.</li><li><code>tiers</code> - new levels for all tier requirements of that skill. This replaces the whole table, so list every tier you need.</li></ul><p>What to change for what:</p><table><thead><tr><th>I want to turn off</th><th>Do this</th></tr></thead><tbody><tr><td>The requirement of one spell</td><td><code>"archers:power_shot": {}</code> under <code>spells</code></td></tr><tr><td>The tier requirements of one skill</td><td><code>"archery": {}</code> under <code>tiers</code></td></tr><tr><td>All tier requirements</td><td><code>tierRequirements</code> to <code>false</code> in <code>config/levelz_se.json</code></td></tr><tr><td>Everything this mod ships</td><td><code>builtInRequirements</code> to <code>false</code></td></tr><tr><td>The weapon gate</td><td><code>restrictCastingByWeaponLevel</code> to <code>false</code></td></tr><tr><td>All of it</td><td><code>restrictCastingByWeaponLevel</code>, <code>spellRequirements</code> and <code>tierRequirements</code> to <code>false</code>, and nothing in <code>config/levelz_se_requirements.json</code></td></tr></tbody></table><p>In a datapack you turn off a shipped file with one at the same path: <code>{ "spells": [] }</code> for a spell requirement, <code>{ "skill": "magic", "tiers": {} }</code> for a tier requirement.</p><p><strong>Don't want to look up spell ids?</strong> Run <code>/levelz_se export</code> (needs permission level 2). It writes every current requirement to <code>config/levelz_se_requirements_export.json</code> in the same format, so you can copy the lines you want to change.</p><p><strong>Want to start from scratch?</strong> Set <code>builtInRequirements</code> to <code>false</code> in <code>config/levelz_se.json</code> and run <code>/reload</code>. Everything this mod ships is gone, only your own file and rules from datapacks and other mods are left. The spell schools are mapped in the shipped tier files, so <code>tiers</code> does nothing then unless a datapack brings its own.</p><p>The files this mod ships can also be replaced in a datapack with a file at the same path, e.g. <code>data/levelz_se/levelz_se/spell_requirement/archers/spirit_wolf.json</code>.</p></div>

### When several rules match a spell

<div class="spoiler"><p>With <code>mergeMode: HIGHEST</code> (default) everything gets combined: all skills from all matching rules are needed, and if two rules ask for the same skill the higher level counts. So a class mod can ship Magic 8 for a spell and your modpack can add Melee 8 in its own file, and the spell needs both.</p><p>With <code>MOST_SPECIFIC</code>, a rule that names the spell directly beats a rule that only hits it through a tag, which beats tier rules. Only the strongest kind is used.</p></div>

### A couple of things worth knowing

<div class="spoiler"><ul><li>LevelZ is Fabric only, so this is too.</li><li>Rules are loaded on the server and sent to players, so <code>/reload</code> updates everything. If the reload fails, the old rules stay.</li><li>Spell Engine has no "not allowed" result for a cast, so a blocked cast is sent as "on cooldown" and the HUD swaps that message for the skill one.</li><li>If several skills are missing, the message lists all of them. <code>any_of</code> shows up as "Requires Archery Level 10 or Agility Level 6 and Luck Level 4".</li></ul></div>

---

## For Developers

### Spell requirement files

<div class="spoiler"><p>Rule files go in a datapack (or a mod) under:</p><pre><code>data/NAMESPACE/levelz_se/spell_requirement/NAME.json</code></pre><pre><code>{<br>  &quot;spells&quot;: [&quot;paladins:judgement&quot;, &quot;#mypack:holy_spells&quot;],<br>  &quot;skills&quot;: { &quot;melee&quot;: 8, &quot;magic&quot;: 8 },<br>  &quot;any_of&quot;: [ { &quot;archery&quot;: 10 }, { &quot;agility&quot;: 6, &quot;luck&quot;: 4 } ]<br>}</code></pre><table><thead><tr><th>Field</th><th>Required</th><th>What it does</th></tr></thead><tbody><tr><td><code>spells</code></td><td>yes</td><td>Spell ids, or spell tags with a <code>#</code> in front</td></tr><tr><td><code>skills</code></td><td>no</td><td>All of these must be reached</td></tr><tr><td><code>any_of</code></td><td>no</td><td>At least one of these groups must be reached (a group can have several skills)</td></tr><tr><td><code>replace</code></td><td>no</td><td><code>true</code> throws away every non-replace rule for these spells, tier rules included</td></tr></tbody></table><p>So two skills on one spell is just two entries in <code>skills</code>. The skill names are LevelZ's skill keys: constitution, melee, defense, archery, agility, magic, mining, smithing, farming, cooking, bartering, luck (or whatever your LevelZ setup has). A typo gets a warning in the log and that skill is ignored, so it never locks a spell. In <code>any_of</code> that means the group with the typo counts as reached.</p></div>

### Tier requirement files

<div class="spoiler"><pre><code>data/NAMESPACE/levelz_se/tier_requirement/NAME.json</code></pre><pre><code>{<br>  &quot;schools&quot;: [&quot;spell_power:fire&quot;, &quot;spell_power:frost&quot;],<br>  &quot;spells&quot;: [&quot;#mypack:extra_magic_spells&quot;],<br>  &quot;skill&quot;: &quot;magic&quot;,<br>  &quot;tiers&quot;: { &quot;1&quot;: 1, &quot;2&quot;: 3, &quot;3&quot;: 6, &quot;4&quot;: 12 }<br>}</code></pre><p>A spell counts if its school is in <code>schools</code> or it's in <code>spells</code>. Passives and modifiers never count, not even in a spell requirement file. Tiers above the highest entry use the highest one, tier 0 has no requirement.</p><p>The mod ships three of these (<code>levelz_se:magic</code>, <code>melee</code>, <code>archery</code>). To change them, put a file with the same path in your datapack, e.g. <code>data/levelz_se/levelz_se/tier_requirement/magic.json</code>.</p></div>

### Magic skill buff

<div class="spoiler"><p>Ships a small overlay that adds <code>spell_power:generic</code> scaling to LevelZ's "magic" skill (+0.2 per level), next to that skill's normal bonuses. It's not called <code>default.json</code> on purpose, a file with the same path would hide LevelZ's real one and all the other skills with it. It needs <code>"replace": true</code>, because LevelZ counts every skill entry it reads and refuses to load if the ids don't add up.</p></div>

### Config

<div class="spoiler"><p><code>config/levelz_se.json</code>, also editable through Cloth Config:</p><ul><li><code>restrictCastingByWeaponLevel</code> - weapon gate on/off (on)</li><li><code>builtInRequirements</code> - use the requirements this mod ships (on), yours keep working when it's off</li><li><code>spellRequirements</code> - use the spell requirement files (on)</li><li><code>tierRequirements</code> - use the tier requirement files (on)</li><li><code>creativeBypass</code> - creative players ignore everything (on)</li><li><code>mergeMode</code> - <code>HIGHEST</code> or <code>MOST_SPECIFIC</code></li><li><code>showMetRequirements</code> - also show requirements you already have in tooltips (on)</li></ul><p>On a server the server's settings apply to every player, also after <code>/reload</code>. Only <code>showMetRequirements</code> is read from each player's own file.</p></div>

---

## 🙌 Credits

<div class="spoiler"><table><thead><tr><th>Who</th><th>Contribution</th></tr></thead><tbody><tr><td>Daedelus</td><td>Created the amazing Spell Engine API!</td></tr></tbody></table></div>

---

<div align="center" style="text-align:center">
<h3>Check out my other RPG-themed mods!</h3>
<table>
<tbody>
<tr><td align="center" style="text-align:center"><a href="https://www.curseforge.com/minecraft/mc-mods/additional-rpg-jewelry"><img src="https://raw.githubusercontent.com/ProfessorFichte/More-RPG-Library/1.21.1/.media/small_banners/additional_jewelry_banner_275x220.png" alt="Additional RPG Jewelry"></a></td><td align="center" style="text-align:center"><a href="https://www.curseforge.com/minecraft/mc-mods/archers-expansion"><img src="https://raw.githubusercontent.com/ProfessorFichte/More-RPG-Library/1.21.1/.media/small_banners/archers_expansion_banner_275x220.png" alt="Archers Expansion"></a></td><td align="center" style="text-align:center"><a href="https://www.curseforge.com/minecraft/mc-mods/bard-more-rpg-classes"><img src="https://raw.githubusercontent.com/ProfessorFichte/More-RPG-Library/1.21.1/.media/small_banners/bard_banner_275x220.png" alt="Bard"></a></td></tr>
<tr><td align="center" style="text-align:center"><a href="https://www.curseforge.com/minecraft/mc-mods/berserker-rpg-class"><img src="https://raw.githubusercontent.com/ProfessorFichte/More-RPG-Library/1.21.1/.media/small_banners/berserker_banner_275x220.png" alt="Berserker"></a></td><td align="center" style="text-align:center"><a href="https://www.curseforge.com/minecraft/mc-mods/elemental-wizards-rpg-class"><img src="https://raw.githubusercontent.com/ProfessorFichte/More-RPG-Library/1.21.1/.media/small_banners/elemental_wizards_banner_275x220.png" alt="Elemental Wizards"></a></td><td align="center" style="text-align:center"><a href="https://www.curseforge.com/minecraft/mc-mods/forcemaster-rpg-class"><img src="https://raw.githubusercontent.com/ProfessorFichte/More-RPG-Library/1.21.1/.media/small_banners/forcemaster_banner_275x220.png" alt="Forcemaster"></a></td></tr>
<tr><td align="center" style="text-align:center"><a href="https://www.curseforge.com/minecraft/mc-mods/loot-n-explore"><img src="https://raw.githubusercontent.com/ProfessorFichte/More-RPG-Library/1.21.1/.media/small_banners/loot_n_explore_banner_275x220.png" alt="Loot &amp; Explore"></a></td><td align="center" style="text-align:center"><a href="https://www.curseforge.com/minecraft/mc-mods/witcher-rpg-class"><img src="https://raw.githubusercontent.com/ProfessorFichte/More-RPG-Library/1.21.1/.media/small_banners/witcher_banner_275x220.png" alt="Witcher"></a></td><td align="center" style="text-align:center"><a href="https://www.curseforge.com/minecraft/mc-mods/mrpgc-skill-tree"><img src="https://raw.githubusercontent.com/ProfessorFichte/More-RPG-Library/1.21.1/.media/small_banners/mrpgc_skilltree_banner_275x220.png" alt="MRPGC Skill Tree Add-On"></a></td></tr>
<tr><td align="center" style="text-align:center"><a href="https://www.curseforge.com/minecraft/mc-mods/more-relics-more-rpg-content"><img src="https://raw.githubusercontent.com/ProfessorFichte/More-RPG-Library/1.21.1/.media/small_banners/more_relics_banner_275x220.png" alt="More Relics"></a></td></tr>
</tbody>
</table>
</div>

<div align="center" style="text-align:center">
<h3>Discover more of the RPG Series by Daedelus</h3>
<table>
<tbody>
<tr><td align="center" style="text-align:center"><a href="https://www.curseforge.com/minecraft/mc-mods/archers"><img src="https://media.forgecdn.net/attachments/755/169/archers_full_275.png" alt="Archers"></a></td><td align="center" style="text-align:center"><a href="https://www.curseforge.com/minecraft/mc-mods/paladins-and-priests"><img src="https://media.forgecdn.net/attachments/755/170/paladins_full_275.png" alt="Paladins"></a></td><td align="center" style="text-align:center"><a href="https://www.curseforge.com/minecraft/mc-mods/wizards"><img src="https://media.forgecdn.net/attachments/755/171/wizards_full_275.png" alt="Wizards"></a></td></tr>
<tr><td align="center" style="text-align:center"><a href="https://www.curseforge.com/minecraft/mc-mods/rogues-and-warriors"><img src="https://media.forgecdn.net/attachments/899/332/rogues_full_bg_275.png" alt="Rogues"></a></td><td align="center" style="text-align:center"><a href="https://www.curseforge.com/minecraft/mc-mods/jewelry"><img src="https://media.forgecdn.net/attachments/760/387/jewelry_full_275.png" alt="Jewelry"></a></td><td align="center" style="text-align:center"><a href="https://www.curseforge.com/minecraft/mc-mods/relics-rpg"><img src="https://media.forgecdn.net/attachments/1103/296/relics_275-png.png" alt="Relics"></a></td></tr>
<tr><td align="center" style="text-align:center"><a href="https://www.curseforge.com/minecraft/mc-mods/arsenal-rpg-series"><img src="https://media.forgecdn.net/attachments/1103/295/arsenal_full_275-png.png" alt="Arsenal"></a></td><td align="center" style="text-align:center"><a href="https://www.curseforge.com/minecraft/mc-mods/armory-rpg-series"><img src="https://media.forgecdn.net/attachments/1311/866/armory_275-png.png" alt="Armory"></a></td><td align="center" style="text-align:center"><a href="https://www.curseforge.com/minecraft/mc-mods/skill-tree"><img src="https://media.forgecdn.net/attachments/1311/865/skilltree_275-png.png" alt="Skill Tree"></a></td></tr>
</tbody>
</table>
</div>

<div align="center" style="text-align:center">
<h3>More RPG content by other Spell Engine devs</h3>
<table>
<tbody>
<tr><td align="center" style="text-align:center"><a href="https://www.curseforge.com/minecraft/mc-mods/rpg-minibosses-forsaken-adventurers"><img src="https://media.forgecdn.net/attachments/1358/177/anarchy-png.png" alt="Anarchy"></a></td><td align="center" style="text-align:center"><a href="https://www.curseforge.com/minecraft/mc-mods/mercenaries-and-artificers"><img src="https://media.forgecdn.net/attachments/1346/857/merc_275-png.png" alt="Mercenaries and Artificers"></a></td><td align="center" style="text-align:center"><a href="https://www.curseforge.com/minecraft/mc-mods/death-knights"><img src="https://media.forgecdn.net/attachments/953/998/death_knights_275_2.png" alt="Death Knights"></a></td></tr>
</tbody>
</table>
</div>

---

<div align="center" style="text-align:center">
<p>Questions, bugs or ideas? Join the <a href="https://discord.com/invite/AShKd5XrTu">Discord</a> or open an issue on <a href="https://github.com/ProfessorFichte/LevelZ-x-Spell-Engine/issues">GitHub</a>.</p>
</div>
