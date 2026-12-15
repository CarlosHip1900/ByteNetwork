package com.carloship.craft.escape;

import com.carloship.craft.escape.player.EscapePlayerModule;

public class EscapeAPI {

    public static final EscapeServer INSTANCE = (EscapeServer) EscapeServer.INSTANCE;

    public static EscapePlayerModule playerModule(){
        return INSTANCE.getPlayerModule();
    };

}
