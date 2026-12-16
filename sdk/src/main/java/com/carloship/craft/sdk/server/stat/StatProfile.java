package com.carloship.craft.sdk.server.stat;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.bson.codecs.pojo.annotations.BsonIgnore;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface StatProfile {

    Map<String, StatData> getStats();

    Map<String, StatModifier> getActiveModifiers();

    @BsonIgnore @JsonIgnore
    Optional<Stat> resolveStat(String namespace);

    default void addModifier(StatModifier modifier) {
        getActiveModifiers().put(modifier.getId(), modifier);
        StatData data = getStats().get(modifier.getStatNamespace());
        if (data != null) data.markDirty();
    }

    default void removeModifier(String modifierId) {
        StatModifier removed = getActiveModifiers().remove(modifierId);
        if (removed != null) {
            StatData data = getStats().get(removed.getStatNamespace());
            if (data != null) data.markDirty();
        }
    }

    default double getEffectiveMax(Stat stat) {
        StatData data = getStats().get(stat.getNamespace());
        if (data == null) return stat.getMaxValue();
        return data.getEffectiveMax(modifiersFor(stat.getNamespace()));
    }

    default void tickStats() {
        long now = System.currentTimeMillis();

        getActiveModifiers().entrySet().removeIf(entry -> {
            if (entry.getValue().isExpired(now)) {
                StatData data = getStats().get(entry.getValue().getStatNamespace());
                if (data != null) data.markDirty();
                return true;
            }
            return false;
        });

        getStats().forEach((namespace, data) ->
                resolveStat(namespace).ifPresent(stat ->
                        data.regen(stat, modifiersFor(namespace))
                )
        );
    }

    private List<StatModifier> modifiersFor(String namespace) {
        return getActiveModifiers().values().stream()
                .filter(m -> m.getStatNamespace().equals(namespace))
                .toList();
    }
}