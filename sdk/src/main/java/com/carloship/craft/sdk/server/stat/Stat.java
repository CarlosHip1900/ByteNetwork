package com.carloship.craft.sdk.server.stat;

import com.carloship.craft.sdk.utils.RPGLeveledDataInterface;

public interface Stat extends RPGLeveledDataInterface {

    double getMinValue();

    double getMaxValue();

    double getRegenValue();

}
