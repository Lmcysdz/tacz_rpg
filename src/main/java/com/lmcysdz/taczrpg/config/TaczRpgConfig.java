package com.lmcysdz.taczrpg.config;

import net.minecraftforge.common.ForgeConfigSpec;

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

    // 词条出现权重（String 格式 "key=权重,key=权重"，只写想改的；默认全 1.0）
    public static final ForgeConfigSpec.ConfigValue<String> AFFIX_WEIGHTS;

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
                .comment("Per-affix spawn weight, comma-separated 'key=weight'. Example: 'bullet=2.0,melee_damage=0'.",
                        "Only write the affixes you want to change; unwritten ones default to 1.0 (equal chance).",
                        "Set weight 0 to disable an affix. Affix keys: bullet,headshot,rounds,speed,recoil,ignore,",
                        "crit_chance,crit_damage,pierce,bullet_count,recoil_pitch,recoil_yaw,inaccuracy,",
                        "inaccuracy_stand,inaccuracy_move,inaccuracy_sneak,inaccuracy_lie,inaccuracy_aim,",
                        "ads_time,effective_range,weight,knockback,ammo_speed,magazine_capacity,reload_time.")
                .define("affixWeights", "");

        builder.pop();

        SPEC = builder.build();
    }
}
