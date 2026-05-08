package com.likekyle.client.module.render;

import com.likekyle.client.module.Module;
import com.likekyle.client.setting.Setting;

public class Nametags extends Module {
    private Setting<Double> scale = new Setting<>("Scale", 1.0, 0.5, 2.0, "Nametag scale");
    private Setting<Boolean> showHealth = new Setting<>("Show Health", true, "Display health bars");

    public Nametags() {
        super("Nametags", "Render", "Enhanced player nametags");
        addSetting(scale);
        addSetting(showHealth);
    }
}
