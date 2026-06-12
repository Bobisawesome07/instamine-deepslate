package org.bobisawesome.instamine_deepslate.mixins;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import javax.swing.text.html.BlockView;

@Mixin(BlockBehaviour.class)
public class AbstractBlockMixin {
    @Inject(at = @At("HEAD"), method = "calcBlockBreakingDelta(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;)F"", cancellable = true)
    public void checkDeepslate(BlockState state, Player player, BlockView world, BlockPos pos, CallbackInfoReturnable<Float> ci){
        if(state.getBlock().equals(Blocks.DEEPSLATE)){
            int i = player.hasCorrectToolForDrops(state) ? 30 : 100;
            ci.setReturnValue(player.getDestroySpeed(state) / 1.6F / (float)i);
        }
    }
}
