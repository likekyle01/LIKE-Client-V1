package com.likekyle.client.module.combat;

import com.likekyle.client.module.Module;
import com.likekyle.client.setting.Setting;
import com.likekyle.client.manager.EventManager;
import com.likekyle.client.event.TickEvent;

public class CrystalAura extends Module {
    private Setting<Double> range = new Setting<>("Range", 5.0, 1.0, 10.0, "Attack range");
    private Setting<Boolean> autoSwitch = new Setting<>("Auto Switch", true, "Automatically switch to crystals");
    private Setting<Boolean> rotate = new Setting<>("Rotate", true, "Rotate to targets");

    public CrystalAura() {
        super("Crystal Aura", "Combat", "Automatically attacks end crystals");
        addSetting(range);
        addSetting(autoSwitch);
        addSetting(rotate);
    }

    @EventManager.Subscribe
    public void onTick(TickEvent event) {
        if (!isEnabled()) return;
        // Implementation here
    }
}
