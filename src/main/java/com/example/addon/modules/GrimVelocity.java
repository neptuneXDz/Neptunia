package de.Jakob.navine.modules;

import de.Jakob.navine.Addon;
import meteordevelopment.meteorclient.events.packets.PacketEvent.Receive;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_2596;
import net.minecraft.class_2664;
import net.minecraft.class_2743;
import net.minecraft.class_2846;
import net.minecraft.class_2828.class_2830;
import net.minecraft.class_2846.class_2847;

public class GrimVelocity extends Module {
   private int ticks = 0;

   public GrimVelocity() {
      super(Addon.CATEGORY, "grim-velocity", "grim fail return v2 2024 real!1!!");
   }

   @EventHandler
   public void onTick(Pre e) {
      if (this.ticks > 0) {
         this.ticks--;
         if (this.ticks == 0) {
            for (int i = 0; i < 4; i++) {
               this.mc
                  .method_1562()
                  .method_52787(
                     new class_2830(
                        this.mc.field_1724.method_23317(),
                        this.mc.field_1724.method_23318(),
                        this.mc.field_1724.method_23321(),
                        this.mc.field_1724.method_36454(),
                        this.mc.field_1724.method_36455(),
                        this.mc.field_1724.method_24828()
                     )
                  );
            }

            this.mc
               .method_1562()
               .method_52787(new class_2846(class_2847.field_12973, this.mc.field_1724.method_24515(), this.mc.field_1724.method_5735().method_10153()));
         }
      }
   }

   @EventHandler
   public void onPacket(Receive e) {
      class_2596<?> packet = e.packet;
      if (packet instanceof class_2743 && ((class_2743)packet).method_11818() == this.mc.field_1724.method_5628() || packet instanceof class_2664) {
         e.setCancelled(true);
         this.ticks = 1;
      }
   }
}
