package com.likekyle.client.module.render;

import com.likekyle.client.module.Module;
import com.likekyle.client.setting.Setting;

public class ESP extends Module {
    private Setting<Boolean> boxes = new Setting<>("Boxes", true, "Draw bounding boxes");
    private Setting<Boolean> skeleton = new Setting<>("Skeleton", false, "Draw skeletons");
    private Setting<Integer> lineWidth = new Setting<>("Line Width", 2, 1, 5, "ESP line width");

    public ESP() {
        super("ESP", "Render", "Shows player positions");
        addSetting(boxes);
        addSetting(skeleton);
        addSetting(lineWidth);
    }
}
