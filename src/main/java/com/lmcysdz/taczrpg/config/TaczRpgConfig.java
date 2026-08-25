package com.lmcysdz.taczrpg.config;

import com.lmcysdz.taczrpg.api.affix.AffixSystem;
import com.lmcysdz.taczrpg.api.affix.AffixType;
import net.minecraftforge.common.ForgeConfigSpec;

import java.util.HashMap;
import java.util.Map;

/**
 * Division-style weapon / attachment gear system configuration.
 *
 * <p>Built on a {@link ForgeConfigSpec}（COMMON，`tacz_rpg-common.toml`）。</p>
 */
public class TaczRpgConfig
{
    public static final ForgeConfigSpec SPEC;

    // 全局词条倍率（所有随机词条数值 × 该倍率）
    public static final ForgeConfigSpec.DoubleValue GLOBAL_ATTR_MULTIPLIER;

    // 特工等级曲线（击杀数 = 基础 + 等级 × 每级）
    public static final ForgeConfigSpec.IntValue AGENT_MAX_LEVEL;
    public static final ForgeConfigSpec.IntValue AGENT_BASE_EXP;
    public static final ForgeConfigSpec.IntValue AGENT_EXP_PER_LEVEL;

    // 配件词条注册开关（整合包可关，避免「枪 4 条 + 配件 3×6 = 22 条」过多）
    public static final ForgeConfigSpec.BooleanValue ENABLE_ATTACHMENT_AFFIXES;

    // 词条出现权重（key = 词条 key，value = 权重；默认全部 1.0 = 等概率）
    public static final ForgeConfigSpec.ConfigValue<Map<String, Double>> AFFIX_WEIGHTS;

    static
    {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();

        builder.push("division");

        GLOBAL_ATTR_MULTIPLIER = builder
                .comment("Global multiplier applied to all rolled affix values (default 1.0).",
                        "Set higher for stronger affixes, lower for weaker (0 disables affix values).")
                .defineInRange("globalAttrMultiplier", 1.0, 0.0, 100.0);

        AGENT_MAX_LEVEL = builder
                .comment("Maximum agent level (default 60).")
                .defineInRange("agentMaxLevel", 60, 1, 200);

        AGENT_BASE_EXP = builder
                .comment("Kills needed to reach agent level 1 (default 100).")
                .defineInRange("agentBaseExp", 100, 1, 10000);

        AGENT_EXP_PER_LEVEL = builder
                .comment("Additional kills needed per agent level (default 50).")
                .defineInRange("agentExpPerLevel", 50, 0, 10000);

        ENABLE_ATTACHMENT_AFFIXES = builder
                .comment("Enable affix registration on attachments (default true).",
                        "When false, attachments get no affixes and existing attachment affixes are ignored,",
                        "so a gun keeps only its own affixes (no +3 affixes per equipped attachment).")
                .define("enableAttachmentAffixes", true);

        AFFIX_WEIGHTS = builder
                .comment("Per-affix spawn weight in the random pool (default 1.0 = equal chance).",
                        "Key = affix key (see below). Raise to appear more often, set 0 to disable an affix.")
                .define("affixWeights", defaultWeights(), obj -> obj instanceof Map);

        builder.pop();

        SPEC = builder.build();
    }

    private static Map<String, Double> defaultWeights() {
        Map<String, Double> m = new HashMap<>();
        for (AffixType t : AffixSystem.COMMON_POOL) {
            m.put(t.key(), 1.0);
        }
        return m;
    }
}
