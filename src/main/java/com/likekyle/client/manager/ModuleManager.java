package com.likekyle.client.manager;

import com.likekyle.client.module.Module;
import com.likekyle.client.module.combat.*;
import com.likekyle.client.module.movement.*;
import com.likekyle.client.module.render.*;
import com.likekyle.client.module.utility.*;
import com.likekyle.client.module.player.*;
import com.likekyle.client.module.misc.*;
import java.util.*;
import java.util.stream.Collectors;

public class ModuleManager {
    private final List<Module> modules = new ArrayList<>();
    private final EventManager eventManager;

    public ModuleManager(EventManager eventManager) {
        this.eventManager = eventManager;
        registerModules();
    }

    private void registerModules() {
        // Combat
        addModule(new CrystalAura());
        addModule(new AutoTotem());
        addModule(new AimAssist());
        addModule(new Reach());
        addModule(new Velocity());
        addModule(new TriggerBot());

        // Movement
        addModule(new Sprint());
        addModule(new Speed());
        addModule(new Flight());
        addModule(new LongJump());
        addModule(new Step());

        // Render
        addModule(new ESP());
        addModule(new Tracers());
        addModule(new Fullbright());
        addModule(new Nametags());
        addModule(new Xray());

        // Utility
        addModule(new AutoReconnect());
        addModule(new ChatCommands());
        addModule(new FriendSystem());
        addModule(new Waypoints());
        addModule(new DiscordRPC());

        // Player
        addModule(new NoFall());
        addModule(new Scaffold());

        // Misc
        addModule(new FPS());
        addModule(new Ping());
    }

    private void addModule(Module module) {
        modules.add(module);
        eventManager.register(module);
    }

    public List<Module> getModules() {
        return modules;
    }

    public List<Module> getModulesByCategory(String category) {
        return modules.stream()
                .filter(m -> m.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    public Module getModule(String name) {
        return modules.stream()
                .filter(m -> m.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    public void toggleModule(String name) {
        Module module = getModule(name);
        if (module != null) {
            module.toggle();
        }
    }
}
