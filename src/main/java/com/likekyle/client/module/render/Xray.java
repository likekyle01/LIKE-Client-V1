package com.likekyle.client.module.render;

import com.likekyle.client.module.Module;
import com.likekyle.client.setting.Setting;

public class Xray extends Module {
    private Setting<Boolean> ores = new Setting<>("Ores", true, "Show ores");
    private Setting<Boolean> chests = new Setting<>("Chests", true, "Show chests");

    public Xray() {
        super("Xray", "Render", "See through blocks to find items");
        addSetting(ores);
        addSetting(chests);
    }
}
