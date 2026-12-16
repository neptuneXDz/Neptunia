package de.Jakob.navine;

import de.Jakob.navine.modules.AttackEffects;
import de.Jakob.navine.modules.GrimNoSlow;
import de.Jakob.navine.modules.GrimSpeedMine;
import de.Jakob.navine.modules.GrimVelocity;
import de.Jakob.navine.modules.InfAura;
import de.Jakob.navine.modules.NavineAirstrike;
import de.Jakob.navine.modules.ReachPlus;
import de.Jakob.navine.modules.ScaffoldPlus;
import de.Jakob.navine.modules.TNTTimer;
import de.Jakob.navine.modules.UwU;
import de.Jakob.navine.modules.VulcanGlide;
import meteordevelopment.meteorclient.addons.GithubRepo;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;

public class Addon extends MeteorAddon {
    public static final Category CATEGORY = new Category("Neptunia");

    @Override
    public void onInitialize() {
        Modules modules = Modules.get();
        modules.add(new AttackEffects());
        modules.add(new GrimNoSlow());
        modules.add(new GrimSpeedMine());
        modules.add(new GrimVelocity());
        modules.add(new InfAura());
        modules.add(new NavineAirstrike());
        modules.add(new ReachPlus());
        modules.add(new ScaffoldPlus());
        modules.add(new TNTTimer());
        modules.add(new UwU());
        modules.add(new VulcanGlide());
    }

    @Override
    public void onRegisterCategories() {
        Modules.registerCategory(CATEGORY);
    }

    @Override
    public String getPackage() {
        return "de.Jakob.navine";
    }

    @Override
    public GithubRepo getRepo() {
        return new GithubRepo("neptuneXDz", "Neptunia");
    }
}
