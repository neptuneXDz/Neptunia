package de.Jakob.navine.modules;

import de.Jakob.navine.Addon;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_243;

public class VulcanGlide extends Module {
   private static boolean wait = false;

   public VulcanGlide() {
      super(Addon.CATEGORY, "vulcan-gide", "Yippee!!!");
   }

   @EventHandler
   public void onTick(Post e) {
      if (!(this.mc.field_1724.field_6017 <= 0.0F) && !(this.mc.field_1724.method_18798().field_1351 > 0.0)) {
         wait = !wait;
         if (wait) {
            class_243 vec = this.mc.field_1724.method_18798();
            this.mc.field_1724.method_18799(new class_243(vec.field_1352, -0.1, vec.field_1350));
         }
      }
   }
}
