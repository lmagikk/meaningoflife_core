package net.lmagikk.meaningoflife_core.item;

import net.lmagikk.meaningoflife_core.MoLCore;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MoLCore.MODID);



    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
