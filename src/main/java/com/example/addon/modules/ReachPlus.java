package de.Jakob.navine.modules;

import de.Jakob.navine.Addon;
import java.util.Objects;
import java.util.Optional;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.systems.modules.Modules;
import meteordevelopment.meteorclient.systems.modules.combat.Criticals;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_746;
import net.minecraft.class_863;
import net.minecraft.class_2828.class_2829;

public class ReachPlus extends Module {
   public ReachPlus() {
      super(Addon.CATEGORY, "reach+", "ty nxyi lol");
   }

   public void onActivate() {
      if (Modules.get().isActive(Criticals.class)) {
         this.warning("criticals may stop Reach+ from working sry ma frien :/", new Object[0]);
      }
   }

   @EventHandler
   public void onTick(Pre e) {
      if (this.mc.field_1724 != null && this.mc.field_1687 != null && this.mc.field_1761 != null) {
         Optional<class_1297> entity = class_863.method_23101(this.mc.field_1724, 150);
         if (this.mc.field_1690.field_1886.method_1434()) {
            class_243 op = this.mc.field_1724.method_19538();
            if (entity.isPresent()) {
               if (((class_746)Objects.requireNonNull(this.mc.field_1724)).method_7261(0.0F) < 1.0F) {
                  return;
               }

               class_243 playerPos = this.mc.field_1724.method_19538();
               this.teleportFromTo(this.mc, playerPos, ((class_1297)entity.get()).method_19538());
               this.mc.field_1761.method_2918(this.mc.field_1724, (class_1297)entity.get());
               this.teleportFromTo(this.mc, ((class_1297)entity.get()).method_19538(), playerPos);
               this.mc.field_1724.method_33574(playerPos);

               while (op != this.mc.field_1724.method_19538()) {
                  this.teleportFromTo(this.mc, this.mc.field_1724.method_19538(), op);
               }
            }
         }
      }
   }

   private void teleportFromTo(class_310 mc, class_243 fromPos, class_243 toPos) {
      if (mc.field_1724 != null) {
         double distancePerBlock = 8.5;
         double targetDistance = Math.ceil(fromPos.method_1022(toPos) / distancePerBlock);

         for (int i = 1; i <= targetDistance; i++) {
            class_243 tempPos = fromPos.method_35590(toPos, i / targetDistance);
            mc.field_1724.field_3944.method_52787(new class_2829(tempPos.field_1352, tempPos.field_1351, tempPos.field_1350, true));
            if (i % 4 == 0) {
               try {
                  Thread.sleep(0L);
               } catch (InterruptedException interruptedException11) {
               }
            }
         }
      }
   }
}
