package com.carloship.craft.rpg.player.skill;

import com.carloship.craft.rpg.player.ability.IAbility;
import com.carloship.craft.sdk.server.leveling.Leveling;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import org.bson.codecs.pojo.annotations.BsonIgnore;

import java.util.Map;

@Data
@AllArgsConstructor
public class SkillData {

    @Getter(AccessLevel.PRIVATE)
    private String skillId;
    private Leveling leveling;
    private Map<String, Leveling> unlockedAbilities;

    @BsonIgnore @JsonIgnore
    public ISkill getSkill(){
        return Skills.fromName(skillId);
    }

    @BsonIgnore @JsonIgnore
    public boolean hasUnlocked(String abilityId){
        return unlockedAbilities.containsKey(skillId);
    }

    @BsonIgnore @JsonIgnore
    public Leveling getAbilityLevel(IAbility ability){
        return unlockedAbilities.getOrDefault(ability.getNamespace(), Leveling.newDefaultMMO());
    }

}
