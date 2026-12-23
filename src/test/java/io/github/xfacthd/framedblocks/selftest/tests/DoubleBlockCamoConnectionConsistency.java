package io.github.xfacthd.framedblocks.selftest.tests;

import io.github.xfacthd.framedblocks.api.block.IFramedDoubleBlock;
import io.github.xfacthd.framedblocks.api.block.cache.DoubleBlockStateCache;
import io.github.xfacthd.framedblocks.api.block.doubleblock.CamoGetter;
import io.github.xfacthd.framedblocks.api.model.wrapping.statemerger.StateMerger;
import io.github.xfacthd.framedblocks.api.util.DirUtils;
import io.github.xfacthd.framedblocks.common.util.FramedUtils;
import io.github.xfacthd.framedblocks.selftest.SelfTestReporter;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public final class DoubleBlockCamoConnectionConsistency {
    public static void checkConnectionConsistency(SelfTestReporter reporter, List<Block> blocks) {
        reporter.startTest("camo connection consistency");

        blocks.stream()
                .filter(IFramedDoubleBlock.class::isInstance)
                .map(IFramedDoubleBlock.class::cast)
                .forEach(block -> {
                    StateMerger stateMerger = block.getStateMerger();
                    List<Inconsistency> inconsistencies = new ArrayList<>();
                    ((Block) block).getStateDefinition()
                            .getPossibleStates()
                            .stream()
                            .map(stateMerger)
                            .distinct()
                            .forEach(state -> {
                        DoubleBlockStateCache cache = block.getCache(state);
                        DirUtils.forAllDirections(side -> DirUtils.forAllDirectionsAndNull(edge -> {
                            boolean connect = cache.canConnectFullEdge(side, edge);
                            boolean hasCamo = cache.getCamoGetter(side, edge) != CamoGetter.NONE;

                            if (connect != hasCamo) {
                                inconsistencies.add(new Inconsistency(state, side, edge, hasCamo, connect));
                            }
                        }));
                    });
                    if (!inconsistencies.isEmpty()) {
                        StringBuilder builder = new StringBuilder();
                        for (Inconsistency inconsistency : inconsistencies) {
                            builder.append("\n\t")
                                    .append(FramedUtils.printMergedState(inconsistency.state))
                                    .append(" on side ")
                                    .append(inconsistency.side)
                                    .append(" at edge ")
                                    .append(inconsistency.edge)
                                    .append(" (camo: ")
                                    .append(inconsistency.camo)
                                    .append(", connect: ")
                                    .append(inconsistency.connect)
                                    .append(")");
                        }
                        reporter.warn("Block '{}' has inconsistent camo-connection relation:{}", block, builder.toString());
                    }
                });

        reporter.endTest();
    }

    private record Inconsistency(BlockState state, Direction side, @Nullable Direction edge, boolean camo, boolean connect) {}

    private DoubleBlockCamoConnectionConsistency() { }
}
