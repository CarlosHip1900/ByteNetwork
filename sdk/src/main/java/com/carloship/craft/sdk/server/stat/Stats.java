package com.carloship.craft.sdk.server.stat;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.minestom.server.item.Material;

import java.util.Arrays;
import java.util.List;

import static com.carloship.craft.sdk.utils.TextUtils.DMM;

@Getter
@RequiredArgsConstructor
public enum Stats implements Stat {

    HEALTH(StatCategory.RPG, Material.APPLE, "Health", 20, 1000, 2.0),
    HEALTH_REGEN(StatCategory.RPG, Material.GOLDEN_APPLE, "Health Regen", 0, 500, 0.5),
    MANA(StatCategory.RPG, Material.POTION, "Mana", 100, 1000, 1.0),
    STAMINA(StatCategory.RPG, Material.FEATHER, "Stamina", 0, 100, 5.0),
    STRENGTH(StatCategory.RPG, Material.IRON_SWORD, "Strength", 0, 500, 0.0),
    DEFENSE(StatCategory.RPG, Material.IRON_CHESTPLATE, "Defense", 0, 500, 0.0),
    AGILITY(StatCategory.RPG, Material.RABBIT_FOOT, "Agility", 0, 250, 0.0),
    VITALITY(StatCategory.RPG, Material.REDSTONE, "Vitality", 0, 250, 0.0),
    LUCK(StatCategory.RPG, Material.EMERALD, "Luck", 0, 200, 0.0),
    CRIT_CHANCE(StatCategory.RPG, Material.FLINT, "Crit Chance", 0, 100, 0.0),
    CRIT_DAMAGE(StatCategory.RPG, Material.BLAZE_POWDER, "Crit Damage", 0, 500, 0.0),
    MOVEMENT_SPEED(StatCategory.RPG, Material.LEATHER_BOOTS, "Movement Speed", 50, 400, 0.0),
    TENACITY(StatCategory.RPG, Material.SHIELD, "Tenacity", 0, 100, 0.0),

    TRUE_DEFENSE(StatCategory.SKYBLOCK, Material.CHAINMAIL_CHESTPLATE, "True Defense", 0, 200, 0.0),
    ABILITY_DAMAGE(StatCategory.SKYBLOCK, Material.BLAZE_ROD, "Ability Damage", 0, 1000, 0.0),
    ATTACK_SPEED(StatCategory.SKYBLOCK, Material.SUGAR, "Bonus Attack Speed", 0, 100, 0.0),
    FEROCITY(StatCategory.SKYBLOCK, Material.NETHER_STAR, "Ferocity", 0, 500, 0.0),
    SWING_RANGE(StatCategory.SKYBLOCK, Material.STICK, "Swing Range", 0, 10, 0.0),
    MINING_SPEED(StatCategory.SKYBLOCK, Material.IRON_PICKAXE, "Mining Speed", 0, 10000, 0.0),
    MINING_FORTUNE(StatCategory.SKYBLOCK, Material.DIAMOND_PICKAXE, "Mining Fortune", 0, 2000, 0.0),
    PRISTINE(StatCategory.SKYBLOCK, Material.AMETHYST_SHARD, "Pristine", 0, 50, 0.0),
    FARMING_FORTUNE(StatCategory.SKYBLOCK, Material.IRON_HOE, "Farming Fortune", 0, 2000, 0.0),
    FORAGING_FORTUNE(StatCategory.SKYBLOCK, Material.IRON_AXE, "Foraging Fortune", 0, 2000, 0.0),
    FISHING_SPEED(StatCategory.SKYBLOCK, Material.FISHING_ROD, "Fishing Speed", 0, 500, 0.0),
    SEA_CREATURE_CHANCE(StatCategory.SKYBLOCK, Material.PRISMARINE_SHARD, "Sea Creature Chance", 0, 100, 0.0),
    MAGIC_FIND(StatCategory.SKYBLOCK, Material.LAPIS_LAZULI, "Magic Find", 0, 500, 0.0),
    PET_LUCK(StatCategory.SKYBLOCK, Material.BONE, "Pet Luck", 0, 200, 0.0),
    COMBAT_WISDOM(StatCategory.SKYBLOCK, Material.EXPERIENCE_BOTTLE, "Combat Wisdom", 0, 500, 0.0),
    MINING_WISDOM(StatCategory.SKYBLOCK, Material.CLOCK, "Mining Wisdom", 0, 500, 0.0),
    FARMING_WISDOM(StatCategory.SKYBLOCK, Material.WHEAT, "Farming Wisdom", 0, 500, 0.0),
    FORAGING_WISDOM(StatCategory.SKYBLOCK, Material.OAK_SAPLING, "Foraging Wisdom", 0, 500, 0.0),

    RED_SUGAR_AFFINITY(StatCategory.DEEP_ROCK, Material.REDSTONE_BLOCK, "Red Sugar Affinity", 0, 200, 0.0),
    RESUPPLY_EFFICIENCY(StatCategory.DEEP_ROCK, Material.CHEST, "Resupply Efficiency", 0, 200, 0.0),
    DEPOSIT_SPEED(StatCategory.DEEP_ROCK, Material.HOPPER, "Deposit Speed", 0, 300, 0.0),
    THROW_FORCE(StatCategory.DEEP_ROCK, Material.SNOWBALL, "Throw Force", 0, 250, 0.0),
    FLARE_RECHARGE(StatCategory.DEEP_ROCK, Material.TORCH, "Flare Recharge", 0, 200, 0.0),
    POWER_ATTACK_COOLDOWN(StatCategory.DEEP_ROCK, Material.GOLDEN_PICKAXE, "Power Attack Haste", 0, 100, 0.0),
    SLOWDOWN_RESISTANCE(StatCategory.DEEP_ROCK, Material.SLIME_BALL, "Slowdown Resistance", 0, 100, 0.0),
    ELEMENTAL_INSULATION(StatCategory.DEEP_ROCK, Material.FIRE_CHARGE, "Elemental Insulation", 0, 100, 0.0),
    REVIVE_SPEED(StatCategory.DEEP_ROCK, Material.TOTEM_OF_UNDYING, "Revive Speed", 0, 200, 0.0),
    MULE_PROXIMITY_ARMOR(StatCategory.DEEP_ROCK, Material.ANVIL, "MULE Armor", 0, 100, 0.0),
    HEAT_DISSIPATION(StatCategory.DEEP_ROCK, Material.MAGMA_CREAM, "Heat Dissipation", 0, 200, 0.0),
    THORN_PULSE(StatCategory.DEEP_ROCK, Material.CACTUS, "Thorn Pulse", 0, 500, 0.0);

    public enum StatCategory {
        RPG,
        SKYBLOCK,
        DEEP_ROCK
    }

    private final StatCategory category;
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

    public static List<Stats> getStats(StatCategory category) {
        if (category == null) {
            return List.of();
        }
        return Arrays.stream(values())
                .filter(stat -> stat.getCategory() == category)
                .toList();
    }
}