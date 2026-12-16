package com.carloship.craft.sdk.server.stat;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.codecs.pojo.annotations.BsonIgnore;

import java.util.Collection;

@Data
@NoArgsConstructor
public class StatData {

    private double currentValue;
    private double baseMaxValue;

    @BsonIgnore @JsonIgnore
    private transient double cachedEffectiveMax;

    @BsonIgnore @JsonIgnore
    private transient boolean dirty = true;

    public StatData(double baseMaxValue) {
        this.baseMaxValue = baseMaxValue;
        this.currentValue = baseMaxValue;
        this.cachedEffectiveMax = baseMaxValue;
    }

    public double getEffectiveMax(Collection<StatModifier> modifiers) {
        if (dirty) {
            recalculate(modifiers);
        }
        return cachedEffectiveMax;
    }

    public void markDirty() {
        this.dirty = true;
    }

    public void recalculate(Collection<StatModifier> modifiers) {
        double flat = 0.0;
        double percentAdd = 0.0;
        double percentMult = 1.0;

        for (StatModifier mod : modifiers) {
            switch (mod.getOperation()) {
                case FLAT -> flat += mod.getValue();
                case PERCENT_ADD -> percentAdd += mod.getValue();
                case PERCENT_MULT -> percentMult *= (1.0 + mod.getValue());
            }
        }

        double previousMax = cachedEffectiveMax;
        this.cachedEffectiveMax = Math.max(0, (baseMaxValue + flat) * (1.0 + percentAdd) * percentMult);
        this.dirty = false;

        // Keep currentValue proportional or clamped when max changes
        if (previousMax > 0 && currentValue > cachedEffectiveMax) {
            currentValue = cachedEffectiveMax;
        }
    }

    public void regen(Stat stat, Collection<StatModifier> modifiers) {
        double max = getEffectiveMax(modifiers);
        if (currentValue < max) {
            currentValue = Math.min(max, currentValue + stat.getRegenValue());
        }
    }

    public double decreaseValue(Stat stat, double amount) {
        if (amount <= 0) {
            return this.currentValue;
        }

        double min = stat != null ? stat.getMinValue() : 0.0;
        this.currentValue = Math.max(min, this.currentValue - amount);
        return this.currentValue;
    }
}