package com.carloship.craft.sdk.server.stat;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StatModifier {

    public enum Operation {
        FLAT,           // +50 Mana
        PERCENT_ADD,    // +10% Mana (additive with other % buffs)
        PERCENT_MULT    // x1.2 Total Mana (multiplicative)
    }

    private String id;              //"item:helm_of_wisdom" or "buff:mana_surge"
    private String statNamespace;
    private Operation operation;
    private double value;
    private long expiresAtMillis;

    public boolean isExpired(long nowMillis) {
        return expiresAtMillis > 0 && nowMillis >= expiresAtMillis;
    }
}