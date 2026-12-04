/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 26.1.2 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.block;

import com.skd.faunaplus.imdlib.util.HeadType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class GenericSkullBlock extends AnimalSkullBlock implements EntityBlock {

    public final HeadType type;
    public final String id;

    public GenericSkullBlock(HeadType type, String id) {
        // 26.1.2: block properties must carry the registry id (setId) at construction time.
        super(BlockBehaviour.Properties.of().sound(SoundType.STONE).strength(0.8F)
                .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(type.getMod(), type.getName() + "_" + id))));
        this.type = type;
        this.id = id;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return type.createTE(pos, state);
    }
}
