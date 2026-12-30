package ru.nub5s.galosphericdelight.registry;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.Material;
import net.minecraft.world.level.material.MaterialColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import ru.nub5s.galosphericdelight.GalosphericDelight;
import ru.nub5s.galosphericdelight.block.AzaleaPetalsBlock;
import ru.nub5s.galosphericdelight.block.GDCakeBlock;
import ru.nub5s.galosphericdelight.block.GDPizzaBlock;
import vectorwing.farmersdelight.common.block.PieBlock;

import java.util.function.Supplier;

public class GDBlockRegistry {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, GalosphericDelight.MODID);

    public static final RegistryObject<Block> LICHEN_CORDYCEPS_CRATE = crate("lichen_cordyceps_crate");
    public static final RegistryObject<Block> GOLDEN_LICHEN_CORDYCEPS_CRATE = crate("golden_lichen_cordyceps_crate");
    public static final RegistryObject<Block> ALLURITE_DUST_BAG = bag("allurite_dust_bag");
    public static final RegistryObject<Block> LUMIERE_DUST_BAG = bag("lumiere_dust_bag");
    public static final RegistryObject<Block> AMETHYST_DUST_BAG = bag("amethyst_dust_bag");
    public static final RegistryObject<Block> PINK_SALT_DUST_BAG = bag("pink_salt_dust_bag");
    public static final RegistryObject<Block> ALLURITE_PIE = block("allurite_pie",
            () -> new PieBlock(Properties.copy(Blocks.CAKE), GDItemRegistry.ALLURITE_PIE_SLICE));
    public static final RegistryObject<Block> LUMIERE_PIE = block("lumiere_pie",
            () -> new PieBlock(Properties.copy(Blocks.CAKE), GDItemRegistry.LUMIERE_PIE_SLICE));
    public static final RegistryObject<Block> AMETHYST_PIE = block("amethyst_pie",
            () -> new PieBlock(Properties.copy(Blocks.CAKE), GDItemRegistry.AMETHYST_PIE_SLICE));
    public static final RegistryObject<Block> CAVE_PIZZA = block("cave_pizza",
            () -> new GDPizzaBlock(Properties.copy(Blocks.CAKE), GDItemRegistry.CAVE_PIZZA_SLICE));
    public static final RegistryObject<Block> SALTED_CARAMEL_CAKE = BLOCKS.register("salted_caramel_cake",
            () -> new GDCakeBlock(Properties.copy(Blocks.CAKE)));
    public static final RegistryObject<Block> SALTED_CARAMEL_BRICKS = block("salted_caramel_bricks",
            () -> new Block(caramel()));
    public static final RegistryObject<Block> CHISELED_SALTED_CARAMEL_BRICKS = block("chiseled_salted_caramel_bricks",
            () -> new Block(caramel()));
    public static final RegistryObject<Block> SALTED_CARAMEL_BRICKS_STAIRS = block("salted_caramel_bricks_stairs",
            () -> new StairBlock(() -> SALTED_CARAMEL_BRICKS.get().defaultBlockState(), caramel()));
    public static final RegistryObject<Block> SALTED_CARAMEL_BRICKS_SLAB = block("salted_caramel_bricks_slab",
            () -> new SlabBlock(caramel()));
    public static final RegistryObject<Block> SALTED_CARAMEL_BRICKS_WALL = block("salted_caramel_bricks_wall",
            () -> new WallBlock(caramel()));
    public static final RegistryObject<Block> AZALEA_PETALS = block("azalea_petals",
            () -> new AzaleaPetalsBlock(Properties.of(Material.PLANT, MaterialColor.COLOR_PINK).noCollission().sound(SoundType.AZALEA)));

    static {
        GDItemRegistry.ITEMS.register("salted_caramel_cake",
                () -> new BlockItem(SALTED_CARAMEL_CAKE.get(), GDItemRegistry.properties().stacksTo(1)));
    }

    // 1.20.1 uses Galosphere's pink salt sound, which its 1.19.2 version does not have
    private static Properties caramel() {
        return Properties.copy(Blocks.BRICKS).sound(SoundType.CALCITE);
    }

    private static RegistryObject<Block> crate(String name) {
        return block(name, () -> new Block(Properties.copy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F)));
    }

    private static RegistryObject<Block> bag(String name) {
        return block(name, () -> new Block(Properties.copy(Blocks.WHITE_WOOL)));
    }

    private static RegistryObject<Block> block(String name, Supplier<Block> supplier) {
        RegistryObject<Block> block = BLOCKS.register(name, supplier);
        GDItemRegistry.ITEMS.register(name, () -> new BlockItem(block.get(), GDItemRegistry.properties()));
        return block;
    }
}
