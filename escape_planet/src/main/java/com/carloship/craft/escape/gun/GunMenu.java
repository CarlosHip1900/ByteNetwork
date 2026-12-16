package com.carloship.craft.escape.gun;

import com.carloship.craft.sdk.server.menu.Menu;
import com.carloship.craft.sdk.server.menu.MenuSize;
import com.carloship.craft.sdk.server.player.BytePlayerCraft;

public class GunMenu {

    public static void open(BytePlayerCraft player){
        new MainMenu().showPlayer(player);
    }

    private static class MainMenu extends Menu {

        public MainMenu() {
            super("Guns Market", MenuSize.SIX);
        }

        @Override
        protected void registerButtons() {

        }
    }
}
