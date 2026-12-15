package com.carloship.craft.escape.player;

import com.carloship.craft.sdk.server.leveling.Leveling;
import com.carloship.craft.sdk.server.player.BytePlayerCraft;
import com.carloship.craft.sdk.server.player.impl.AbstractPlayer;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class EscapePlayerData extends AbstractPlayer {

    private final UUID uuid;
    private final String username;

    private int stars;
    private Leveling leveling;

    private List<GameHistory> histories;

    public static record GameHistory(
            int collectedStarts,
            long startTimestamp,
            long endTimestamp,
            String gameId
    ) {

    }
}
