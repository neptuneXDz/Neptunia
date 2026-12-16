package de.Jakob.navine.modules;

import de.Jakob.navine.Addon;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1713;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2813;

public class GrimNoSlow extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private Setting<Integer> slotIndex = this.sgGeneral
      .add(((Builder)((Builder)((Builder)new Builder().name("slot-index")).description("The slotIndex of the Packet")).noSlider().defaultValue(36)).build());
   private Setting<Integer> button = this.sgGeneral
      .add(((Builder)((Builder)((Builder)new Builder().name("button")).description("The button of the Packet")).noSlider().defaultValue(0)).build());
   private boolean packetSent;
   private int timer = 0;

   public GrimNoSlow() {
      super(Addon.CATEGORY, "grim-no-slow", "GRIM FAIL 2023 COPE VERY HALAL XDDDD");
   }

   public void onActivate() {
      this.packetSent = false;
      this.timer = 0;
   }

   @EventHandler
   public void onTick(Post e) {
      if (this.mc.field_1724 != null) {
         if (this.timer > 0) {
            this.timer--;
         }

         if (this.timer == 0 && this.mc.field_1724.method_6115()) {
            for (int i = 0; i < 2; i++) {
               Int2ObjectMap<class_1799> map = new Int2ObjectOpenHashMap();
               map.put(0, new class_1799(class_1802.field_8094));
               this.mc
                  .field_1724
                  .field_3944
                  .method_52787(
                     new class_2813(
                        this.mc.field_1724.field_7512.field_7763,
                        this.mc.field_1724.field_7512.method_37421(),
                        36,
                        0,
                        class_1713.field_7791,
                        this.mc.field_1724.field_7512.method_34255(),
                        map
                     )
                  );
            }

            this.packetSent = true;
            this.timer = 5;
         }
      }
   }

   public boolean canNoSlow() {
      return this.isActive() && this.packetSent;
   }
}
