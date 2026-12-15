package com.carloship.craft.rpg.utils;

import com.carloship.craft.sdk.utils.NamespacedObject;
import net.kyori.adventure.text.Component;
import net.minestom.server.item.Material;

public interface RPGLeveledDataInterface extends NamespacedObject {

    Component getTitle();

    Material getIcon();

}
