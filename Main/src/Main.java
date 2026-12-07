public class Main {
    public static void main(String[] args) {
        Necklace VoidPendant = new Necklace("VoidPendant", 2, 1, 8, 12, 5);
        Necklace DragonHeart = new Necklace("DragonHeart", 0, 5, 2, 0, 25);
        Necklace MoonSigil = new Necklace("MoonSigil", 1, 0, 10, 20, 0);
        Necklace StormChain = new Necklace("StormChain", 5, 2, 0, 5, 8);

        Cloak ShadowVeil = new Cloak("ShadowVeil", 6, 2, 3, 0, 5);
        Cloak PhoenixMantle = new Cloak("PhoenixMantle", 1, 4, 5, 8, 20);
        Cloak FrostShroud = new Cloak("FrostShroud", 0, 8, 2, 10, 15);
        Cloak NightfallCape = new Cloak("NightfallCape", 4, 3, 7, 5, 10);

        Belt TitanGirdle = new Belt("TitanGirdle", 0, 8, 0, 0, 30);
        Belt RuneSash = new Belt("RuneSash", 1, 2, 8, 15, 5);
        Belt SwiftfangBelt = new Belt("SwiftfangBelt", 7, 1, 0, 5, 8);
        Belt EmberCord = new Belt("EmberCord", 2, 3, 6, 10, 12);

        Gauntlet Ironclaw = new Gauntlet("Ironclaw", 3, 6, 0, 0, 15);
        Gauntlet Spellbreaker = new Gauntlet("Spellbreaker", 0, 5, 7, 8, 10);
        Gauntlet ThunderGrip = new Gauntlet("ThunderGrip", 8, 2, 2, 0, 5);
        Gauntlet Soulweaver = new Gauntlet("Soulweaver", 2, 1, 10, 15, 0);

        Sword Doomblade = new Sword("Doomblade", 1, 28, 2.0);
        Sword Kingslayer = new Sword("Kingslayer", 2, 35, 2.5);
        Sword Ashbringer = new Sword("Ashbringer", 3, 42, 3.0);
        Sword Bloodreaver = new Sword("Bloodreaver", 4, 50, 3.5);

        Bow Windpiercer = new Bow("Windpiercer", 1, 22, 0.5);
        Bow StarfallBow = new Bow("StarfallBow", 2, 30, 0.8);
        Bow Ghoststring = new Bow("Ghoststring", 3, 38, 0.4);
        Bow Dragonstorm = new Bow("Dragonstorm", 4, 46, 1.0);

        Wand Voidcaller = new Wand("Voidcaller", 1, 24, 20, 0.3);
        Wand AstralWand = new Wand("AstralWand", 2, 32, 40, 0.5);
        Wand Soulflare = new Wand("Soulflare", 3, 40, 60, 0.7);
        Wand EternityStaff = new Wand("EternityStaff", 4, 48, 80, 0.8);

        Shield AegisOfDawn = new Shield("AegisOfDawn", 8);
        Shield Dragonwall = new Shield("Dragonwall", 12);
        Shield ObsidianBulwark = new Shield("ObsidianBulwark", 16);
        Shield Stormguard = new Shield("Stormguard", 20);


        //=========================================================================================================

        Berserker berserker = new Berserker();
        Mage mage = new Mage();
        Archer archer = new Archer();

        berserker.equipWeapon(Kingslayer);
        mage.equipWeapon(Voidcaller);
        archer.equipWeapon(Dragonstorm);

        berserker.equipShield(Stormguard);
        berserker.equipAccessory(DragonHeart);
        mage.equipAccessory(ShadowVeil);
        archer.equipAccessory(SwiftfangBelt);

        System.out.println(berserker.getInfo());
        System.out.println(mage.getInfo());
        System.out.println(archer.getInfo());

        berserker.attack(mage);
        mage.useSpecialAbility(archer);
        archer.useSpecialAbility(berserker);

        System.out.println("\n=== หลังต่อสู้ ===");
        System.out.println(berserker.getInfo());
        System.out.println(mage.getInfo());
        System.out.println(archer.getInfo());
    }
}