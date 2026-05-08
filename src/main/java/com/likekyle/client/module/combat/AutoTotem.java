package com.likekyle.client.module.combat;

import com.likekyle.client.module.Module;
import com.likekyle.client.setting.Setting;

public class AutoTotem extends Module {
    private Setting<Boolean> swapBack = new Setting<>("Swap Back", true, "Swap back after placing totem");
    private Setting<Integer> health = new Setting<>("Health Threshold", 8, 1, 20, "Health to place totem at");

    public AutoTotem() {
        super("Auto Totem", "Combat", "Automatically places totems");
        addSetting(swapBack);
        addSetting(health);
    }
}
