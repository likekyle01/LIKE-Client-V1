# LIKE Client V1

A modern, lightweight Minecraft PvP utility client for Fabric with customizable GUI and advanced features.

## Features

### Combat Modules
- **Crystal Aura** - Automatically attacks end crystals
- **Auto Totem** - Automatically places totems
- **Aim Assist** - Assists aiming at targets
- **Reach** - Increases attack reach safely
- **Velocity** - Reduces knockback velocity
- **TriggerBot** - Automatically clicks when aiming at targets

### Movement Modules
- **Sprint** - Automatically sprints forward
- **Speed** - Increases movement speed
- **Flight** - Allows flying
- **LongJump** - Increases jump distance
- **Step** - Step up blocks automatically

### Render Modules
- **ESP** - Shows player positions with boxes
- **Tracers** - Draws lines to nearby players
- **Fullbright** - Increases world brightness
- **Nametags** - Enhanced player nametags
- **Xray** - See through blocks to find items

### Utility Modules
- **AutoReconnect** - Automatically reconnects to server
- **Chat Commands** - Execute commands through chat
- **Friend System** - Manage friend list
- **Waypoints** - Manage waypoint markers
- **Discord RPC** - Shows status in Discord

### Misc Features
- **ClickGUI** - Beautiful, animated GUI with smooth transitions
- **HUD Editor** - Drag and drop HUD elements
- **Module Search** - Quick module search bar
- **Keybind System** - Customize keybinds per module
- **Config System** - Save/load configurations
- **Notifications** - In-game notifications
- **Theme Customization** - Dark modern theme with cyan accents

## Project Structure

```
LIKE-Client-V1/
├── src/main/java/com/likekyle/client/
│   ├── LIKEClientMod.java              # Main mod entry point
│   ├── event/                          # Event system
│   │   ├── Event.java
│   │   ├── TickEvent.java
│   │   ├── KeyInputEvent.java
│   │   └── RenderEvent.java
│   ├── manager/                        # Core managers
│   │   ├── EventManager.java           # Event bus
│   │   ├── ModuleManager.java          # Module management
│   │   └── ConfigManager.java          # Configuration handling
│   ├── module/                         # Module system
│   │   ├── Module.java                 # Base module class
│   │   ├── combat/                     # Combat modules
│   │   ├── movement/                   # Movement modules
│   │   ├── render/                     # Render modules
│   │   ├── utility/                    # Utility modules
│   │   ├── player/                     # Player modules
│   │   └── misc/                       # Misc modules
│   ├── setting/                        # Settings system
│   │   └── Setting.java
│   ├── ui/                             # GUI components
│   │   ├── ClickGUI.java               # Main GUI
│   │   └── CategoryPanel.java          # Panel rendering
│   └── mixin/                          # Mixins for hooks
│       ├── MixinGameRenderer.java
│       └── MixinMouseKeyboardInput.java
├── src/main/resources/
│   ├── fabric.mod.json                 # Fabric config
│   └── likeclient.mixins.json          # Mixin config
├── build.gradle                        # Gradle configuration
├── gradle.properties                   # Gradle properties
├── settings.gradle                     # Gradle settings
└── README.md                           # This file
```

## Building

### Prerequisites
- Java 17 or higher
- Gradle

### Build Commands

```bash
# Build the mod
./gradlew build

# Clean build
./gradlew clean build

# Run in development
./gradlew runClient
```

The compiled JAR will be in `build/libs/`

## Installation

1. Install Fabric Loader from [fabricmc.net](https://fabricmc.net)
2. Download the Fabric API for your Minecraft version
3. Place the mod JAR in your `.minecraft/mods` folder
4. Launch Minecraft with the Fabric profile

## Usage

### Opening the GUI
- Press `Right Shift` (configurable) to open the ClickGUI

### Module Management
- Click module names to toggle them
- Drag panel headers to move them
- Click category arrows to expand/collapse

### Keybinds
- Configure module keybinds in the GUI settings
- Each module can have its own toggle key

### Configuration
- Settings are automatically saved to `~/.likeclient/config.json`
- Modify individual module settings in the GUI

## Performance Tips

1. **Disable Unused Modules** - Only enable modules you need
2. **Reduce ESP/Render Distance** - Lower settings improve FPS
3. **Limit Entity Rendering** - Disable advanced render modules on weak PCs
4. **Update Java** - Use Java 17+ for better performance
5. **Allocate RAM** - Assign at least 2GB to Minecraft

## Creating New Modules

### Basic Module Template

```java
package com.likekyle.client.module.your.category;

import com.likekyle.client.module.Module;
import com.likekyle.client.setting.Setting;
import com.likekyle.client.manager.EventManager;
import com.likekyle.client.event.TickEvent;

public class YourModule extends Module {
    private Setting<Boolean> someSetting = new Setting<>("Setting Name", true, "Description");

    public YourModule() {
        super("Your Module", "Category", "Module description");
        addSetting(someSetting);
    }

    @EventManager.Subscribe
    public void onTick(TickEvent event) {
        if (!isEnabled()) return;
        // Your implementation here
    }
}
```

### Register in ModuleManager

Add to `ModuleManager.registerModules()`:

```java
addModule(new YourModule());
```

## Code Style

- Use PascalCase for class names
- Use camelCase for variables and methods
- Use UPPER_SNAKE_CASE for constants
- Add comments for complex logic
- Keep methods focused and single-responsibility

## Configuration Files

The client stores configuration in `~/.likeclient/`:
- `config.json` - Module states and global settings

## Troubleshooting

### GUI Not Showing
- Ensure key is not bound to another action
- Check if ClickGUI module is enabled
- Verify Fabric is properly installed

### Modules Not Working
- Check module is enabled in GUI
- Verify correct Minecraft version (1.20.4)
- Check game logs for errors

### Performance Issues
- Disable expensive render modules
- Lower ESP render distance
- Reduce active modules

## Contributing

To contribute:
1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## License

MIT License - See LICENSE file for details

## Disclaimer

This client is for educational purposes. Users are responsible for complying with server rules and Terms of Service. The developers are not liable for bans or penalties.

## Support

For issues and feature requests, please open an issue on GitHub.
