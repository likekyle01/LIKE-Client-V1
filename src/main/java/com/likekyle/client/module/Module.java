package com.likekyle.client.module;

import com.likekyle.client.LIKEClientMod;
import com.likekyle.client.setting.Setting;
import java.util.*;

public abstract class Module {
    private final String name;
    private final String category;
    private final String description;
    private boolean enabled = false;
    private int keyBind = 0;
    protected final List<Setting> settings = new ArrayList<>();

    public Module(String name, String category, String description) {
        this.name = name;
        this.category = category;
        this.description = description;
        LIKEClientMod.getInstance().getEventManager().register(this);
    }

    public void enable() {
        if (!enabled) {
            enabled = true;
            onEnable();
        }
    }

    public void disable() {
        if (enabled) {
            enabled = false;
            onDisable();
        }
    }

    public void toggle() {
        if (enabled) {
            disable();
        } else {
            enable();
        }
    }

    public void onEnable() {}

    public void onDisable() {}

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public int getKeyBind() {
        return keyBind;
    }

    public void setKeyBind(int key) {
        this.keyBind = key;
    }

    public List<Setting> getSettings() {
        return settings;
    }

    protected void addSetting(Setting setting) {
        settings.add(setting);
    }
}
