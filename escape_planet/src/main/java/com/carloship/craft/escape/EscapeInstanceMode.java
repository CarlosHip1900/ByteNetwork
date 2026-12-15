package com.carloship.craft.escape;

import com.carloship.craft.sdk.server.instance.ServerInstanceMode;

public enum EscapeInstanceMode implements ServerInstanceMode {

    LOBBY,
    PLANET;

    @Override
    public String getId() {
        return name().toLowerCase();
    }
}
