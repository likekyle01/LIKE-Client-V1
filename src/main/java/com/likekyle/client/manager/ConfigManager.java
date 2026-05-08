package com.likekyle.client.manager;

import com.google.gson.*;
import com.likekyle.client.LIKEClientMod;
import com.likekyle.client.module.Module;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ConfigManager {
    private final Path configDir = Paths.get(System.getProperty("user.home"), ".likeclient");
    private final Path configFile = configDir.resolve("config.json");
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public ConfigManager() {
        try {
            Files.createDirectories(configDir);
        } catch (IOException e) {
            LIKEClientMod.LOGGER.error("Failed to create config directory", e);
        }
    }

    public void loadConfig() {
        try {
            if (Files.exists(configFile)) {
                String content = new String(Files.readAllBytes(configFile));
                JsonObject json = JsonParser.parseString(content).getAsJsonObject();

                // Load module states
                if (json.has("modules")) {
                    JsonObject modulesJson = json.getAsJsonObject("modules");
                    ModuleManager manager = LIKEClientMod.getInstance().getModuleManager();

                    for (Module module : manager.getModules()) {
                        if (modulesJson.has(module.getName())) {
                            boolean enabled = modulesJson.get(module.getName()).getAsBoolean();
                            if (enabled) {
                                module.enable();
                            }
                        }
                    }
                }
            }
        } catch (IOException e) {
            LIKEClientMod.LOGGER.error("Failed to load config", e);
        }
    }

    public void saveConfig() {
        try {
            JsonObject json = new JsonObject();
            JsonObject modulesJson = new JsonObject();

            for (Module module : LIKEClientMod.getInstance().getModuleManager().getModules()) {
                modulesJson.addProperty(module.getName(), module.isEnabled());
            }

            json.add("modules", modulesJson);

            Files.write(configFile, gson.toJson(json).getBytes());
        } catch (IOException e) {
            LIKEClientMod.LOGGER.error("Failed to save config", e);
        }
    }
}
