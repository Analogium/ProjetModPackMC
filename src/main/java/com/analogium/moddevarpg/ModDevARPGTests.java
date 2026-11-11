package com.analogium.moddevarpg;

import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

/**
 * Gametests du mod, découverts par NeoForge grâce à {@link GameTestHolder}. Sans préfixe,
 * le gabarit « empty » désigne {@code data/moddevarpg/structure/empty.nbt}.
 */
@GameTestHolder(ModDevARPG.MODID)
@PrefixGameTestTemplate(false)
public class ModDevARPGTests {
    /** Réussit dès que le serveur de test démarre avec le mod. */
    @GameTest(template = "empty")
    public static void modLoads(GameTestHelper helper) {
        helper.succeed();
    }
}
