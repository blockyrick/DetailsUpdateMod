/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package blockyrick.mod.details_update_mod.init;

import net.neoforged.neoforge.transfer.item.WorldlyContainerWrapper;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.registries.BuiltInRegistries;

import blockyrick.mod.details_update_mod.block.entity.*;
import blockyrick.mod.details_update_mod.DetailsUpdateModMod;

@EventBusSubscriber
public class DetailsUpdateModModBlockEntities {
	public static final DeferredRegister<BlockEntityType<?>> REGISTRY = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, DetailsUpdateModMod.MODID);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BlueshroomFibersPlanksBlockEntity>> BLUESHROOM_FIBERS_PLANKS = register("blueshroom_fibers_planks", DetailsUpdateModModBlocks.BLUESHROOM_FIBERS_PLANKS,
			BlueshroomFibersPlanksBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GlowshroomFibersPlanksBlockEntity>> GLOWSHROOM_FIBERS_PLANKS = register("glowshroom_fibers_planks", DetailsUpdateModModBlocks.GLOWSHROOM_FIBERS_PLANKS,
			GlowshroomFibersPlanksBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GlowshroomFibersStairsBlockEntity>> GLOWSHROOM_FIBERS_STAIRS = register("glowshroom_fibers_stairs", DetailsUpdateModModBlocks.GLOWSHROOM_FIBERS_STAIRS,
			GlowshroomFibersStairsBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GlowshroomFibersSlabBlockEntity>> GLOWSHROOM_FIBERS_SLAB = register("glowshroom_fibers_slab", DetailsUpdateModModBlocks.GLOWSHROOM_FIBERS_SLAB,
			GlowshroomFibersSlabBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GlowshroomFibersFenceBlockEntity>> GLOWSHROOM_FIBERS_FENCE = register("glowshroom_fibers_fence", DetailsUpdateModModBlocks.GLOWSHROOM_FIBERS_FENCE,
			GlowshroomFibersFenceBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GlowshroomFibersFenceGateBlockEntity>> GLOWSHROOM_FIBERS_FENCE_GATE = register("glowshroom_fibers_fence_gate", DetailsUpdateModModBlocks.GLOWSHROOM_FIBERS_FENCE_GATE,
			GlowshroomFibersFenceGateBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GlowshroomFibersButtonBlockEntity>> GLOWSHROOM_FIBERS_BUTTON = register("glowshroom_fibers_button", DetailsUpdateModModBlocks.GLOWSHROOM_FIBERS_BUTTON,
			GlowshroomFibersButtonBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GlowshroomFibersPressurePlateBlockEntity>> GLOWSHROOM_FIBERS_PRESSURE_PLATE = register("glowshroom_fibers_pressure_plate",
			DetailsUpdateModModBlocks.GLOWSHROOM_FIBERS_PRESSURE_PLATE, GlowshroomFibersPressurePlateBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GlowshroomFibersTilesBlockEntity>> GLOWSHROOM_FIBERS_TILES = register("glowshroom_fibers_tiles", DetailsUpdateModModBlocks.GLOWSHROOM_FIBERS_TILES,
			GlowshroomFibersTilesBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GlowshroomFibersDoorBlockEntity>> GLOWSHROOM_FIBERS_DOOR = register("glowshroom_fibers_door", DetailsUpdateModModBlocks.GLOWSHROOM_FIBERS_DOOR,
			GlowshroomFibersDoorBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OrangeTintedGlowshroomFibersPlanksBlockEntity>> ORANGE_TINTED_GLOWSHROOM_FIBERS_PLANKS = register("orange_tinted_glowshroom_fibers_planks",
			DetailsUpdateModModBlocks.ORANGE_TINTED_GLOWSHROOM_FIBERS_PLANKS, OrangeTintedGlowshroomFibersPlanksBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OrangeTintedGlowshroomFibersStairsBlockEntity>> ORANGE_TINTED_GLOWSHROOM_FIBERS_STAIRS = register("orange_tinted_glowshroom_fibers_stairs",
			DetailsUpdateModModBlocks.ORANGE_TINTED_GLOWSHROOM_FIBERS_STAIRS, OrangeTintedGlowshroomFibersStairsBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OrangeTintedGlowshroomFibersSlabBlockEntity>> ORANGE_TINTED_GLOWSHROOM_FIBERS_SLAB = register("orange_tinted_glowshroom_fibers_slab",
			DetailsUpdateModModBlocks.ORANGE_TINTED_GLOWSHROOM_FIBERS_SLAB, OrangeTintedGlowshroomFibersSlabBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OrangeTintedGlowshroomFibersFenceBlockEntity>> ORANGE_TINTED_GLOWSHROOM_FIBERS_FENCE = register("orange_tinted_glowshroom_fibers_fence",
			DetailsUpdateModModBlocks.ORANGE_TINTED_GLOWSHROOM_FIBERS_FENCE, OrangeTintedGlowshroomFibersFenceBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OrangeTintedGlowshroomFibersFenceGateBlockEntity>> ORANGE_TINTED_GLOWSHROOM_FIBERS_FENCE_GATE = register("orange_tinted_glowshroom_fibers_fence_gate",
			DetailsUpdateModModBlocks.ORANGE_TINTED_GLOWSHROOM_FIBERS_FENCE_GATE, OrangeTintedGlowshroomFibersFenceGateBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OrangeTintedGlowshroomFibersButtonBlockEntity>> ORANGE_TINTED_GLOWSHROOM_FIBERS_BUTTON = register("orange_tinted_glowshroom_fibers_button",
			DetailsUpdateModModBlocks.ORANGE_TINTED_GLOWSHROOM_FIBERS_BUTTON, OrangeTintedGlowshroomFibersButtonBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OrangeTintedGlowshroomFibersPressurePlateBlockEntity>> ORANGE_TINTED_GLOWSHROOM_FIBERS_PRESSURE_PLATE = register("orange_tinted_glowshroom_fibers_pressure_plate",
			DetailsUpdateModModBlocks.ORANGE_TINTED_GLOWSHROOM_FIBERS_PRESSURE_PLATE, OrangeTintedGlowshroomFibersPressurePlateBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OrangeTintedGlowshroomFibersTilesBlockEntity>> ORANGE_TINTED_GLOWSHROOM_FIBERS_TILES = register("orange_tinted_glowshroom_fibers_tiles",
			DetailsUpdateModModBlocks.ORANGE_TINTED_GLOWSHROOM_FIBERS_TILES, OrangeTintedGlowshroomFibersTilesBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OrangeTintedGlowshroomFibersDoorBlockEntity>> ORANGE_TINTED_GLOWSHROOM_FIBERS_DOOR = register("orange_tinted_glowshroom_fibers_door",
			DetailsUpdateModModBlocks.ORANGE_TINTED_GLOWSHROOM_FIBERS_DOOR, OrangeTintedGlowshroomFibersDoorBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GlowshroomFibersTrapdoorBlockEntity>> GLOWSHROOM_FIBERS_TRAPDOOR = register("glowshroom_fibers_trapdoor", DetailsUpdateModModBlocks.GLOWSHROOM_FIBERS_TRAPDOOR,
			GlowshroomFibersTrapdoorBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OrangeTintedGlowshroomFibersTrapdoorBlockEntity>> ORANGE_TINTED_GLOWSHROOM_FIBERS_TRAPDOOR = register("orange_tinted_glowshroom_fibers_trapdoor",
			DetailsUpdateModModBlocks.ORANGE_TINTED_GLOWSHROOM_FIBERS_TRAPDOOR, OrangeTintedGlowshroomFibersTrapdoorBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<IronPlatePipeBlockEntity>> IRON_PLATE_PIPE = register("iron_plate_pipe", DetailsUpdateModModBlocks.IRON_PLATE_PIPE, IronPlatePipeBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<WaxedCopperPipeBlockEntity>> WAXED_COPPER_PIPE = register("waxed_copper_pipe", DetailsUpdateModModBlocks.WAXED_COPPER_PIPE, WaxedCopperPipeBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<WaxedExposedCopperPipeBlockEntity>> WAXED_EXPOSED_COPPER_PIPE = register("waxed_exposed_copper_pipe", DetailsUpdateModModBlocks.WAXED_EXPOSED_COPPER_PIPE,
			WaxedExposedCopperPipeBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<WaxedWeatheredCopperPipeBlockEntity>> WAXED_WEATHERED_COPPER_PIPE = register("waxed_weathered_copper_pipe", DetailsUpdateModModBlocks.WAXED_WEATHERED_COPPER_PIPE,
			WaxedWeatheredCopperPipeBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<WaxedOxidizedCopperPipeBlockEntity>> WAXED_OXIDIZED_COPPER_PIPE = register("waxed_oxidized_copper_pipe", DetailsUpdateModModBlocks.WAXED_OXIDIZED_COPPER_PIPE,
			WaxedOxidizedCopperPipeBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<DeepslateVaseBlockEntity>> DEEPSLATE_VASE = register("deepslate_vase", DetailsUpdateModModBlocks.DEEPSLATE_VASE, DeepslateVaseBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PlacedWritableBookBlockEntity>> PLACED_WRITABLE_BOOK = register("placed_writable_book", DetailsUpdateModModBlocks.PLACED_WRITABLE_BOOK, PlacedWritableBookBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AcaciaBarrelBlockEntity>> ACACIA_BARREL = register("acacia_barrel", DetailsUpdateModModBlocks.ACACIA_BARREL, AcaciaBarrelBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BirchBarrelBlockEntity>> BIRCH_BARREL = register("birch_barrel", DetailsUpdateModModBlocks.BIRCH_BARREL, BirchBarrelBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CherryBarrelBlockEntity>> CHERRY_BARREL = register("cherry_barrel", DetailsUpdateModModBlocks.CHERRY_BARREL, CherryBarrelBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CrimsonBarrelBlockEntity>> CRIMSON_BARREL = register("crimson_barrel", DetailsUpdateModModBlocks.CRIMSON_BARREL, CrimsonBarrelBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<DarkOakBarrelBlockEntity>> DARK_OAK_BARREL = register("dark_oak_barrel", DetailsUpdateModModBlocks.DARK_OAK_BARREL, DarkOakBarrelBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<JungleBarrelBlockEntity>> JUNGLE_BARREL = register("jungle_barrel", DetailsUpdateModModBlocks.JUNGLE_BARREL, JungleBarrelBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OakBarrelBlockEntity>> OAK_BARREL = register("oak_barrel", DetailsUpdateModModBlocks.OAK_BARREL, OakBarrelBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MangroveBarrelBlockEntity>> MANGROVE_BARREL = register("mangrove_barrel", DetailsUpdateModModBlocks.MANGROVE_BARREL, MangroveBarrelBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<WarpedBarrelBlockEntity>> WARPED_BARREL = register("warped_barrel", DetailsUpdateModModBlocks.WARPED_BARREL, WarpedBarrelBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PaleOakBarrelBlockEntity>> PALE_OAK_BARREL = register("pale_oak_barrel", DetailsUpdateModModBlocks.PALE_OAK_BARREL, PaleOakBarrelBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AzaleaBarrelBlockEntity>> AZALEA_BARREL = register("azalea_barrel", DetailsUpdateModModBlocks.AZALEA_BARREL, AzaleaBarrelBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SpookyWeepingWillowBarrelBlockEntity>> SPOOKY_WEEPING_WILLOW_BARREL = register("spooky_weeping_willow_barrel", DetailsUpdateModModBlocks.SPOOKY_WEEPING_WILLOW_BARREL,
			SpookyWeepingWillowBarrelBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<WindyCypressBarrelBlockEntity>> WINDY_CYPRESS_BARREL = register("windy_cypress_barrel", DetailsUpdateModModBlocks.WINDY_CYPRESS_BARREL, WindyCypressBarrelBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CorkOakBarrelBlockEntity>> CORK_OAK_BARREL = register("cork_oak_barrel", DetailsUpdateModModBlocks.CORK_OAK_BARREL, CorkOakBarrelBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GlassJarBlockEntity>> GLASS_JAR = register("glass_jar", DetailsUpdateModModBlocks.GLASS_JAR, GlassJarBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BlackStainedGlassJarBlockEntity>> BLACK_STAINED_GLASS_JAR = register("black_stained_glass_jar", DetailsUpdateModModBlocks.BLACK_STAINED_GLASS_JAR,
			BlackStainedGlassJarBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BlueStainedGlassJarBlockEntity>> BLUE_STAINED_GLASS_JAR = register("blue_stained_glass_jar", DetailsUpdateModModBlocks.BLUE_STAINED_GLASS_JAR,
			BlueStainedGlassJarBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BrownStainedGlassJarBlockEntity>> BROWN_STAINED_GLASS_JAR = register("brown_stained_glass_jar", DetailsUpdateModModBlocks.BROWN_STAINED_GLASS_JAR,
			BrownStainedGlassJarBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CyanStainedGlassJarBlockEntity>> CYAN_STAINED_GLASS_JAR = register("cyan_stained_glass_jar", DetailsUpdateModModBlocks.CYAN_STAINED_GLASS_JAR,
			CyanStainedGlassJarBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GrayStainedGlassJarBlockEntity>> GRAY_STAINED_GLASS_JAR = register("gray_stained_glass_jar", DetailsUpdateModModBlocks.GRAY_STAINED_GLASS_JAR,
			GrayStainedGlassJarBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GreenStainedGlassJarBlockEntity>> GREEN_STAINED_GLASS_JAR = register("green_stained_glass_jar", DetailsUpdateModModBlocks.GREEN_STAINED_GLASS_JAR,
			GreenStainedGlassJarBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<LightBlueStainedGlassJarBlockEntity>> LIGHT_BLUE_STAINED_GLASS_JAR = register("light_blue_stained_glass_jar", DetailsUpdateModModBlocks.LIGHT_BLUE_STAINED_GLASS_JAR,
			LightBlueStainedGlassJarBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<LightGrayStainedGlassJarBlockEntity>> LIGHT_GRAY_STAINED_GLASS_JAR = register("light_gray_stained_glass_jar", DetailsUpdateModModBlocks.LIGHT_GRAY_STAINED_GLASS_JAR,
			LightGrayStainedGlassJarBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<LimeStainedGlassJarBlockEntity>> LIME_STAINED_GLASS_JAR = register("lime_stained_glass_jar", DetailsUpdateModModBlocks.LIME_STAINED_GLASS_JAR,
			LimeStainedGlassJarBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MagentaStainedGlassJarBlockEntity>> MAGENTA_STAINED_GLASS_JAR = register("magenta_stained_glass_jar", DetailsUpdateModModBlocks.MAGENTA_STAINED_GLASS_JAR,
			MagentaStainedGlassJarBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OrangeStainedGlassJarBlockEntity>> ORANGE_STAINED_GLASS_JAR = register("orange_stained_glass_jar", DetailsUpdateModModBlocks.ORANGE_STAINED_GLASS_JAR,
			OrangeStainedGlassJarBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PinkStainedGlassJarBlockEntity>> PINK_STAINED_GLASS_JAR = register("pink_stained_glass_jar", DetailsUpdateModModBlocks.PINK_STAINED_GLASS_JAR,
			PinkStainedGlassJarBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PurpleStainedGlassJarBlockEntity>> PURPLE_STAINED_GLASS_JAR = register("purple_stained_glass_jar", DetailsUpdateModModBlocks.PURPLE_STAINED_GLASS_JAR,
			PurpleStainedGlassJarBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<RedStainedGlassJarBlockEntity>> RED_STAINED_GLASS_JAR = register("red_stained_glass_jar", DetailsUpdateModModBlocks.RED_STAINED_GLASS_JAR, RedStainedGlassJarBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<WhiteStainedGlassJarBlockEntity>> WHITE_STAINED_GLASS_JAR = register("white_stained_glass_jar", DetailsUpdateModModBlocks.WHITE_STAINED_GLASS_JAR,
			WhiteStainedGlassJarBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<YellowStainedGlassJarBlockEntity>> YELLOW_STAINED_GLASS_JAR = register("yellow_stained_glass_jar", DetailsUpdateModModBlocks.YELLOW_STAINED_GLASS_JAR,
			YellowStainedGlassJarBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PoplarBarrelBlockEntity>> POPLAR_BARREL = register("poplar_barrel", DetailsUpdateModModBlocks.POPLAR_BARREL, PoplarBarrelBlockEntity::new);

	// Start of user code block custom block entities
	// End of user code block custom block entities
	private static <T extends BlockEntity> DeferredHolder<BlockEntityType<?>, BlockEntityType<T>> register(String registryname, DeferredHolder<Block, Block> block, BlockEntityType.BlockEntitySupplier<T> supplier) {
		return REGISTRY.register(registryname, () -> new BlockEntityType(supplier, block.get()));
	}

	@SubscribeEvent
	public static void registerCapabilities(RegisterCapabilitiesEvent event) {
		event.registerBlockEntity(Capabilities.Item.BLOCK, BLUESHROOM_FIBERS_PLANKS.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, GLOWSHROOM_FIBERS_PLANKS.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, GLOWSHROOM_FIBERS_STAIRS.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, GLOWSHROOM_FIBERS_SLAB.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, GLOWSHROOM_FIBERS_FENCE.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, GLOWSHROOM_FIBERS_FENCE_GATE.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, GLOWSHROOM_FIBERS_BUTTON.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, GLOWSHROOM_FIBERS_PRESSURE_PLATE.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, GLOWSHROOM_FIBERS_TILES.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, GLOWSHROOM_FIBERS_DOOR.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, ORANGE_TINTED_GLOWSHROOM_FIBERS_PLANKS.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, ORANGE_TINTED_GLOWSHROOM_FIBERS_STAIRS.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, ORANGE_TINTED_GLOWSHROOM_FIBERS_SLAB.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, ORANGE_TINTED_GLOWSHROOM_FIBERS_FENCE.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, ORANGE_TINTED_GLOWSHROOM_FIBERS_FENCE_GATE.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, ORANGE_TINTED_GLOWSHROOM_FIBERS_BUTTON.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, ORANGE_TINTED_GLOWSHROOM_FIBERS_PRESSURE_PLATE.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, ORANGE_TINTED_GLOWSHROOM_FIBERS_TILES.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, ORANGE_TINTED_GLOWSHROOM_FIBERS_DOOR.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, GLOWSHROOM_FIBERS_TRAPDOOR.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, ORANGE_TINTED_GLOWSHROOM_FIBERS_TRAPDOOR.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, IRON_PLATE_PIPE.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, WAXED_COPPER_PIPE.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, WAXED_EXPOSED_COPPER_PIPE.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, WAXED_WEATHERED_COPPER_PIPE.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, WAXED_OXIDIZED_COPPER_PIPE.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, DEEPSLATE_VASE.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, PLACED_WRITABLE_BOOK.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, ACACIA_BARREL.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, BIRCH_BARREL.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, CHERRY_BARREL.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, CRIMSON_BARREL.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, DARK_OAK_BARREL.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, JUNGLE_BARREL.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, OAK_BARREL.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, MANGROVE_BARREL.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, WARPED_BARREL.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, PALE_OAK_BARREL.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, AZALEA_BARREL.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, SPOOKY_WEEPING_WILLOW_BARREL.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, WINDY_CYPRESS_BARREL.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, CORK_OAK_BARREL.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, GLASS_JAR.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, BLACK_STAINED_GLASS_JAR.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, BLUE_STAINED_GLASS_JAR.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, BROWN_STAINED_GLASS_JAR.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, CYAN_STAINED_GLASS_JAR.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, GRAY_STAINED_GLASS_JAR.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, GREEN_STAINED_GLASS_JAR.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, LIGHT_BLUE_STAINED_GLASS_JAR.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, LIGHT_GRAY_STAINED_GLASS_JAR.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, LIME_STAINED_GLASS_JAR.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, MAGENTA_STAINED_GLASS_JAR.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, ORANGE_STAINED_GLASS_JAR.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, PINK_STAINED_GLASS_JAR.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, PURPLE_STAINED_GLASS_JAR.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, RED_STAINED_GLASS_JAR.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, WHITE_STAINED_GLASS_JAR.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, YELLOW_STAINED_GLASS_JAR.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, POPLAR_BARREL.get(), WorldlyContainerWrapper::new);
	}
}