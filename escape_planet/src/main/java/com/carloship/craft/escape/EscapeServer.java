package com.carloship.craft.escape;

import com.carloship.craft.escape.instance.lobby.LobbyInstance;
import com.carloship.craft.escape.player.EscapePlayer;
import com.carloship.craft.escape.player.EscapePlayerModule;
import com.carloship.craft.sdk.SDKServer;
import com.carloship.craft.sdk.SDKServerAPI;
import com.carloship.craft.sdk.cluster.model.NetworkServer;
import com.carloship.craft.sdk.module.SDKModule;
import com.carloship.craft.sdk.server.instance.ServerInstance;
import com.carloship.craft.sdk.server.instance.ServerInstanceFactory;
import com.carloship.craft.sdk.server.instance.ServerInstanceMode;
import lombok.Getter;
import net.minestom.server.MinecraftServer;
import net.minestom.server.network.player.GameProfile;
import net.minestom.server.network.player.PlayerConnection;
import org.jetbrains.annotations.NotNull;

import java.util.List;

import static com.carloship.craft.sdk.SDKEnvironment.CLUSTER_ID;
import static com.carloship.craft.sdk.SDKEnvironment.SERVER_ID;

@Getter
public class EscapeServer extends SDKServer<EscapePlayer> {

    private EscapePlayerModule playerModule;

    private final ServerFactory factory;

    public EscapeServer(MinecraftServer server, int port, String host) {
        super(server, port, host);
        this.factory = new ServerFactory();
    }

    @Override
    public void onStart() {
        this.playerModule = extractModule(EscapePlayerModule.class);
    }

    @Override
    public void onShutdown() {

    }

    @Override
    public @NotNull NetworkServer getServerPayload() {
        String builtId = resolveServerId(SDKServerAPI.ESCAPE_SERVER_ID_PREFIX);

        return NetworkServer.builder()
                .serverId(SERVER_ID.getString(builtId))
                .clusterId(CLUSTER_ID.getString("local"))
                .gameId(SDKServerAPI.ESCAPE_GAME_ID)
                .serverType(SDKServerAPI.MINIGAME_GAME_TYPE_ID)
                .port(getPort())
                .host(getHost())
                .maxPlayers(500)
                .canJoin(true)
                .build();
    }

    @Override
    public List<Class<? extends SDKModule>> serverModules() {
        return List.of(
                EscapePlayerModule.class
        );
    }

    @Override
    public Class<? extends ServerInstanceMode> getEnumModes() {
        return EscapeInstanceMode.class;
    }

    @Override
    protected EscapePlayer createPlayer(PlayerConnection playerConnection, GameProfile gameProfile) {
        return new EscapePlayer(playerConnection, gameProfile);
    }

    @Override
    protected ServerInstanceFactory<EscapePlayer> getServerFactory() {
        return factory;
    }

    private static class ServerFactory extends ServerInstanceFactory<EscapePlayer> {

        @Override
        public ServerInstance<EscapePlayer> createServer(ServerInstanceMode mode, SDKServer<EscapePlayer> root, boolean reply) {
            if (mode == EscapeInstanceMode.LOBBY) return new LobbyInstance(root);
            return null;
        }

        @Override
        public ServerInstanceMode getMainMode() {
            return EscapeInstanceMode.LOBBY;
        }
    }
}
