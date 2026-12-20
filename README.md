# Nocturne Client

A calm, dark visual client for Minecraft Java **1.21.11** (Fabric).
Press **Right Shift** in game to open the menu.

## Features

| Category  | Modules |
|-----------|---------|
| HUD       | FPS, CPS, Keystrokes, Coordinates (+ facing, biome), Armor + durability, Ping, Speed, Clock, Target HUD |
| Visuals   | Fullbright, Zoom (hold **C**, cinematic camera), Winter Mode (snowy menus + snowflakes, auto-on 1 Dec – 7 Jan) |
| Cosmetics | Particle Trail (7 styles), Jump Circles, Aura (halo / spiral / orbit) — only you see them |
| Client    | Theme: accent colour (Violet, Ice, Rose, Mint, Gold, Chroma), chroma HUD text, panel opacity |

- **Edit HUD** (button in the menu): drag elements, they snap to edges and centre; right-click to hide one.
- Everything saves to `.minecraft/config/nocturne.json`.
- Keybinds can be changed in Options → Controls → Key Binds → *Nocturne Client*.

## Get the .jar — easiest way (no installs, uses GitHub)

1. Make a free GitHub account and create a new **empty repository**.
2. On the repo page click **Add file → Upload files**, drag in **everything inside this folder**
   (including the hidden `.github` folder), and commit.
3. Open the **Actions** tab. The *Build Nocturne Client* job starts by itself (about 3–5 minutes).
4. When it shows a green tick, open it and download **nocturne-client-jar** at the bottom. Unzip it to get the `.jar`.

The workflow automatically picks the right Fabric version numbers, so you don't have to.

## Build on your own PC (Windows)

1. Install **JDK 21** (e.g. Temurin from adoptium.net).
2. Check the numbers in `gradle.properties` against https://fabricmc.net/develop (choose 1.21.11) and update them if they differ.
3. Open a terminal in this folder and run `gradlew.bat build`.
4. The mod is in `build\libs\nocturne-client-1.0.0.jar`.

## Install

1. Install the **Fabric Loader** for 1.21.11 (fabricmc.net/use), or make a Fabric 1.21.11 profile in Prism / Modrinth / CurseForge.
2. Put the Nocturne `.jar` **and** **Fabric API** (modrinth.com/mod/fabric-api, 1.21.11 version) in the `mods` folder.
3. Works alongside Sodium and Iris.

## If the build fails

This code was written without being able to compile against Minecraft, so a small fix may be needed.
The spots most likely to need a tweak, because Minecraft changed them recently, are:
- `net.minecraft.client.gui.Click` in `ClickGuiScreen` / `HudEditorScreen` (the mouse-click method)
- `KeyBinding.Category.create(...)` in `NocturneClient`
- `addParticleClient(...)` in the cosmetic modules

Paste the error from the Actions log back to Claude and it can fix it.
