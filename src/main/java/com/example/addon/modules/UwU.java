package de.Jakob.navine.modules;

import de.Jakob.navine.Addon;
import de.Jakob.navine.util.UwUSource;
import meteordevelopment.meteorclient.events.game.SendMessageEvent;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;

public class UwU extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private final Setting<Integer> stutterChance = this.sgGeneral
      .add(((Builder)((Builder)((Builder)new Builder().name("stutter-chance")).description("UwU")).defaultValue(25)).range(0, 100).sliderRange(0, 100).build());
   private final Setting<Integer> emojiChance = this.sgGeneral
      .add(((Builder)((Builder)((Builder)new Builder().name("emoji-chance")).description("OwO")).defaultValue(80)).range(0, 100).sliderRange(0, 100).build());
   private final Setting<Boolean> furry = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("furry"))
                  .description("bruh."))
               .defaultValue(false))
            .build()
      );

   public UwU() {
      super(Addon.CATEGORY, "UwU", "yes, i have brain damage");
   }

   @EventHandler
   public void onChat(SendMessageEvent e) {
      e.message = new UwUSource((Integer)this.stutterChance.get(), (Integer)this.emojiChance.get()).uwuify(e.message);
   }

   public boolean editSkins() {
      return this.isActive() && (Boolean)this.furry.get();
   }
}
