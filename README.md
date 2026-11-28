# ⚔️ Adventure Game — 2D Multithreaded Java RPG

[![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![GUI](https://img.shields.io/badge/GUI-Java%20Swing-blue?style=for-the-badge)](https://docs.oracle.com/javase/8/docs/technotes/guides/swing/)
[![Architecture](https://img.shields.io/badge/Architecture-OOP%20%7C%20Multithreaded-brightgreen?style=for-the-badge)]()
[![License](https://img.shields.io/badge/License-MIT-yellow?style=for-the-badge)](LICENSE)

An interactive, turn-based grid exploration RPG developed in **Java** utilizing **Swing GUI** and real-time **Java Multithreading**. The game features modular character classes, distinct enemy archetypes, tactical item synergies, live quest tracking, and an asynchronous combat system with real-time quick-time dodging mechanics.

---

## 🌟 Key Features

### 🧵 Real-Time Multithreaded Combat System
- **Asynchronous Execution**: Combat encounters run independently on background worker threads (`CombatTask`), leaving the Swing Event Dispatch Thread (EDT) completely responsive.
- **Quick-Time Dodging**: When enemies prepare counterattacks, a timed 4-second dodge window is initiated via `Thread.sleep()`.
- **Interrupt-Driven Reaction**: Pressing the `SPACEBAR` signals the Swing EDT to trigger `combatThread.interrupt()`, cutting short the sleep duration immediately.
- **Tactical Recoil Mechanics**: Successfully dodging neutralizes incoming damage and inflicts **2 HP recoil damage** back to the enemy. Unsuccessful dodges result in full enemy attack damage.
- **Dynamic Visual Battle Prompts**: The GUI provides color-coded feedback (`DODGE NOW` in red, `DODGED!` in green, `HIT TAKEN!` in crimson).

### 🛡️ Polymorphic Character Classes
- **Warrior**: Specializes in physical strength. Damage is multiplied when holding `STRENGTH` items (e.g., broadswords).
- **Mage**: Casts arcane spells scaling with intelligence. Suffers magical recoil unless shielding with a `MAGIC` item.
- **Rogue**: Strikes with high dexterity. Dodges incoming counterattacks entirely when equipped with a `STEALTH` item.
- **Paladin**: Holy frontline knight. Deals hybrid damage ($\text{Strength} + \lfloor \frac{\text{Intelligence}}{2} \rfloor$), scales with both `STRENGTH` and `MAGIC` artifacts, and channels *Divine Grace* to heal +1 HP on every strike.

### 👹 Tiered Enemy Archetypes
- **Goblin (`G`)**: Fast skirmisher (6–10 HP) wielding a poisoned dagger dealing 2 damage.
- **Orc (`O`)**: Heavy brute (12–18 HP) wielding a crushing club dealing 3 damage. Dodging is critical against brute attacks.
- **Dragon Boss (`B`)**: Formidable elite boss (20–30 HP, larger 36px render size) unleashing scorching fire breath for 4 damage.
- **Encounter Scaling**: Dungeon encounters are procedurally generated using weighted distributions.

### 📜 Live Quest & Progression System
- **Varied Objectives**: `DEFEAT` enemies, `COLLECT` items, and `RECRUIT` party members.
- **Real-Time Progress Counters**: Quests display live status (e.g., `Defeat 3 enemies (1/3)`).
- **Party Level-Up**: Completing quests boosts the entire party's stats by 25% ($\times 1.25$).

### 🖥️ Rich Swing GUI & Architecture
- **Interactive Grid View**: Visual 2D map rendering entities, party position, items, and enemies.
- **Party & Inspection Panels**: View full party member stats (Strength, Dexterity, Intelligence, Charisma, HP) and equipped inventories.
- **Integrated Combat Log**: Standard output (`System.out`) is safely redirected via a custom `PrintStream` into an in-game scrollable log pane.

---

## 🎮 Controls & Gameplay

| Key | Action |
| :--- | :--- |
| `W` / `UP ARROW` | Move North |
| `S` / `DOWN ARROW` | Move South |
| `A` / `LEFT ARROW` | Move West |
| `D` / `RIGHT ARROW` | Move East |
| `SPACEBAR` | **Dodge Enemy Attack** (during active combat window) |

1. **Character Creation**: Launch the game, name your hero, and choose your starting class (`Warrior`, `Mage`, `Rogue`, or `Paladin`).
2. **Exploration**: Walk around the $5 \times 5$ dungeon grid. Step onto tiles with items, party members, or enemies.
3. **Recruitment & Items**: Expand your party to up to 3 members and equip items onto party members to activate class perks.
4. **Combat**: Engage enemies in turn-based battle. Strike first, watch for the **"DODGE NOW"** prompt, and time your spacebar press to avoid damage and inflict recoil!
5. **Victory**: Complete all assigned quests to win the game.

---

## 🏗️ Project Architecture

```
Adventure-Game/
│
├── src/
│   └── game/
│       ├── characters/        # Entity hierarchy & class specializations
│       │   ├── GameEntity.java      # Base combatant class (HP, damage handling)
│       │   ├── PartyMember.java     # Base playable character (level, stats, items)
│       │   ├── Warrior.java         # Physical strength specialist
│       │   ├── Mage.java            # Arcane spellcaster with recoil mechanic
│       │   ├── Rogue.java           # Evasive dexterity attacker
│       │   ├── Paladin.java         # Hybrid holy knight with self-heal
│       │   ├── Stats.java           # Attributes (STR, DEX, INT, CHR, maxHP)
│       │   ├── Enemy.java           # Base enemy entity
│       │   ├── Goblin.java          # Agile enemy archetype
│       │   ├── Orc.java             # Armored brute archetype
│       │   └── BossDragon.java      # Elite boss archetype
│       │
│       ├── core/              # World simulation & grid logic
│       │   ├── Cell.java            # Grid tile containing world objects
│       │   ├── Direction.java       # Cardinal movement directions
│       │   ├── GameWorld.java       # Grid coordinates, spawn tables, game loop
│       │   └── Interactable.java    # Interaction interface
│       │
│       ├── gui/               # Swing interface & multithreaded tasks
│       │   ├── GameWindow.java          # Main JFrame singleton & combat thread manager
│       │   ├── GameWorldPanel.java      # Grid rendering canvas
│       │   ├── CombatTask.java          # Background Runnable for combat timing
│       │   ├── MovementAdapter.java     # Keyboard event listener (WASD + Space)
│       │   ├── PartyPanel.java          # Party overview list UI
│       │   ├── PartyMemberPanel.java    # Detailed stats & items UI
│       │   ├── QuestPanel.java          # Quests list view UI
│       │   ├── DialogueHelper.java      # Dialog prompts & combat selection
│       │   └── JTextAreaOutputStream.java # Console log redirection to GUI
│       │
│       ├── items/             # Modular inventory system
│       │   ├── Item.java            # World item entity
│       │   └── ItemType.java        # STRENGTH, MAGIC, STEALTH
│       │
│       └── quests/            # Quest lifecycle management
│           ├── Quest.java           # Quest model with live progress tracking
│           ├── QuestManager.java    # Objective completion & party levelling
│           └── QuestType.java       # DEFEAT, COLLECT, RECRUIT
│
├── DesignDocument.md          # Technical design specification
├── notes.md                   # Step-by-step engineering implementation notes
└── README.md                  # Project documentation
```

---

## ⚡ Multithreading Design Pattern

Combat timing relies on decoupled thread interaction between the Swing Event Dispatch Thread (EDT) and a dedicated combat worker thread:

```mermaid
sequenceDiagram
    autonumber
    actor Player
    participant EDT as Swing EDT (MovementAdapter / GameWindow)
    participant Worker as Combat Worker Thread (CombatTask)
    participant Model as Game Entities (PartyMember / Enemy)

    Player->>EDT: Steps onto Enemy cell / initiates fight
    EDT->>Worker: Starts new Thread(CombatTask)
    Worker->>Model: PartyMember attacks Enemy
    Worker->>EDT: gameWindow.enableDodge(true) ["DODGE NOW"]
    Note over Worker: Thread.sleep(4000) (Waiting for player reaction)
    alt Player dodges in time
        Player->>EDT: Presses SPACE
        EDT->>Worker: registerDodge() -> combatThread.interrupt()
        Note over Worker: InterruptedException caught; dodge marked successful
        Worker->>Model: Enemy takes 2 HP recoil damage
    else Player fails to dodge
        Note over Worker: 4000ms expires without interruption
        Worker->>Model: Enemy attacks PartyMember
    end
    Worker->>EDT: gameWindow.enableDodge(false) & refresh()
    Worker->>EDT: Check victory/defeat conditions
```

---

## 🚀 Getting Started

### Prerequisites
- **Java Development Kit (JDK)**: Version 17 or higher installed and added to your system `PATH`.
  ```bash
  java -version
  javac -version
  ```

### Compilation

#### Windows (PowerShell)
```powershell
javac -d bin -cp src (Get-ChildItem -Path src -Filter *.java -Recurse | ForEach-Object { $_.FullName })
```

#### Linux / macOS (Bash)
```bash
javac -d bin -cp src $(find src -name "*.java")
```

### Running the Game

```bash
java -cp bin game.gui.GameWindow
```

---

## 🧪 OOP Principles Applied

- **Polymorphism & Dynamic Binding**: Unified `attack()` and `interact()` method signatures resolved at runtime across all `PartyMember` and `Enemy` subclasses.
- **Inheritance Hierarchies**: Clean separation between base entities (`GameEntity`), playable characters (`PartyMember`), and adversaries (`Enemy`).
- **Encapsulation**: Guarded access to character statistics, quest states, and combat threads through well-defined accessor/mutator methods.
- **Decoupled Event-Driven UI**: Key listeners decouple input processing from combat state execution via thread interruptions.

---

## 📄 License
This project is open-source and available under the [MIT License](LICENSE).
