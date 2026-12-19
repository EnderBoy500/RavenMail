package net.enderboy.ravenmail.client;

import net.enderboy.ravenmail.block.RavenEggBlockEntity;
import net.enderboy.ravenmail.client.entity.model.RavenBabyModel;
import net.enderboy.ravenmail.client.entity.model.RavenModel;
import net.enderboy.ravenmail.client.entity.RavenRenderer;
import net.enderboy.ravenmail.RavenMailContent;
import net.enderboy500.enderlib.api.client.ColorMapHelper;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.color.block.BlockTintSources;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.GrassColor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

public class RavenMailClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModelLayerRegistry.registerModelLayer(RavenModel.RAVEN, RavenModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(RavenBabyModel.RAVEN_BABY, RavenBabyModel::createBodyLayer);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, RavenMailContent.RAVEN, RavenRenderer::new);
        BlockColorRegistry.register(List.of(ravenEgg()), RavenMailContent.RAVEN_EGG);
    }

    public static BlockTintSource ravenEgg() {
        return new BlockTintSource() {
            public int color(final BlockState state) {
                return GrassColor.getDefaultColor();
            }

            public int colorInWorld(final BlockState state, final BlockAndTintGetter level, final BlockPos pos) {
                if (level.getBlockEntity(pos) != null && level.getBlockEntity(pos) instanceof RavenEggBlockEntity ravenEggBlockEntity && ravenEggBlockEntity.getRavenVariant() != null) return ravenEggBlockEntity.getRavenVariant().value().color();
                return 4539729;
            }
        };
    }
}
