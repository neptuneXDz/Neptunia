package de.Jakob.navine.modules;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import de.Jakob.navine.Addon;
import java.util.Random;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EnumSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1268;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2489;
import net.minecraft.class_2499;
import net.minecraft.class_2522;
import net.minecraft.class_3965;

public class NavineAirstrike extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private final Setting<NavineAirstrike.Mode> mode = this.sgGeneral
      .add(((Builder)((Builder)new Builder().name("mode")).defaultValue(NavineAirstrike.Mode.Explosive)).build());
   private final Setting<Integer> radius = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                  .name("radius"))
               .defaultValue(30))
            .sliderRange(1, 100)
            .build()
      );
   private final Setting<Integer> power = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("power"))
                  .defaultValue(10))
               .sliderRange(1, 127)
               .visible(() -> this.mode.get() == NavineAirstrike.Mode.Explosive))
            .build()
      );
   private final Setting<Integer> height = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("height"))
                  .description("y level they spawn"))
               .defaultValue(100))
            .sliderRange(-63, 320)
            .build()
      );
   private final Setting<Integer> speed = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                  .name("speed"))
               .defaultValue(10))
            .sliderRange(1, 10)
            .build()
      );
   private final Setting<Integer> delay = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("delay"))
                  .description("its in ticks"))
               .defaultValue(2))
            .sliderRange(0, 20)
            .build()
      );
   private final Setting<Boolean> standGlow = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("glow"))
                  .defaultValue(false))
               .visible(() -> this.mode.get() == NavineAirstrike.Mode.FurryStand))
            .build()
      );
   private final Setting<Boolean> standSmall = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("small"))
                  .defaultValue(true))
               .visible(() -> this.mode.get() == NavineAirstrike.Mode.FurryStand))
            .build()
      );
   class_243 origin = null;
   int i = 0;

   public NavineAirstrike() {
      super(Addon.CATEGORY, "n-airstrike", "Annoy everyone with dumb air attacks");
   }

   private class_243 pickRandomPos() {
      double x = new Random().nextDouble((Integer)this.radius.get() * 2) - ((Integer)this.radius.get()).intValue() + this.origin.field_1352;
      double y = ((Integer)this.height.get()).intValue();
      double z = new Random().nextDouble((Integer)this.radius.get() * 2) - ((Integer)this.radius.get()).intValue() + this.origin.field_1350;
      return new class_243(x, y, z);
   }

   @EventHandler
   public void onTick(Post event) {
      switch ((NavineAirstrike.Mode)this.mode.get()) {
         case Explosive:
            this.modeExplosive();
            break;
         case FurryStand:
            this.modeFurryStand();
      }
   }

   private void modeExplosive() {
      this.origin = this.mc.field_1724.method_19538();
      class_1799 bomb = new class_1799(class_1802.field_8447);
      class_1799 bfr = this.mc.field_1724.method_6047();
      class_3965 bhr = new class_3965(
         this.mc.field_1724.method_19538(), class_2350.field_11033, new class_2338(class_2338.method_49638(this.mc.field_1724.method_19538())), false
      );
      this.i++;
      if (this.mc.field_1724.method_31549().field_7477) {
         if (this.i >= (Integer)this.delay.get()) {
            class_243 cpos = this.pickRandomPos();
            class_2487 tag = new class_2487();
            class_2499 speedlist = new class_2499();
            class_2499 pos = new class_2499();
            speedlist.add(class_2489.method_23241(0.0));
            speedlist.add(class_2489.method_23241(-(Integer)this.speed.get()));
            speedlist.add(class_2489.method_23241(0.0));
            pos.add(class_2489.method_23241(cpos.field_1352));
            pos.add(class_2489.method_23241(((Integer)this.height.get()).intValue()));
            pos.add(class_2489.method_23241(cpos.field_1350));
            tag.method_10566("ExplosionPower", class_2489.method_23241(((Integer)this.power.get()).intValue()));
            tag.method_10566("power", speedlist);
            tag.method_10566("Pos", pos);
            tag.method_10582("id", "minecraft:fireball");
            bomb.method_7959("EntityTag", tag);
            this.mc.field_1761.method_2909(bomb, 36 + this.mc.field_1724.method_31548().field_7545);
            this.mc.field_1761.method_2896(this.mc.field_1724, class_1268.field_5808, bhr);
            this.mc.field_1761.method_2909(bfr, 36 + this.mc.field_1724.method_31548().field_7545);
            this.i = 0;
         }
      } else {
         this.error("You need to be in creative mode.", new Object[0]);
         this.toggle();
      }
   }

   private void modeFurryStand() {
      this.origin = this.mc.field_1724.method_19538();
      class_1799 bomb = new class_1799(class_1802.field_18005);
      class_1799 bfr = this.mc.field_1724.method_6047();
      class_3965 bhr = new class_3965(
         this.mc.field_1724.method_19538(), class_2350.field_11033, new class_2338(class_2338.method_49638(this.mc.field_1724.method_19538())), false
      );
      this.i++;
      if (this.mc.field_1724.method_31549().field_7477) {
         if (this.i >= (Integer)this.delay.get()) {
            class_2487 tag;
            try {
               tag = class_2522.method_10718(
                  "{EntityTag:{id:\"minecraft:armor_stand\",CustomNameVisible:1b,Invulnerable:1b,Glowing:"
                     + (this.standGlow.get() ? 1 : 0)
                     + "b,ShowArms:1b,Small:"
                     + (this.standSmall.get() ? 1 : 0)
                     + "b,NoBasePlate:1b,HandItems:[{id:\"minecraft:wooden_sword\",Count:1b},{id:\"minecraft:shield\",Count:1b}],ArmorItems:[{id:\"minecraft:leather_boots\",Count:1b,tag:{display:{color:16747315}}},{id:\"minecraft:leather_leggings\",Count:1b,tag:{display:{color:16747315}}},{id:\"minecraft:leather_chestplate\",Count:1b,tag:{display:{color:16747315}}},{id:\"minecraft:player_head\",Count:1b,tag:{SkullOwner:{Id:[I;-74928838,-319076949,-1466972055,-1488595088],Properties:{textures:[{Value:\"eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTJiZmNjZGZmOTU1NTZmM2Y1MTVlMTRhZTkyNTFjMjhjNjQ0M2VkOWFkNGRhYjRiNjJjY2ZhYjBkYWFkZDBiNiJ9fX0=\"}]}}}}],CustomName:'{\"text\":\"FurryHackers\",\"italic\":false}'}}"
               );
            } catch (CommandSyntaxException e) {
               this.error(e.getMessage(), new Object[0]);
               return;
            }

            class_243 cpos = this.pickRandomPos();
            class_2499 pos = new class_2499();
            pos.add(class_2489.method_23241(cpos.field_1352));
            pos.add(class_2489.method_23241(((Integer)this.height.get()).intValue()));
            pos.add(class_2489.method_23241(cpos.field_1350));
            tag.method_10562("EntityTag").method_10566("Pos", pos);
            bomb.method_7980(tag);
            this.mc.field_1761.method_2909(bomb, 36 + this.mc.field_1724.method_31548().field_7545);
            this.mc.field_1761.method_2896(this.mc.field_1724, class_1268.field_5808, bhr);
            this.mc.field_1761.method_2909(bfr, 36 + this.mc.field_1724.method_31548().field_7545);
            this.i = 0;
         }
      } else {
         this.error("You need to be in creative mode.", new Object[0]);
         this.toggle();
      }
   }

   public enum Mode {
      Explosive,
      FurryStand;
   }
}
