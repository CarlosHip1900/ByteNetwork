package com.carloship.craft.sdk.utils;

import net.kyori.adventure.text.Component;
import net.minestom.server.item.Material;

public interface RPGLeveledDataInterface extends NamespacedObject {

    Component getTitle();

    Material getIcon();

}
