package com.carloship.craft.rpg.player.stat;

import com.carloship.craft.rpg.utils.RPGLeveledDataInterface;

public interface IStat extends RPGLeveledDataInterface {

    double getMinValue();

    double getMaxValue();

    double getRegenValue();

}
