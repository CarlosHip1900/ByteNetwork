package com.carloship.craft.escape;

import com.carloship.craft.sdk.SDKServerInitializer;

public class Main {

    static void main() {
        SDKServerInitializer.createServer(EscapeServer::new);
    }

}
