package com.carloship.craft.rpg.player;

import com.carloship.craft.sdk.server.player.BytePlayerCraft;
import lombok.Getter;
import lombok.Setter;
import net.minestom.server.network.player.GameProfile;
import net.minestom.server.network.player.PlayerConnection;

@Getter
@Setter
public class RPGPlayer extends BytePlayerCraft {

    private RPGPlayerData playerData;

    public RPGPlayer(PlayerConnection playerConnection, GameProfile gameProfile) {
        super(playerConnection, gameProfile);
    }

}
