package dev.alexkobalt.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(targets = "com.pixelcite.turnbattle.BattleManager", remap = false)
public class BattleFoodMaxOutMarkerMixin {
    private static final float MAX_MARK = 777777f;

    @ModifyArg(method = "doGoods",
            at = @At(value = "INVOKE",
                    target = "Lcom/pixelcite/turnbattle/BattleNetworking;broadcastHeal"),
            index = 3, remap = false)
    private static float maxout(float amount, @Local(index = 9) float heal) {
        return heal > amount + 0.001f ? MAX_MARK : amount;
    }
}
