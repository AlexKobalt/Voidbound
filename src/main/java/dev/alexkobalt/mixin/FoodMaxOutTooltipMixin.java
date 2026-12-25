package dev.alexkobalt.mixin;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.math.BigInteger;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Mixin(value = ItemStack.class, priority = 2000)
public class FoodMaxOutTooltipMixin {
    private static final Pattern RECOVERS = Pattern.compile("Recovers ([\\d,]*\\d) HP in battle");
    private static final BigInteger THRESHOLD = BigInteger.valueOf(1_000_000L);

    @Inject(method = "getTooltipLines", at = @At("RETURN"))
    private void maxout$tooltip(CallbackInfoReturnable<List<Component>> cir) {
        List<Component> lines = cir.getReturnValue();
        for (int i = 0; i < lines.size(); i++) {
            Component line = lines.get(i);
            Matcher m = RECOVERS.matcher(line.getString());
            if (m.find() && new BigInteger(m.group(1).replace(",", "")).compareTo(THRESHOLD) > 0) {
                lines.set(i, Component.literal("♥ Revives party member in battle").setStyle(line.getStyle()));
            }
        }
    }
}