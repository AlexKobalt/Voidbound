package dev.alexkobalt.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(targets = "com.pixelcite.turnbattle.BattleScreen", remap = false)
public abstract class BattleFoodMaxOutMixin {
    @ModifyVariable(method = "renderInlineGoodsMenu", at = @At("STORE"), index = 32, remap = false)
    private String maxout$inlineHp(String hpStr) {
        return maxout$fix(hpStr);
    }

    @ModifyVariable(method = "renderGoodsMenu", at = @At("STORE"), index = 27, remap = false)
    private String maxout$goodsHp(String hpStr) {
        return maxout$fix(hpStr);
    }

    private static String maxout$fix(String s) {
        if (s != null && s.matches("\\+\\d{6,}.*")) return "Revives party member";
        return s;
    }
}
