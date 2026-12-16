package de.Jakob.navine.modules;

import de.Jakob.navine.Addon;
import meteordevelopment.meteorclient.events.entity.player.AttackEntityEvent;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EnumSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1109;
import net.minecraft.class_1309;
import net.minecraft.class_2246;
import net.minecraft.class_2398;
import net.minecraft.class_3417;

public class AttackEffects extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private final Setting<AttackEffects.Particle> particle = this.sgGeneral
      .add(((Builder)((Builder)new Builder().name("particle")).defaultValue(AttackEffects.Particle.Fire)).build());
   private final Setting<Integer> particleAmount = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                  .name("particle-amount"))
               .range(1, 20)
               .defaultValue(1))
            .build()
      );
   private final Setting<AttackEffects.Sound> sound = this.sgGeneral
      .add(((Builder)((Builder)new Builder().name("sound")).defaultValue(AttackEffects.Sound.Orb)).build());

   public AttackEffects() {
      super(Addon.CATEGORY, "attack-effects", "Show effects when you hit an entity.");
   }

   @EventHandler
   public void onAttack(AttackEntityEvent e) {
      if (e.entity instanceof class_1309 ent) {
         for (int i = 0; i < this.particleAmount.get(); i++) {
            this.doEffect(ent);
         }

         this.doSound();
      }
   }

   private void doSound() {
      if (this.sound.get() != AttackEffects.Sound.None) {
         this.mc.method_1483().method_4873(class_1109.method_4758(switch ((AttackEffects.Sound)this.sound.get()) {
            case None -> class_3417.field_15115;
            case Hit -> class_3417.field_15151;
            case Orb -> class_3417.field_14627;
         }, 1.0F));
      }
   }

   private void doEffect(class_1309 target) {
      if (this.particle.get() != AttackEffects.Particle.None) {
         switch ((AttackEffects.Particle)this.particle.get()) {
            case Blood:
               target.method_37908().method_31595(target.method_24515().method_10086(1), class_2246.field_10002.method_9564());
               break;
            case Fire:
               this.mc.field_1713.method_3061(target, class_2398.field_11239);
               break;
            case Heart:
               this.mc.field_1713.method_3061(target, class_2398.field_11201);
               break;
            case Water:
               this.mc.field_1713.method_3061(target, class_2398.field_18306);
               break;
            case Smoke:
               this.mc.field_1713.method_3061(target, class_2398.field_11251);
               break;
            case Magic:
               this.mc.field_1713.method_3061(target, class_2398.field_11208);
               break;
            case Crits:
               this.mc.field_1713.method_3061(target, class_2398.field_11205);
               break;
            case None:
               return;
         }
      }
   }

   public boolean shouldPlaySound() {
      return this.isActive() && this.sound.get() != AttackEffects.Sound.None;
   }

   public enum Particle {
      None,
      Blood,
      Fire,
      Heart,
      Water,
      Smoke,
      Magic,
      Crits;
   }

   public enum Sound {
      None,
      Hit,
      Orb;
   }
}
