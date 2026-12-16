package de.Jakob.navine.modules;

import de.Jakob.navine.Addon;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BlockListSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.meteorclient.utils.player.PlayerUtils;
import meteordevelopment.meteorclient.utils.player.Rotations;
import meteordevelopment.meteorclient.utils.render.RenderUtils;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import meteordevelopment.meteorclient.utils.world.BlockUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2346;
import net.minecraft.class_2350;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_2848;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2828.class_2831;
import net.minecraft.class_2848.class_2849;

public class ScaffoldPlus extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private final SettingGroup sgRender = this.settings.createGroup("Render");
   private final Setting<List<class_2248>> blocks = this.sgGeneral
      .add(((Builder)((Builder)new Builder().name("blocks")).description("Selected blocks.")).build());
   private final Setting<Boolean> grimScaffold = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("grim-rotation"))
                  .description("Funny Grim"))
               .defaultValue(false))
            .build()
      );
   private final Setting<ScaffoldPlus.ListMode> blocksFilter = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                     .name("blocks-filter"))
                  .description("How to use the block list setting"))
               .defaultValue(ScaffoldPlus.ListMode.Blacklist))
            .build()
      );
   private final Setting<Boolean> fastTower = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("fast-tower"))
                  .description("Whether or not to scaffold upwards faster."))
               .defaultValue(false))
            .build()
      );
   private final Setting<Boolean> sameY = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("same-y"))
                  .description("Whether or not to scaffold on the same Y-Axis."))
               .defaultValue(false))
            .build()
      );
   private final Setting<Boolean> onlyOnClick = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("only-on-click"))
                  .description("Only places blocks when holding right click."))
               .defaultValue(false))
            .build()
      );
   private final Setting<Boolean> renderSwing = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("swing"))
                  .description("Renders your client-side swing."))
               .defaultValue(false))
            .build()
      );
   private final Setting<Boolean> autoSwitch = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("auto-switch"))
                  .description("Automatically swaps to a block before placing."))
               .defaultValue(true))
            .build()
      );
   private final Setting<Boolean> rotate = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("rotate"))
                  .description("Rotates towards the blocks being placed."))
               .defaultValue(true))
            .build()
      );
   private final Setting<Boolean> airPlace = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("air-place"))
                  .description("Allow air place."))
               .defaultValue(false))
            .build()
      );
   private final Setting<Double> placeRange = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
                     .name("closest-block-range"))
                  .description("How far can scaffold place blocks."))
               .defaultValue(4.0)
               .min(0.0)
               .sliderMax(8.0)
               .visible(() -> !(Boolean)this.airPlace.get()))
            .build()
      );
   private final Setting<Boolean> render = this.sgRender
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("render"))
                  .description("Whether to render blocks that have been placed."))
               .defaultValue(true))
            .build()
      );
   private final Setting<ShapeMode> shapeMode = this.sgRender
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                        .name("shape-mode"))
                     .description("How the shapes are rendered."))
                  .defaultValue(ShapeMode.Both))
               .visible(this.render::get))
            .build()
      );
   private final Setting<SettingColor> sideColor = this.sgRender
      .add(
         ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                     .name("side-color"))
                  .description("The side color of the target block rendering."))
               .defaultValue(new SettingColor(197, 137, 232, 10))
               .visible(this.render::get))
            .build()
      );
   private final Setting<SettingColor> lineColor = this.sgRender
      .add(
         ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                     .name("line-color"))
                  .description("The line color of the target block rendering."))
               .defaultValue(new SettingColor(197, 137, 232))
               .visible(this.render::get))
            .build()
      );
   private final Setting<Integer> fadeDuration = this.sgRender
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("fade-duration"))
                     .description("How long for the rendered blocks to fade in ticks."))
                  .min(2)
                  .defaultValue(10))
               .visible(this.render::get))
            .build()
      );
   private final class_2339 bp = new class_2339();
   private final class_2339 prevBp = new class_2339();
   private boolean lastWasSneaking;
   private double lastSneakingY;
   private int startY;

   public ScaffoldPlus() {
      super(Addon.CATEGORY, "scaffold-plus", "Automatically places blocks under you.");
   }

   public void onActivate() {
      this.lastWasSneaking = this.mc.field_1690.field_1832.method_1434();
      if (this.lastWasSneaking) {
         this.lastSneakingY = this.mc.field_1724.method_23318();
      }

      this.startY = this.mc.field_1724.method_31478() - 1;
   }

   @EventHandler
   private void onTick(Pre event) {
      if (!(Boolean)this.onlyOnClick.get() || this.mc.field_1690.field_1904.method_1434()) {
         if ((Boolean)this.airPlace.get()) {
            class_243 vec = this.mc.field_1724.method_19538().method_1019(this.mc.field_1724.method_18798()).method_1031(0.0, -0.5, 0.0);
            this.bp.method_10102(vec.method_10216(), vec.method_10214(), vec.method_10215());
         } else if (BlockUtils.getPlaceSide(this.mc.field_1724.method_24515().method_10074()) != null) {
            this.bp.method_10101(this.mc.field_1724.method_24515().method_10074());
         } else {
            class_243 pos = this.mc.field_1724.method_19538();
            pos = pos.method_1031(0.0, -0.98F, 0.0);
            pos.method_1019(this.mc.field_1724.method_18798());
            if ((Boolean)this.sameY.get()) {
               pos = new class_243(pos.field_1352, this.startY, pos.field_1350);
            }

            if (!PlayerUtils.isWithin(this.prevBp, (Double)this.placeRange.get())) {
               List<class_2338> blockPosArray = new ArrayList();

               for (int x = (int)(this.mc.field_1724.method_23317() - (Double)this.placeRange.get());
                  x < this.mc.field_1724.method_23317() + this.placeRange.get();
                  x++
               ) {
                  for (int z = (int)(this.mc.field_1724.method_23321() - (Double)this.placeRange.get());
                     z < this.mc.field_1724.method_23321() + this.placeRange.get();
                     z++
                  ) {
                     for (int y = (int)Math.max(this.mc.field_1687.method_31607(), this.mc.field_1724.method_23318() - (Double)this.placeRange.get());
                        y < Math.min(this.mc.field_1687.method_31600(), this.mc.field_1724.method_23318() + (Double)this.placeRange.get());
                        y++
                     ) {
                        this.bp.method_10103(x, y, z);
                        if (!this.mc.field_1687.method_8320(this.bp).method_26215()) {
                           blockPosArray.add(new class_2338(this.bp));
                        }
                     }
                  }
               }

               if (blockPosArray.size() == 0) {
                  return;
               }

               blockPosArray.sort(Comparator.comparingDouble(PlayerUtils::squaredDistanceTo));
               this.prevBp.method_10101((class_2382)blockPosArray.get(0));
            }

            class_243 vecPrevBP = new class_243(this.prevBp.method_10263() + 0.5, this.prevBp.method_10264() + 0.5, this.prevBp.method_10260() + 0.5);
            class_243 sub = pos.method_1020(vecPrevBP);
            class_2350 facing;
            if (sub.method_10214() < -0.5) {
               facing = class_2350.field_11033;
            } else if (sub.method_10214() > 0.5) {
               facing = class_2350.field_11036;
            } else {
               facing = class_2350.method_10142(sub.method_10216(), 0.0, sub.method_10215());
            }

            this.bp.method_10101(this.prevBp.method_10093(facing));
         }

         FindItemResult item = InvUtils.findInHotbar(itemStack -> this.validItem(itemStack, this.bp));
         if (item.found()) {
            if (item.getHand() != null || (Boolean)this.autoSwitch.get()) {
               if (this.mc.field_1690.field_1832.method_1434() && !this.mc.field_1690.field_1903.method_1434()) {
                  if (this.lastSneakingY - this.mc.field_1724.method_23318() < 0.1) {
                     this.lastWasSneaking = false;
                     return;
                  }
               } else {
                  this.lastWasSneaking = false;
               }

               if (!this.lastWasSneaking) {
                  this.lastSneakingY = this.mc.field_1724.method_23318();
               }

               if (this.mc.field_1690.field_1903.method_1434() && !this.mc.field_1690.field_1832.method_1434() && (Boolean)this.fastTower.get()) {
                  this.mc.field_1724.method_18800(0.0, 0.42F, 0.0);
               }

               if ((Boolean)this.sameY.get()) {
                  this.bp.method_33098(this.startY);
               }

               if (this.mc.field_1724.method_24828() && (Boolean)this.grimScaffold.get() && item.found()) {
               }

               if ((Boolean)this.grimScaffold.get()) {
                  class_2350 side = BlockUtils.getPlaceSide(this.bp);
                  if (side == null) {
                     side = class_2350.field_11033;
                  }

                  this.mc.field_1724.method_5728(false);
                  if (BlockUtils.canPlace(this.bp)) {
                     this.mc.method_1562().method_52787(new class_2848(this.mc.field_1724, class_2849.field_12979));
                     this.mc
                        .method_1562()
                        .method_52787(new class_2831(this.getYaw(side), (float)Rotations.getPitch(this.bp), this.mc.field_1724.method_24828()));
                     this.mc
                        .field_1724
                        .method_18799(
                           new class_243(
                              this.mc.field_1724.method_18798().method_10216() * 0.2,
                              this.mc.field_1724.method_18798().method_10214(),
                              this.mc.field_1724.method_18798().method_10215() * 0.2
                           )
                        );
                     BlockUtils.place(this.bp, item, false, 50, (Boolean)this.renderSwing.get(), true);
                     this.mc
                        .method_1562()
                        .method_52787(new class_2831(this.mc.field_1724.method_36454(), this.mc.field_1724.method_36455(), this.mc.field_1724.method_24828()));
                     this.mc.method_1562().method_52787(new class_2848(this.mc.field_1724, class_2849.field_12984));
                     if ((Boolean)this.render.get()) {
                        RenderUtils.renderTickingBlock(
                           this.bp.method_10062(), (Color)this.sideColor.get(), (Color)this.lineColor.get(), (ShapeMode)this.shapeMode.get(), 0, 8, true, false
                        );
                     }
                  }
               } else if (BlockUtils.place(this.bp, item, (Boolean)this.rotate.get(), 50, (Boolean)this.renderSwing.get(), true)) {
                  if ((Boolean)this.render.get()) {
                     RenderUtils.renderTickingBlock(
                        this.bp.method_10062(), (Color)this.sideColor.get(), (Color)this.lineColor.get(), (ShapeMode)this.shapeMode.get(), 0, 8, true, false
                     );
                  }

                  if (this.mc.field_1690.field_1903.method_1434()
                     && !this.mc.field_1690.field_1832.method_1434()
                     && !this.mc.field_1724.method_24828()
                     && !this.mc.field_1687.method_8320(this.bp).method_26215()
                     && (Boolean)this.fastTower.get()) {
                     this.mc.field_1724.method_18800(0.0, -0.28F, 0.0);
                  }
               }

               if (!this.mc.field_1687.method_8320(this.bp).method_26215()) {
                  this.prevBp.method_10101(this.bp);
               }
            }
         }
      }
   }

   private float getYaw(class_2350 direction) {
      return switch (direction) {
         case field_11043 -> 180.0F;
         case field_11035 -> 0.0F;
         case field_11034 -> -90.0F;
         case field_11039 -> 90.0F;
         default -> this.mc.field_1724.method_36454();
      };
   }

   private float getPitch(class_2350 dir) {
      return switch (dir) {
         case field_11033 -> 90.0F;
         case field_11036 -> -90.0F;
         default -> 76.55F + new Random().nextFloat(2.0F);
      };
   }

   public boolean scaffolding() {
      return this.isActive() && (!(Boolean)this.onlyOnClick.get() || (Boolean)this.onlyOnClick.get() && this.mc.field_1690.field_1904.method_1434());
   }

   private boolean validItem(class_1799 itemStack, class_2338 pos) {
      if (!(itemStack.method_7909() instanceof class_1747)) {
         return false;
      } else {
         class_2248 block = ((class_1747)itemStack.method_7909()).method_7711();
         if (this.blocksFilter.get() == ScaffoldPlus.ListMode.Blacklist && ((List)this.blocks.get()).contains(block)) {
            return false;
         } else if (this.blocksFilter.get() == ScaffoldPlus.ListMode.Whitelist && !((List)this.blocks.get()).contains(block)) {
            return false;
         } else {
            return !class_2248.method_9614(block.method_9564().method_26220(this.mc.field_1687, pos))
               ? false
               : !(block instanceof class_2346) || !class_2346.method_10128(this.mc.field_1687.method_8320(pos));
         }
      }
   }

   public enum ListMode {
      Whitelist,
      Blacklist;
   }
}
