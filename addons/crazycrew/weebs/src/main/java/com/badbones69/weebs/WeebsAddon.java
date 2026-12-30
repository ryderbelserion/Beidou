package com.badbones69.weebs;

import com.ryderbelserion.tinker.addons.api.Extension;

public class WeebsAddon extends Extension {

    @Override
    public void onEnable() {
        info("Guten Tag!");
    }

    @Override
    public void onDisable() {
        info("Guten Nacht!");
    }
}