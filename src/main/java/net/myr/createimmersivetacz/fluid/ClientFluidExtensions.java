package net.myr.createimmersivetacz.fluid;

import com.mojang.blaze3d.shaders.FogShape;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.myr.createimmersivetacz.fluid.ModFluidTypes;
import org.joml.Vector3f;

@EventBusSubscriber(modid = "createimmersivetacz", value = Dist.CLIENT)
public class ClientFluidExtensions {

    @SubscribeEvent
    public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
        event.registerFluidType(makeExtensions(
                ModFluidTypes.GUNPOWDER_STILL_RL,
                ModFluidTypes.GUNPOWDER_FLOW_RL,
                0xFFFFFFFF,
                new Vector3f(225f / 255f, 225f / 255f, 225f / 255f)
        ), ModFluidTypes.GUNPOWDER_FLUID_TYPE.get());

        event.registerFluidType(makeExtensions(
                ModFluidTypes.NITROPOWDER_STILL_RL,
                ModFluidTypes.NITROPOWDER_FLOW_RL,
                0xFFFFFFFF,
                new Vector3f(225f / 255f, 225f / 255f, 225f / 255f)
        ), ModFluidTypes.NITROPOWDER_FLUID_TYPE.get());
    }

    private static IClientFluidTypeExtensions makeExtensions(ResourceLocation still, ResourceLocation flow,
                                                             int tint, Vector3f fogColor) {
        return new IClientFluidTypeExtensions() {
            @Override
            public ResourceLocation getStillTexture() {
                return still;
            }

            @Override
            public ResourceLocation getFlowingTexture() {
                return flow;
            }

            @Override
            public int getTintColor() {
                return tint;
            }

            @Override
            public Vector3f modifyFogColor(Camera camera, float partialTick, ClientLevel level,
                                           int renderDistance, float darkenWorldAmount, Vector3f fluidFogColor) {
                return fogColor;
            }

            @Override
            public void modifyFogRender(Camera camera, FogRenderer.FogMode mode, float renderDistance, float partialTick,
                                        float nearDistance, float farDistance, FogShape shape) {
                RenderSystem.setShaderFogStart(1f);
                RenderSystem.setShaderFogEnd(6f);
            }
        };
    }
}
