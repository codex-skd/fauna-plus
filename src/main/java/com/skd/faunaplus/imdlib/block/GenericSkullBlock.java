/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 1.21.1 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.block;

import com.skd.faunaplus.imdlib.util.HeadType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class GenericSkullBlock extends AnimalSkullBlock implements EntityBlock {

    public final HeadType type;
    public final String id;

    public GenericSkullBlock(HeadType type, String id) {
        this.type = type;
        this.id = id;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return type.createTE(pos, state);
    }
}
