/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class BlockTurkeyRaw extends BlockTurkey {

    public static final MapCodec<BlockTurkeyRaw> CODEC = simpleCodec(BlockTurkeyRaw::new);

    public BlockTurkeyRaw(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BlockTurkey> codec() {
        return CODEC;
    }

    @Override
    protected InteractionResult eat(Level worldIn, BlockPos pos, BlockState state, Player player) {
        if (!player.canEat(false)) {
            return InteractionResult.PASS;
        } else {
            int i = state.getValue(BITES);

            if (i < 7) {
                worldIn.setBlock(pos, state.setValue(BITES, i + 1), 3);
                if (i < 2) {
                    player.getFoodData().eat(1, 0.1F);
                } else {
                    player.getFoodData().eat(2, 0.1F);
                }
            } else {
                worldIn.setBlockAndUpdate(pos, Blocks.AIR.defaultBlockState());
                player.getFoodData().eat(2, 0.1F);
            }
            player.addEffect(new MobEffectInstance(MobEffects.POISON, 400, 1, false, false));
            return InteractionResult.CONSUME;
        }
    }

}
