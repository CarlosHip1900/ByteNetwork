package com.carloship.craft.rpg.player;

import com.carloship.craft.rpg.player.skill.SkillData;
import com.carloship.craft.sdk.server.leveling.Leveling;
import com.carloship.craft.sdk.server.player.impl.AbstractPlayer;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import net.minestom.server.coordinate.Point;

import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@RequiredArgsConstructor
public class RPGPlayerData extends AbstractPlayer {

    private final UUID uuid;
    private final String username;

    private long lastUpdate;

    private double coins;
    private int prestige;

    private Leveling leveling;

    private Point lastLocation;
    private Set<SkillData> skillData;

}
