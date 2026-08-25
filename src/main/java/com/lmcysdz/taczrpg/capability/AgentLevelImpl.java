package com.lmcysdz.taczrpg.capability;

import com.lmcysdz.taczrpg.config.TaczRpgConfig;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.util.LazyOptional;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class AgentLevelImpl implements AgentLevel, ICapabilitySerializable<CompoundTag> {

    private int level;
    private int exp;

    private final LazyOptional<AgentLevel> holder = LazyOptional.of(() -> this);

    @Override
    public int getLevel() { return level; }

    public void setLevel(int level) { this.level = Math.min(level, TaczRpgConfig.AGENT_MAX_LEVEL.get()); }

    public void setExp(int exp) { this.exp = exp; }

    @Override
    public void setFromSync(int level, int exp) {
        this.level = Math.min(level, TaczRpgConfig.AGENT_MAX_LEVEL.get());
        this.exp = Math.max(0, exp);
    }

    @Override
    public int getExp() { return exp; }

    @Override
    public int getExpToNextLevel() {
        int maxLevel = TaczRpgConfig.AGENT_MAX_LEVEL.get();
        if (level >= maxLevel) return 0;
        return TaczRpgConfig.AGENT_BASE_EXP.get() + level * TaczRpgConfig.AGENT_EXP_PER_LEVEL.get();
    }

    @Override
    public void addExp(int amount) {
        if (amount <= 0) return;
        this.exp += amount;
        int maxLevel = TaczRpgConfig.AGENT_MAX_LEVEL.get();
        while (level < maxLevel && exp >= getExpToNextLevel()) {
            exp -= getExpToNextLevel();
            level++;
        }
        if (level >= maxLevel) exp = 0;
    }

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if (cap == AgentLevelCapability.CAPABILITY) return holder.cast();
        return LazyOptional.empty();
    }

    @Override
    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        tag.putInt("level", level);
        tag.putInt("exp", exp);
        return tag;
    }

    @Override
    public void deserializeNBT(CompoundTag tag) {
        this.level = tag.getInt("level");
        this.exp = tag.getInt("exp");
    }
}