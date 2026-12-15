package com.carloship.craft.escape.player;

import com.carloship.craft.sdk.server.leveling.Leveling;
import com.carloship.craft.sdk.server.player.BytePlayerCraft;
import com.carloship.craft.sdk.server.player.impl.AbstractPlayer;
import lombok.Getter;
import lombok.Setter;
import net.minestom.server.network.player.GameProfile;
import net.minestom.server.network.player.PlayerConnection;

import java.util.ArrayList;

@Getter
@Setter
public class EscapePlayer extends BytePlayerCraft {

    private EscapePlayerData data;

    public EscapePlayer(PlayerConnection playerConnection, GameProfile gameProfile) {
        super(playerConnection, gameProfile);
    }

    @Override
    public AbstractPlayer create(BytePlayerCraft player) {
        return new EscapePlayerData(player.getUuid(), player.getUsername(), 0, Leveling.newDefaultMMO(), new ArrayList<>());
    }
}
