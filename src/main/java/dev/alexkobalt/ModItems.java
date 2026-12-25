package dev.alexkobalt;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;

import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import org.intellij.lang.annotations.Identifier;

import java.util.function.Function;

public class ModItems {
    public static Item register(Item item, String id) {
        // Create the identifier for the item.
        ResourceLocation itemID = ResourceLocation.fromNamespaceAndPath(Voidbound.MOD_ID, id);

        // Register the item.
        Item registeredItem = Registry.register(BuiltInRegistries.ITEM, itemID, item);

        // Return the registered item!
        return registeredItem;
    }

    public static final FoodProperties REVIVEMINT_COMPONENT = new FoodProperties.Builder().nutrition(1000000000).build();

    public static final Item REVIVEMINT = register(
            new Item(new Item.Properties().food(REVIVEMINT_COMPONENT)),
            "revivemint"
    );

    public static void initialize() {};
}