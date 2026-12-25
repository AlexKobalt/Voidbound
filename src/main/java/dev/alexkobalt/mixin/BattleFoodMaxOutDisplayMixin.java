package dev.alexkobalt.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(targets = "com.pixelcite.turnbattle.BattleScreen", remap = false)
public class BattleFoodMaxOutDisplayMixin {
    @ModifyVariable(method = "renderPlayerDamageNumbers", at = @At("STORE"), index = 9, remap = false)
    private String maxout$max(String text) {
        return "777777".equals(text) ? "MAX" : text;
    }
}
