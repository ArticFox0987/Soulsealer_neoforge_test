package com.articfox.soulsealer.item;

import com.articfox.soulsealer.SoulSealer;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class Ores {
    public static final DeferredRegister.Items ORES = DeferredRegister.createItems(SoulSealer.MODID);

    public static final DeferredItem<Item> SPRITEON = ORES.register("Spriteon",
            () -> new Item(new Item.Properties()));

    public static void resgister(IEventBus eventBus) {
        ORES.register(eventBus);


    }

}
