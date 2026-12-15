package com.carloship.craft.rpg.player.skill;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.minestom.server.item.Material;

import static com.carloship.craft.sdk.utils.TextUtils.DMM;

@Getter
@RequiredArgsConstructor
public enum Skills implements ISkill {

    MINING(Material.GOLDEN_PICKAXE, "Mining", 1.0),
    COMBAT(Material.WOODEN_SWORD, "Combat", 0.5);

    private final Material icon;
    @Getter(AccessLevel.NONE) private final String rawTitle;
    private final double defaultXp;

    @Override
    public String getNamespace() {
        return name().toLowerCase();
    }

    @Override
    public Component getTitle() {
        return DMM(rawTitle);
    }

    public static ISkill fromName(String skillId) {
        for (Skills value : Skills.values()) {
            return value.getNamespace().equalsIgnoreCase(skillId) ? value : null;
        }

        return null;
    }
}
