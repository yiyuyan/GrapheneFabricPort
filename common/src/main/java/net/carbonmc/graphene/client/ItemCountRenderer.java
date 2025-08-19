package net.carbonmc.graphene.client;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;

public class ItemCountRenderer {
    //RenderNameTagEvent event
    public static void onNameTagRender(Entity entity, TextR teXTR) {
        if (entity instanceof ItemEntity itemEntity) {
            if (itemEntity.getItem().getCount() > 1 && itemEntity.hasCustomName()) {
                teXTR.text = itemEntity.getCustomName();
            }
        }
    }
}