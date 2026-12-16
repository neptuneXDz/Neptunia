package de.Jakob.navine.modules;

import de.Jakob.navine.Addon;
import meteordevelopment.meteorclient.events.packets.PacketEvent.Send;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_2338;
import net.minecraft.class_2596;
import net.minecraft.class_2846;
import net.minecraft.class_2846.class_2847;

public class GrimSpeedMine extends Module {
   public GrimSpeedMine() {
      super(Addon.CATEGORY, "grim-speed-mine", "use with normal speed mine");
   }

   @EventHandler
   public void onPacket(Send event) {
      class_2596<?> packet = event.packet;
      if (packet instanceof class_2846 && ((class_2846)packet).method_12363() == class_2847.field_12973) {
         class_2338 blockPos = ((class_2846)packet).method_12362();
         this.mc.method_1562().method_52787(new class_2846(class_2847.field_12971, blockPos.method_10084(), ((class_2846)packet).method_12360()));
      }
   }
}
