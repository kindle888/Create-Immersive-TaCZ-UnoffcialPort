package net.myr.createimmersivetacz.fluid;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.myr.createimmersivetacz.CreateImmersiveTacz;

public class ModFluids {
    public static final DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(BuiltInRegistries.FLUID, CreateImmersiveTacz.MOD_ID);

    public static final DeferredHolder<Fluid, FlowingFluid> SOURCE_GUNPOWDER = FLUIDS.register("gunpowder_fluid",
            () -> new BaseFlowingFluid.Source(ModFluids.GUNPOWDER_FLUID_PROPERTIES));
    public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_GUNPOWDER = FLUIDS.register("flowing_gunpowder_fluid",
            () -> new BaseFlowingFluid.Flowing(ModFluids.GUNPOWDER_FLUID_PROPERTIES));

    public static final BaseFlowingFluid.Properties GUNPOWDER_FLUID_PROPERTIES = new BaseFlowingFluid.Properties(
            ModFluidTypes.GUNPOWDER_FLUID_TYPE, SOURCE_GUNPOWDER, FLOWING_GUNPOWDER)
            .slopeFindDistance(2).levelDecreasePerBlock(2);

    public static final DeferredHolder<Fluid, FlowingFluid> SOURCE_NITROPOWDER = FLUIDS.register("nitropowder_fluid",
            () -> new BaseFlowingFluid.Source(ModFluids.NITROPOWDER_FLUID_PROPERTIES));
    public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_NITROPOWDER = FLUIDS.register("flowing_nitropowder_fluid",
            () -> new BaseFlowingFluid.Flowing(ModFluids.NITROPOWDER_FLUID_PROPERTIES));

    public static final BaseFlowingFluid.Properties NITROPOWDER_FLUID_PROPERTIES = new BaseFlowingFluid.Properties(
            ModFluidTypes.NITROPOWDER_FLUID_TYPE, SOURCE_NITROPOWDER, FLOWING_NITROPOWDER)
            .slopeFindDistance(2).levelDecreasePerBlock(2);

    public static void register(IEventBus eventBus) {
        FLUIDS.register(eventBus);
    }
}
