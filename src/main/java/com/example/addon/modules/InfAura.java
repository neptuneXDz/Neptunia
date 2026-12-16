package de.Jakob.navine.modules;

import de.Jakob.navine.Addon;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EnumSetting.Builder;
import meteordevelopment.meteorclient.systems.friends.Friends;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.entity.SortPriority;
import meteordevelopment.meteorclient.utils.entity.TargetUtils;
import meteordevelopment.meteorclient.utils.player.PlayerUtils;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_2828.class_2829;

public class InfAura extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private final Setting<SortPriority> priority = this.sgGeneral
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("priority")).description("How to filter targets within range."))
               .defaultValue(SortPriority.LowestHealth))
            .build()
      );
   private final Setting<Set<class_1299<?>>> entities = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder)((meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder)new meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder()
                  .name("entities"))
               .description("Entities to attack."))
            .onlyAttackable()
            .build()
      );
   public List<class_243> positions = new ArrayList();

   public InfAura() {
      super(Addon.CATEGORY, "inf-aura", "xd");
   }

   @EventHandler
   public void onTick(Pre e) {
      if (this.mc.field_1724 != null && this.mc.field_1687 != null && this.mc.field_1761 != null) {
         if (!(this.mc.field_1724.method_7261(0.0F) < 1.0F)) {
            this.positions.clear();
            List<class_1297> targets = new ArrayList();
            TargetUtils.getList(targets, this::entityCheck, (SortPriority)this.priority.get(), 1);
            Optional<class_1297> entity = Optional.empty();
            if (!targets.isEmpty()) {
               entity = Optional.of((class_1297)targets.get(0));
            }

            class_243 op = this.mc.field_1724.method_19538();
            if (entity.isPresent()) {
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

   @EventHandler
   public void onRender3D(Render3DEvent e) {
      class_243 prev = null;

      for (class_243 position : this.positions) {
         if (prev == null) {
            prev = position;
         } else {
            e.renderer.line(prev.field_1352, prev.field_1351, prev.field_1350, position.field_1352, position.field_1351, position.field_1350, Color.WHITE);
         }
      }
   }

   private void teleportFromTo(class_310 mc, class_243 fromPos, class_243 toPos) {
      if (mc.field_1724 != null) {
         double distancePerBlock = 8.5;
         double targetDistance = Math.ceil(fromPos.method_1022(toPos) / distancePerBlock);

         for (int i = 1; i <= targetDistance; i++) {
            class_243 tempPos = fromPos.method_35590(toPos, i / targetDistance);
            this.positions.add(tempPos);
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

   public boolean entityCheck(class_1297 entity) {
      if (!entity.equals(this.mc.field_1724) && !entity.equals(this.mc.field_1719)) {
         if ((!(entity instanceof class_1309) || !((class_1309)entity).method_29504()) && entity.method_5805()) {
            if (!((Set)this.entities.get()).contains(entity.method_5864())) {
               return false;
            }

            if (!PlayerUtils.isWithin(entity, 150.0)) {
               return false;
            }

            if (entity instanceof class_1657 player) {
               if (player.method_7337()) {
                  return false;
               }

               if (!Friends.get().shouldAttack(player)) {
                  return false;
               }
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }
}
