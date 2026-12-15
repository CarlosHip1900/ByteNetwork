package com.carloship.craft.rpg.player.stat;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.minestom.server.item.Material;

import static com.carloship.craft.sdk.utils.TextUtils.DMM;

@Getter
@RequiredArgsConstructor
public enum Stats implements IStat{

    MANA(Material.POTION, "Mana", 100, 1000, 1);

    private final Material icon;
    @Getter(AccessLevel.NONE) private final String rawTitle;
    private final double minValue, maxValue, regenValue;

    @Override
    public Component getTitle() {
        return DMM(rawTitle);
    }

    @Override
    public String getNamespace() {
        return name().toLowerCase();
    }
}
