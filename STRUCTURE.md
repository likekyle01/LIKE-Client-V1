# Project Structure Guide

## Directory Hierarchy

```
LIKE-Client-V1/
├── src/
│   └── main/
│       ├── java/com/likekyle/client/
│       │   ├── LIKEClientMod.java              ← Main entry point
│       │   │
│       │   ├── event/                          ← Event system
│       │   │   ├── Event.java                  ← Base event class
│       │   │   ├── TickEvent.java              ← Tick event
│       │   │   ├── KeyInputEvent.java          ← Key input event
│       │   │   └── RenderEvent.java            ← Render event
│       │   │
│       │   ├── manager/                        ← Core managers
│       │   │   ├── EventManager.java           ← Event bus dispatcher
│       │   │   ├── ModuleManager.java          ← Module registry
│       │   │   ├── ConfigManager.java          ← Config save/load
│       │   │   └── KeybindManager.java         ← Keybind handling
│       │   │
│       │   ├── module/                         ← All modules
│       │   │   ├── Module.java                 ← Base module class
│       │   │   │
│       │   │   ├── combat/                     ← Combat modules
│       │   │   │   ├── CrystalAura.java
│       │   │   │   ├── AutoTotem.java
│       │   │   │   ├── AimAssist.java
│       │   │   │   ├── Reach.java
│       │   │   │   ├── Velocity.java
│       │   │   │   └── TriggerBot.java
│       │   │   │
│       │   │   ├── movement/                   ← Movement modules
│       │   │   │   ├── Sprint.java
│       │   │   │   ├── Speed.java
│       │   │   │   ├── Flight.java
│       │   │   │   ├── LongJump.java
│       │   │   │   └── Step.java
│       │   │   │
│       │   │   ├── render/                     ← Render modules
│       │   │   │   ├── ESP.java
│       │   │   │   ├── Tracers.java
│       │   │   │   ├── Fullbright.java
│       │   │   │   ├── Nametags.java
│       │   │   │   └── Xray.java
│       │   │   │
│       │   │   ├── utility/                    ← Utility modules
│       │   │   │   ├── AutoReconnect.java
│       │   │   │   ├── ChatCommands.java
│       │   │   │   ├── FriendSystem.java
│       │   │   │   ├── Waypoints.java
│       │   │   │   └── DiscordRPC.java
│       │   │   │
│       │   │   ├── player/                     ← Player modules
│       │   │   │   ├── NoFall.java
│       │   │   │   └── Scaffold.java
│       │   │   │
│       │   │   └── misc/                       ← Misc modules
│       │   │       ├── FPS.java
│       │   │       └── Ping.java
│       │   │
│       │   ├── setting/                        ← Settings system
│       │   │   └── Setting.java                ← Generic setting class
│       │   │
│       │   ├── ui/                             ← GUI components
│       │   │   ├── ClickGUI.java               ← Main GUI renderer
│       │   │   ├── CategoryPanel.java          ← Category panel
│       │   │   ├── ModuleButton.java           ← Module button
│       │   │   ├── SettingSlider.java          ← Slider component
│       │   │   └── theme/
│       │   │       └── Theme.java              ← Theme/color manager
│       │   │
│       │   ├── util/                           ← Utilities
│       │   │   ├── RenderUtil.java             ← Rendering helpers
│       │   │   ├── PlayerUtil.java             ← Player utilities
│       │   │   ├── MathUtil.java               ← Math helpers
│       │   │   └── ChatUtil.java               ← Chat utilities
│       │   │
│       │   └── mixin/                          ← Mixins
│       │       ├── MixinGameRenderer.java      ← Render hook
│       │       ├── MixinMouseKeyboardInput.java ← Input hook
│       │       ├── MixinEntity.java            ← Entity hook
│       │       └── MixinClientPlayerEntity.java ← Player hook
│       │
│       └── resources/
│           ├── fabric.mod.json                 ← Fabric metadata
│           ├── likeclient.mixins.json          ← Mixin config
│           └── assets/likeclient/
│               ├── icon.png                    ← Mod icon
│               ├── textures/
│               └── lang/
│                   └── en_us.json              ← Language file
│
├── gradle/                                     ← Gradle wrapper
├── build.gradle                                ← Build configuration
├── gradle.properties                           ← Gradle properties
├── settings.gradle                             ← Settings
├── README.md                                   ← Documentation
├── STRUCTURE.md                                ← This file
└── LICENSE                                     ← MIT License
```

## Module System

Each module extends `Module.java` and:
1. Defines name, category, and description
2. Adds settings via `addSetting()`
3. Implements event handlers with `@EventManager.Subscribe`
4. Manages enable/disable logic

## Event System

Modules react to events:
- `TickEvent` - Called every game tick
- `KeyInputEvent` - Called on key press
- `RenderEvent` - Called during render
- Custom events can be created

## Configuration Hierarchy

```
Config (Global)
├── Modules
│   ├── Module A
│   │   ├── Enabled: true/false
│   │   ├── Keybind: key code
│   │   └── Settings
│   │       ├── Setting 1: value
│   │       └── Setting 2: value
│   └── Module B
│       └── ...
└── UI
    ├── Theme
    ├── Scale
    └── Positions
```

## Adding a New Module

1. Create class in appropriate category folder
2. Extend `Module` class
3. Define settings in constructor
4. Implement event handlers
5. Register in `ModuleManager.registerModules()`

## Color Scheme

- **Background**: `#1a1a2e` (Dark navy)
- **Header**: `#0f3460` (Dark blue)
- **Accent**: `#00d4ff` (Cyan)
- **Text**: `#ffffff` (White)
- **Disabled**: `#444444` (Gray)

## Best Practices

1. **Keep modules focused** - One responsibility per module
2. **Use settings for customization** - Don't hardcode values
3. **Handle enabled/disabled states** - Check `isEnabled()` in events
4. **Document code** - Add JavaDoc comments
5. **Optimize rendering** - Cache calculations
6. **Test thoroughly** - Check for conflicts with other modules
7. **Follow naming conventions** - PascalCase for classes, camelCase for methods
