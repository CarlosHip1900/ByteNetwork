package com.carloship.craft.escape.player;

import com.carloship.craft.sdk.annotations.SDKModuleInfo;
import com.carloship.craft.sdk.module.ModuleDependencyPacket;
import com.carloship.craft.sdk.module.ModulePriority;
import com.carloship.craft.sdk.server.leveling.Leveling;
import com.carloship.craft.sdk.server.player.BytePlayerCraft;
import com.carloship.craft.sdk.server.player.database.AbstractPlayerDatabase;
import com.carloship.craft.sdk.server.player.impl.AbstractPlayerModule;
import lombok.Getter;
import org.jspecify.annotations.NonNull;

import java.util.function.BiConsumer;

@Getter
@SDKModuleInfo(priority = ModulePriority.EARLY)
public class EscapePlayerModule extends AbstractPlayerModule<EscapePlayer, EscapePlayerData> {

    private final AbstractPlayerDatabase<EscapePlayerData> database;

    public EscapePlayerModule(ModuleDependencyPacket packet) {
        super(EscapePlayer.class, packet);
        this.database = new AbstractPlayerDatabase<>(EscapePlayerData.class, "escape_server", "escape_player:", packet);
    }

    @Override
    public void onPreLoad(EscapePlayer base, EscapePlayerData escapePlayerData) {
        if (escapePlayerData.getLeveling() == null){
            escapePlayerData.setLeveling(Leveling.newDefaultMMO());
        }
    }


    @Override
    public void createModule() {

    }

    @Override
    public void disableModule() {

    }

}
