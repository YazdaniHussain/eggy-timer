<div align="center">

# 🥚 Eggy Timer

**A cute retro egg timer for your desktop. Pick your egg, press Start, and it tells you when it's done.**

[![Download](https://img.shields.io/badge/Download-EggyTimer.jar-ffb02e?style=for-the-badge&logo=openjdk&logoColor=3e2814)](https://github.com/YazdaniHussain/eggy-timer/releases/latest)
[![Java 21+](https://img.shields.io/badge/Java-21%2B-3e2814?style=for-the-badge&logo=openjdk&logoColor=white)](https://adoptium.net/)
[![Swing](https://img.shields.io/badge/UI-Java%20Swing-ff6b6b?style=for-the-badge)](#tech-stack)

<img src="docs/screenshots/hero.png" alt="Eggy Timer in light mode, dark mode and the done screen" width="900">

</div>

## Links

- **Download:** [EggyTimer.jar on the Releases page](https://github.com/YazdaniHussain/eggy-timer/releases/latest) (needs Java 21 or newer)
- **Source:** [src/com/eggytimer](src/com/eggytimer)
- **Author:** [yazdanihussain.github.io](https://yazdanihussain.github.io/)

## Why

Boiling an egg is simple, but timing it isn't. A phone timer works, but you have to remember how long a soft, jammy or hard egg takes, and the phone is usually somewhere else. Eggy Timer sits on your desktop, already knows the three common times, and shows a big, easy-to-read countdown with a little egg mascot.

It's also a small, complete Java desktop app: no libraries, just the JDK.

## Screenshots

| | | | |
|:-:|:-:|:-:|:-:|
| <img src="docs/screenshots/01-idle.png" width="200"><br>Ready to start | <img src="docs/screenshots/08-medium-preset.png" width="200"><br>Medium preset (7 min) | <img src="docs/screenshots/02-custom-time.png" width="200"><br>Custom time | <img src="docs/screenshots/03-running.png" width="200"><br>Boiling… |
| <img src="docs/screenshots/04-paused.png" width="200"><br>Paused (egg fades) | <img src="docs/screenshots/05-done.png" width="200"><br>Done! | <img src="docs/screenshots/06-dark-idle.png" width="200"><br>Dark mode | <img src="docs/screenshots/07-dark-running.png" width="200"><br>Dark mode, running |

These are real screenshots of the app running on Windows.

## Features

- **Three egg presets:**
  - **Soft boiled:** 4 minutes. Runny yolk, silky white.
  - **Medium boiled:** 7 minutes. Jammy yolk, firm white.
  - **Hard boiled:** 12 minutes. Fully set yolk and white.
- **Custom time:** pick **Custom** and set minutes (0–99) and seconds (0–59, in steps of 5).
- **Start, Pause/Resume and Reset.** Buttons turn on and off to match what the timer is doing, so you can't press Start twice.
- **Big pixel-art countdown** in an arcade font (`MM:SS`), with a status line under it: *tap start to begin*, *boiling…*, *paused* or *ready!*
- **Egg mascot:** fades while paused, and gets a warm glow with little stars when the egg is done.
- **Done alert:** a chime plays and a message pops up, for example *"Medium Boiled egg is done! Jammy yolk, firm white"*.
- **Sound on/off** toggle in the header.
- **Light and dark themes.** Switching keeps a running timer going.
- **Switching preset mid-boil** stops the current timer and shows the new time, ready to start.

## What I built and why

- **The timer is separate from the UI.** `CountdownTimer` knows nothing about Swing panels. It keeps the state (`IDLE`, `RUNNING`, `PAUSED`, `FINISHED`) and the seconds left, and tells any `TimerListener` on each tick and when it finishes. The UI just listens. That keeps the timing logic small and easy to reason about.
- **It ticks on the Swing timer, not a background thread.** `javax.swing.Timer` fires on the UI thread every second, so the panels can update directly without any thread-safety code.
- **One theme file.** Almost every colour and font comes from `RetroTheme`, with a light and a dark value for each. Switching theme flips one flag and rebuilds the main panel, so no screen can end up half light, half dark.
- **Hand-painted components.** The countdown, the mascot and the rounded buttons draw themselves with `Graphics2D` and anti-aliasing instead of default Swing widgets. That's what gives it the retro look.
- **Everything is bundled.** The arcade font, egg image, icon and chime live in `src/com/eggytimer/resources` and load from the classpath, so the single JAR runs anywhere Java does.
- **The chime plays on its own thread,** so the countdown and the UI never freeze while it plays.

## Architecture

```mermaid
flowchart TD
    Main["Main<br/>(starts on the Swing UI thread)"] --> App["EggyTimerApp<br/>window, icon, theme switch"]
    App --> MP["MainPanel<br/>wires everything together"]
    App --> CT["CountdownTimer<br/>state + seconds left<br/>javax.swing.Timer, 1 s tick"]

    MP --> TD["TimerDisplayPanel<br/>pixel countdown + status"]
    MP --> EM["EggMascotPanel<br/>egg image, fade, stars"]
    MP --> PP["PresetPanel<br/>Soft / Medium / Hard / Custom"]
    MP --> CP["ControlPanel<br/>Start, Pause/Resume, Reset"]

    PP -- "preset or custom time" --> MP
    CP -- "start / pause / reset" --> MP
    MP -- "start(), pause(), resume(), reset()" --> CT
    CT -- "onTick / onFinish<br/>(TimerListener)" --> MP

    MP --> SM["SoundManager<br/>finish.wav on its own thread"]
    RT["RetroTheme<br/>light + dark colours, fonts"] -.-> TD & EM & PP & CP
    EP["EggPreset<br/>name, seconds, description"] -.-> PP
```

## Tech stack

| Area | Used |
|---|---|
| Language | Java 21 |
| UI | Java Swing and Java 2D (`Graphics2D`), custom-painted components |
| Timing | `javax.swing.Timer` (1-second tick on the UI thread) |
| Sound | `javax.sound.sampled` (`Clip`) playing a bundled WAV |
| Assets | Bundled TTF arcade font, PNG egg and icon, WAV chime |
| Build | NetBeans project (Apache Ant, `build.xml`); also builds with plain `javac` |
| Dependencies | None outside the JDK |

## Run it locally

**Easiest: run the JAR**

1. Install Java 21 or newer (for example [Temurin](https://adoptium.net/)). Check with `java -version`.
2. Download `EggyTimer.jar` from the [Releases page](https://github.com/YazdaniHussain/eggy-timer/releases/latest).
3. Double-click it, or run:
   ```bash
   java -jar EggyTimer.jar
   ```

**From source with NetBeans**

Open the folder as a project in Apache NetBeans and press **Run**. The main class is `com.eggytimer.Main`.

**From source with just the JDK**

```bash
git clone https://github.com/YazdaniHussain/eggy-timer.git
cd eggy-timer
javac --release 21 -encoding UTF-8 -d out $(find src -name "*.java")
cp -r src/com/eggytimer/resources out/com/eggytimer/
java -cp out com.eggytimer.Main
```

(Use Git Bash, macOS or Linux for these commands.)

## Honest limits

- **It's a desktop app, not a web or phone app.** You need Java 21+ installed to run it.
- **Some symbols show as empty boxes on Windows.** The ▶ ⏸ ↺ on the buttons and the ⏱️ on the Custom card aren't in the fonts Swing uses there, so they draw as squares (you can see this in the screenshots). The preset icons draw as plain one-colour glyphs, not colour emoji.
- **Switching theme can show the done alert twice.** Each theme switch builds a new main panel and adds it as a timer listener without removing the old one. After you switch theme, a finished timer plays the chime and shows the "done" pop-up once per panel ever built.
- **Switching theme forgets your choice.** The rebuilt panel goes back to Soft boiled and the custom time resets to 3:00, even if a different timer is still running.
- **Header buttons are hard to read in dark mode.** *Sound ON* and *Light* keep their default dark text on the dark background.
- **The "Choose your egg" label is clipped** at the end, and long preset names like "Hard Boiled" touch the card edges.
- **The first second lags a little.** The buttons and display only switch to "running" on the first tick, one second after you press Start.
- **The egg's bounce barely shows.** It moves one pixel every few seconds, so it looks still.
- **Settings aren't saved.** Theme and sound go back to light mode with sound on every time you open the app.
- **No tests yet.** The `test` folder is empty.
- **Leftover files.** Copies of the font, images and sound also sit in `src/fonts`, `src/images` and `src/sounds`, and old build output is checked in under `build/` and `dist/`. The app only uses `src/com/eggytimer/resources`.

## Roadmap

- Fix the theme-switch bugs: remove the old panel's listener and keep the selected preset and custom time.
- Swap the missing symbols for drawn icons, and fix the dark-mode header text and the clipped label.
- Update the display the moment you press Start.
- Remember theme, sound and the last custom time between runs (`java.util.prefs`).
- A progress ring around the countdown (the theme already has colours for it).
- Unit tests for `CountdownTimer` and `TimeFormatter`.
- A native installer with `jpackage`, so people don't need Java installed.
- Clean out the duplicate resource folders and committed build output.

## Author

**Yazdani Hussain**, CSE student building AI-powered and full-stack projects.

- GitHub: [@YazdaniHussain](https://github.com/YazdaniHussain)
- Portfolio: [yazdanihussain.github.io](https://yazdanihussain.github.io/)
