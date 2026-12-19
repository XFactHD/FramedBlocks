package io.github.xfacthd.framedblocks.common.data;

import io.github.xfacthd.framedblocks.api.block.IBlockType;
import io.github.xfacthd.framedblocks.api.block.render.NullCullPredicate;
import io.github.xfacthd.framedblocks.api.predicate.contex.ConTexMode;
import io.github.xfacthd.framedblocks.api.predicate.contex.ConnectionPredicate;
import io.github.xfacthd.framedblocks.api.predicate.cull.SideSkipPredicate;
import io.github.xfacthd.framedblocks.api.predicate.fullface.FullFacePredicate;
import io.github.xfacthd.framedblocks.api.predicate.overlay.BlockOverlayPredicate;
import io.github.xfacthd.framedblocks.api.shapes.ShapeGenerator;
import io.github.xfacthd.framedblocks.api.util.Utils;
import io.github.xfacthd.framedblocks.common.data.conpreds.ConnectionPredicates;
import io.github.xfacthd.framedblocks.common.data.facepreds.FullFacePredicates;
import io.github.xfacthd.framedblocks.common.data.overlaypreds.BlockOverlayPredicates;
import io.github.xfacthd.framedblocks.common.data.shapes.ShapeGenerators;
import io.github.xfacthd.framedblocks.common.data.skippreds.SideSkipPredicates;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

import java.util.Locale;
import java.util.Objects;

@SuppressWarnings("SameParameterValue")
public enum BlockType implements IBlockType {
    FRAMED_CUBE                                     ( true, false, false,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_SLOPE                                    ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_DOUBLE_SLOPE                             ( true,  true, false,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_HALF_SLOPE                               ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_EDGE, Outline.MODEL),
    FRAMED_VERTICAL_HALF_SLOPE                      ( true, false,  true, false,  true, false,  true, ConTexMode.FULL_EDGE, Outline.MODEL),
    FRAMED_DIVIDED_SLOPE                            ( true, false,  true,  true,  true,  true,  true, ConTexMode.FULL_EDGE, Outline.MODEL),
    FRAMED_DOUBLE_HALF_SLOPE                        ( true,  true,  true,  true,  true,  true,  true, ConTexMode.FULL_EDGE, Outline.SIMPLE),
    FRAMED_VERTICAL_DOUBLE_HALF_SLOPE               ( true,  true,  true, false,  true,  true,  true, ConTexMode.FULL_EDGE, Outline.SIMPLE),
    FRAMED_CORNER_SLOPE                             ( true, false,  true,  true,  true, false, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_INNER_CORNER_SLOPE                       ( true, false,  true,  true,  true, false, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_DOUBLE_CORNER                            ( true,  true, false,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_PRISM_CORNER                             ( true, false,  true,  true,  true, false, false, ConTexMode.FULL_EDGE, Outline.MODEL),
    FRAMED_INNER_PRISM_CORNER                       ( true, false,  true,  true,  true, false, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_DOUBLE_PRISM_CORNER                      ( true,  true, false,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_THREEWAY_CORNER                          ( true, false,  true,  true,  true, false, false, ConTexMode.FULL_EDGE, Outline.MODEL),
    FRAMED_INNER_THREEWAY_CORNER                    ( true, false,  true,  true,  true, false, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_DOUBLE_THREEWAY_CORNER                   ( true,  true, false,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_SLOPE_EDGE                               (false, false,  true,  true,  true, false,  true, ConTexMode.FULL_EDGE, Outline.MODEL),
    FRAMED_ELEVATED_SLOPE_EDGE                      ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_ELEVATED_DOUBLE_SLOPE_EDGE               ( true,  true, false,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_STACKED_SLOPE_EDGE                       ( true, false,  true,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_CORNER_SLOPE_EDGE                        (false, false,  true,  true,  true, false, false, ConTexMode.DETAILED,  Outline.MODEL),
    FRAMED_INNER_CORNER_SLOPE_EDGE                  ( true, false,  true,  true,  true, false, false, ConTexMode.FULL_EDGE, Outline.MODEL),
    FRAMED_ELEVATED_CORNER_SLOPE_EDGE               ( true, false,  true,  true,  true, false, false, ConTexMode.FULL_EDGE, Outline.MODEL),
    FRAMED_ELEVATED_INNER_CORNER_SLOPE_EDGE         ( true, false,  true,  true,  true, false, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_ELEV_DOUBLE_CORNER_SLOPE_EDGE            ( true,  true, false,  true,  true,  true, false, ConTexMode.FULL_EDGE, Outline.SIMPLE),
    FRAMED_ELEV_DOUBLE_INNER_CORNER_SLOPE_EDGE      ( true,  true, false,  true,  true,  true, false, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_STACKED_CORNER_SLOPE_EDGE                ( true, false,  true,  true,  true,  true, false, ConTexMode.FULL_EDGE, Outline.MODEL),
    FRAMED_STACKED_INNER_CORNER_SLOPE_EDGE          ( true, false,  true,  true,  true,  true, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_THREEWAY_CORNER_SLOPE_EDGE               (false, false,  true,  true,  true, false, false, ConTexMode.DETAILED,  Outline.MODEL),
    FRAMED_INNER_THREEWAY_CORNER_SLOPE_EDGE         ( true, false,  true,  true,  true, false, false, ConTexMode.FULL_EDGE, Outline.MODEL),
    FRAMED_SLOPE_EDGE_SLAB                          ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_SLOPE_EDGE_PANEL                         ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_SLAB                                     ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_DOUBLE_SLAB                              ( true, false, false,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_ADJ_DOUBLE_SLAB                          ( true,  true, false,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_DIVIDED_SLAB                             ( true, false,  true,  true,  true,  true,  true, ConTexMode.FULL_EDGE, Outline.SIMPLE),
    FRAMED_SLAB_EDGE                                ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_EDGE, Outline.SIMPLE),
    FRAMED_SLAB_CORNER                              (false, false,  true,  true,  true, false,  true, ConTexMode.DETAILED,  Outline.SIMPLE),
    FRAMED_PANEL                                    ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_DOUBLE_PANEL                             ( true, false, false,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_ADJ_DOUBLE_PANEL                         ( true,  true, false,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_DIVIDED_PANEL_HORIZONTAL                 ( true, false,  true,  true,  true,  true,  true, ConTexMode.FULL_EDGE, Outline.SIMPLE),
    FRAMED_DIVIDED_PANEL_VERTICAL                   ( true, false,  true,  true,  true,  true,  true, ConTexMode.FULL_EDGE, Outline.SIMPLE),
    FRAMED_CORNER_PILLAR                            ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_EDGE, Outline.SIMPLE),
    FRAMED_STAIRS                                   ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_DOUBLE_STAIRS                            ( true, false, false,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_HALF_STAIRS                              ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_EDGE, Outline.SIMPLE),
    FRAMED_DIVIDED_STAIRS                           ( true, false,  true,  true,  true,  true,  true, ConTexMode.FULL_EDGE, Outline.SIMPLE),
    FRAMED_DOUBLE_HALF_STAIRS                       ( true, false,  true,  true,  true,  true,  true, ConTexMode.FULL_EDGE, Outline.SIMPLE),
    FRAMED_SLICED_STAIRS_SLAB                       ( true, false,  true,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_SLICED_STAIRS_PANEL                      ( true, false,  true,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_SLOPED_STAIRS                            ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_SLOPED_DOUBLE_STAIRS                     ( true,  true, false,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_SLICED_SLOPED_STAIRS_SLAB                ( true,  true,  true,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_SLICED_SLOPED_STAIRS_SLOPE               ( true,  true,  true,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_VERTICAL_STAIRS                          ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_VERTICAL_DOUBLE_STAIRS                   ( true, false, false,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_VERTICAL_HALF_STAIRS                     ( true, false,  true,  true, false, false,  true, ConTexMode.FULL_EDGE, Outline.SIMPLE),
    FRAMED_VERTICAL_DIVIDED_STAIRS                  ( true, false,  true,  true,  true,  true,  true, ConTexMode.FULL_EDGE, Outline.SIMPLE),
    FRAMED_VERTICAL_DOUBLE_HALF_STAIRS              ( true, false,  true,  true,  true,  true,  true, ConTexMode.FULL_EDGE, Outline.SIMPLE),
    FRAMED_VERTICAL_SLICED_STAIRS                   ( true, false,  true,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_VERTICAL_SLOPED_STAIRS                   ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_VERTICAL_SLOPED_DOUBLE_STAIRS            ( true,  true, false,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_VERTICAL_SLICED_SLOPED_STAIRS_PANEL      ( true,  true,  true,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_VERTICAL_SLICED_SLOPED_STAIRS_SLOPE      ( true,  true,  true,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_THREEWAY_CORNER_PILLAR                   ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_EDGE, Outline.SIMPLE),
    FRAMED_DOUBLE_THREEWAY_CORNER_PILLAR            ( true, false, false,  true,  true,  true,  true, ConTexMode.FULL_EDGE, Outline.SIMPLE),
    FRAMED_WALL                                     (false, false,  true,  true, false, false,  true, ConTexMode.DETAILED,  Outline.SIMPLE),
    FRAMED_FENCE                                    (false, false,  true,  true, false, false,  true, ConTexMode.DETAILED,  Outline.SIMPLE),
    FRAMED_FENCE_GATE                               (false, false, false,  true, false, false,  true, ConTexMode.DETAILED,  Outline.SIMPLE),
    FRAMED_DOOR                                     ( true,  true, false,  true, false, false,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_IRON_DOOR                                ( true,  true, false,  true, false, false,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_TRAPDOOR                                 ( true, false,  true,  true, false, false,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_IRON_TRAPDOOR                            ( true, false,  true,  true, false, false,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_PRESSURE_PLATE                           (false, false, false,  true, false, false,  true, null,                 Outline.SIMPLE),
    FRAMED_WATERLOGGABLE_PRESSURE_PLATE             (false, false,  true, false, false, false,  true, null,                 Outline.SIMPLE),
    FRAMED_STONE_PRESSURE_PLATE                     (false, false, false,  true, false, false,  true, null,                 Outline.SIMPLE),
    FRAMED_WATERLOGGABLE_STONE_PRESSURE_PLATE       (false, false,  true, false, false, false,  true, null,                 Outline.SIMPLE),
    FRAMED_OBSIDIAN_PRESSURE_PLATE                  (false, false, false,  true, false, false,  true, null,                 Outline.SIMPLE),
    FRAMED_WATERLOGGABLE_OBSIDIAN_PRESSURE_PLATE    (false, false,  true, false, false, false,  true, null,                 Outline.SIMPLE),
    FRAMED_GOLD_PRESSURE_PLATE                      (false, false, false,  true, false, false,  true, null,                 Outline.SIMPLE),
    FRAMED_WATERLOGGABLE_GOLD_PRESSURE_PLATE        (false, false,  true, false, false, false,  true, null,                 Outline.SIMPLE),
    FRAMED_IRON_PRESSURE_PLATE                      (false, false, false,  true, false, false,  true, null,                 Outline.SIMPLE),
    FRAMED_WATERLOGGABLE_IRON_PRESSURE_PLATE        (false, false,  true, false, false, false,  true, null,                 Outline.SIMPLE),
    FRAMED_LADDER                                   (false, false,  true,  true, false, false,  true, ConTexMode.DETAILED,  Outline.SIMPLE),
    FRAMED_BUTTON                                   (false, false, false,  true, false, false,  true, null,                 Outline.SIMPLE),
    FRAMED_STONE_BUTTON                             (false, false, false,  true, false, false,  true, null,                 Outline.SIMPLE),
    FRAMED_LARGE_BUTTON                             (false, false, false,  true, false, false,  true, null,                 Outline.SIMPLE),
    FRAMED_LARGE_STONE_BUTTON                       (false, false, false,  true, false, false,  true, null,                 Outline.SIMPLE),
    FRAMED_LEVER                                    (false, false, false,  true, false, false,  true, null,                 Outline.SIMPLE),
    FRAMED_SIGN                                     (false,  true,  true,  true, false, false,  true, null,                 Outline.SIMPLE),
    FRAMED_WALL_SIGN                                (false,  true,  true, false, false, false,  true, null,                 Outline.SIMPLE),
    FRAMED_HANGING_SIGN                             (false,  true,  true,  true, false, false,  true, null,                 Outline.SIMPLE),
    FRAMED_WALL_HANGING_SIGN                        (false,  true,  true, false, false, false,  true, null,                 Outline.SIMPLE),
    FRAMED_TORCH                                    (false, false, false,  true, false, false, false, null,                 Outline.SIMPLE),
    FRAMED_WALL_TORCH                               (false, false, false, false, false, false, false, null,                 Outline.SIMPLE),
    FRAMED_SOUL_TORCH                               (false, false, false,  true, false, false, false, null,                 Outline.SIMPLE),
    FRAMED_SOUL_WALL_TORCH                          (false, false, false, false, false, false, false, null,                 Outline.SIMPLE),
    FRAMED_COPPER_TORCH                             (false, false, false,  true, false, false, false, null,                 Outline.SIMPLE),
    FRAMED_COPPER_WALL_TORCH                        (false, false, false, false, false, false, false, null,                 Outline.SIMPLE),
    FRAMED_REDSTONE_TORCH                           (false, false, false,  true, false, false, false, null,                 Outline.SIMPLE),
    FRAMED_REDSTONE_WALL_TORCH                      (false, false, false, false, false, false, false, null,                 Outline.SIMPLE),
    FRAMED_BOARD                                    ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_HALF_BOARD                               ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_EDGE, Outline.SIMPLE),
    FRAMED_DIVIDED_BOARD                            ( true, false,  true,  true,  true,  true,  true, ConTexMode.FULL_EDGE, Outline.SIMPLE),
    FRAMED_CORNER_BOARD                             ( true, false,  true,  true,  true, false,  true, ConTexMode.DETAILED,  Outline.SIMPLE),
    FRAMED_INNER_CORNER_BOARD                       ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_EDGE, Outline.SIMPLE),
    FRAMED_DOUBLE_CORNER_BOARD                      ( true, false,  true,  true,  true,  true,  true, ConTexMode.FULL_EDGE, Outline.SIMPLE),
    FRAMED_CORNER_STRIP                             (false, false,  true,  true,  true, false,  true, ConTexMode.FULL_EDGE, Outline.SIMPLE),
    FRAMED_LATTICE                                  ( true, false,  true,  true,  true, false,  true, ConTexMode.DETAILED,  Outline.SIMPLE),
    FRAMED_THICK_LATTICE                            ( true, false,  true,  true,  true, false,  true, ConTexMode.DETAILED,  Outline.SIMPLE),
    FRAMED_CHEST                                    (false,  true,  true,  true, false, false, false, ConTexMode.DETAILED,  Outline.SIMPLE),
    FRAMED_SECRET_STORAGE                           ( true,  true, false,  true, false, false,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_TANK                                     ( true,  true, false,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_BARS                                     (false, false,  true,  true,  true, false,  true, null,                 Outline.SIMPLE),
    FRAMED_PANE                                     (false, false,  true,  true,  true, false,  true, ConTexMode.DETAILED,  Outline.SIMPLE),
    FRAMED_HORIZONTAL_PANE                          ( true, false,  true,  true,  true, false,  true, ConTexMode.DETAILED,  Outline.SIMPLE),
    FRAMED_RAIL_SLOPE                               ( true, false,  true,  true, false, false,  true, ConTexMode.FULL_FACE, Outline.CUSTOM),
    FRAMED_POWERED_RAIL_SLOPE                       ( true, false,  true,  true, false, false,  true, ConTexMode.FULL_FACE, Outline.CUSTOM),
    FRAMED_DETECTOR_RAIL_SLOPE                      ( true, false,  true,  true, false, false,  true, ConTexMode.FULL_FACE, Outline.CUSTOM),
    FRAMED_ACTIVATOR_RAIL_SLOPE                     ( true, false,  true,  true, false, false,  true, ConTexMode.FULL_FACE, Outline.CUSTOM),
    FRAMED_FANCY_RAIL                               (false, false,  true,  true, false, false, false, null,                 Outline.SIMPLE),
    FRAMED_FANCY_POWERED_RAIL                       (false, false,  true,  true, false, false, false, null,                 Outline.SIMPLE),
    FRAMED_FANCY_DETECTOR_RAIL                      (false, false,  true,  true, false, false, false, null,                 Outline.SIMPLE),
    FRAMED_FANCY_ACTIVATOR_RAIL                     (false, false,  true,  true, false, false, false, null,                 Outline.SIMPLE),
    FRAMED_FANCY_RAIL_SLOPE                         ( true,  true,  true,  true, false,  true,  true, ConTexMode.FULL_FACE, Outline.CUSTOM),
    FRAMED_FANCY_POWERED_RAIL_SLOPE                 ( true,  true,  true,  true, false,  true,  true, ConTexMode.FULL_FACE, Outline.CUSTOM),
    FRAMED_FANCY_DETECTOR_RAIL_SLOPE                ( true,  true,  true,  true, false,  true,  true, ConTexMode.FULL_FACE, Outline.CUSTOM),
    FRAMED_FANCY_ACTIVATOR_RAIL_SLOPE               ( true,  true,  true,  true, false,  true,  true, ConTexMode.FULL_FACE, Outline.CUSTOM),
    FRAMED_FLOWER_POT                               (false,  true, false,  true, false, false,  true, null,                 Outline.SIMPLE),
    FRAMED_PILLAR                                   ( true, false,  true,  true,  true, false,  true, ConTexMode.DETAILED,  Outline.SIMPLE),
    FRAMED_HALF_PILLAR                              ( true, false,  true,  true,  true, false,  true, ConTexMode.DETAILED,  Outline.SIMPLE),
    FRAMED_PILLAR_SOCKET                            ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_SPLIT_PILLAR_SOCKET                      ( true, false,  true,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_POST                                     ( true, false,  true,  true,  true, false,  true, ConTexMode.DETAILED,  Outline.SIMPLE),
    FRAMED_COLLAPSIBLE_BLOCK                        (false,  true,  true,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.CUSTOM),
    FRAMED_COLLAPSIBLE_CUBE                         (false,  true,  true,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_BOUNCY_CUBE                              ( true, false, false,  true, false, false,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_REDSTONE_BLOCK                           ( true, false, false,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_PRISM                                    ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_ELEVATED_INNER_PRISM                     ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_ELEVATED_INNER_DOUBLE_PRISM              ( true,  true, false,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_SLOPED_PRISM                             ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_ELEVATED_INNER_SLOPED_PRISM              ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_ELEVATED_INNER_DOUBLE_SLOPED_PRISM       ( true,  true, false,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_SLOPE_SLAB                               ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_ELEVATED_SLOPE_SLAB                      ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_COMPOUND_SLOPE_SLAB                      ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_EDGE, Outline.MODEL),
    FRAMED_DOUBLE_SLOPE_SLAB                        ( true,  true,  true,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_INV_DOUBLE_SLOPE_SLAB                    ( true, false,  true,  true,  true,  true,  true, ConTexMode.FULL_EDGE, Outline.MODEL),
    FRAMED_ELEVATED_DOUBLE_SLOPE_SLAB               ( true,  true, false,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_STACKED_SLOPE_SLAB                       ( true, false,  true,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_FLAT_SLOPE_SLAB_CORNER                   ( true, false,  true,  true,  true, false, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_FLAT_INNER_SLOPE_SLAB_CORNER             ( true, false,  true,  true,  true, false, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_FLAT_ELEV_SLOPE_SLAB_CORNER              ( true, false,  true,  true,  true, false, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_FLAT_ELEV_INNER_SLOPE_SLAB_CORNER        ( true, false,  true,  true,  true, false, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_FLAT_DOUBLE_SLOPE_SLAB_CORNER            ( true,  true,  true,  true,  true,  true, false, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_FLAT_INV_DOUBLE_SLOPE_SLAB_CORNER        ( true, false,  true,  true,  true,  true, false, ConTexMode.FULL_EDGE, Outline.MODEL),
    FRAMED_FLAT_ELEV_DOUBLE_SLOPE_SLAB_CORNER       ( true,  true, false,  true,  true,  true, false, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_FLAT_ELEV_INNER_DOUBLE_SLOPE_SLAB_CORNER ( true,  true, false,  true,  true,  true, false, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_FLAT_STACKED_SLOPE_SLAB_CORNER           ( true, false,  true,  true,  true,  true, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_FLAT_STACKED_INNER_SLOPE_SLAB_CORNER     ( true, false,  true,  true,  true,  true, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_SLOPE_PANEL                              ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_EXTENDED_SLOPE_PANEL                     ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_COMPOUND_SLOPE_PANEL                     ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_EDGE, Outline.MODEL),
    FRAMED_DOUBLE_SLOPE_PANEL                       ( true,  true,  true,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_INV_DOUBLE_SLOPE_PANEL                   ( true, false,  true,  true,  true,  true,  true, ConTexMode.FULL_EDGE, Outline.MODEL),
    FRAMED_EXTENDED_DOUBLE_SLOPE_PANEL              ( true,  true, false,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_STACKED_SLOPE_PANEL                      ( true, false,  true,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_FLAT_SLOPE_PANEL_CORNER                  ( true, false,  true,  true,  true, false, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_FLAT_INNER_SLOPE_PANEL_CORNER            ( true, false,  true,  true,  true, false, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_FLAT_EXT_SLOPE_PANEL_CORNER              ( true, false,  true,  true,  true, false, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_FLAT_EXT_INNER_SLOPE_PANEL_CORNER        ( true, false,  true,  true,  true, false, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_FLAT_DOUBLE_SLOPE_PANEL_CORNER           ( true,  true,  true,  true,  true,  true, false, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_FLAT_INV_DOUBLE_SLOPE_PANEL_CORNER       ( true, false,  true,  true,  true,  true, false, ConTexMode.FULL_EDGE, Outline.MODEL),
    FRAMED_FLAT_EXT_DOUBLE_SLOPE_PANEL_CORNER       ( true,  true, false,  true,  true,  true, false, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_FLAT_EXT_INNER_DOUBLE_SLOPE_PANEL_CORNER ( true,  true, false,  true,  true,  true, false, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_FLAT_STACKED_SLOPE_PANEL_CORNER          ( true, false,  true,  true,  true,  true, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_FLAT_STACKED_INNER_SLOPE_PANEL_CORNER    ( true, false,  true,  true,  true,  true, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_SMALL_CORNER_SLOPE_PANEL                 (false, false,  true,  true,  true, false, false, ConTexMode.FULL_EDGE, Outline.MODEL),
    FRAMED_SMALL_CORNER_SLOPE_PANEL_W               (false, false,  true, false,  true, false, false, ConTexMode.FULL_EDGE, Outline.MODEL),
    FRAMED_LARGE_CORNER_SLOPE_PANEL                 ( true, false,  true,  true,  true, false, false, ConTexMode.FULL_EDGE, Outline.MODEL),
    FRAMED_LARGE_CORNER_SLOPE_PANEL_W               ( true, false,  true, false,  true, false, false, ConTexMode.FULL_EDGE, Outline.MODEL),
    FRAMED_SMALL_INNER_CORNER_SLOPE_PANEL           (false, false,  true,  true,  true, false, false, ConTexMode.FULL_EDGE, Outline.MODEL),
    FRAMED_SMALL_INNER_CORNER_SLOPE_PANEL_W         (false, false,  true, false,  true, false, false, ConTexMode.FULL_EDGE, Outline.MODEL),
    FRAMED_LARGE_INNER_CORNER_SLOPE_PANEL           ( true, false,  true,  true,  true, false, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_LARGE_INNER_CORNER_SLOPE_PANEL_W         ( true, false,  true, false,  true, false, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_EXT_CORNER_SLOPE_PANEL                   ( true, false,  true,  true,  true, false, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_EXT_CORNER_SLOPE_PANEL_W                 ( true, false,  true, false,  true, false, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_EXT_INNER_CORNER_SLOPE_PANEL             ( true, false,  true,  true,  true, false, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_EXT_INNER_CORNER_SLOPE_PANEL_W           ( true, false,  true, false,  true, false, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_SMALL_DOUBLE_CORNER_SLOPE_PANEL          ( true,  true,  true,  true,  true,  true, false, ConTexMode.FULL_EDGE, Outline.SIMPLE),
    FRAMED_SMALL_DOUBLE_CORNER_SLOPE_PANEL_W        ( true,  true,  true, false,  true,  true, false, ConTexMode.FULL_EDGE, Outline.SIMPLE),
    FRAMED_LARGE_DOUBLE_CORNER_SLOPE_PANEL          ( true,  true,  true,  true,  true,  true, false, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_LARGE_DOUBLE_CORNER_SLOPE_PANEL_W        ( true,  true,  true, false,  true,  true, false, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_INV_DOUBLE_CORNER_SLOPE_PANEL            ( true, false,  true,  true,  true,  true, false, ConTexMode.FULL_EDGE, Outline.MODEL),
    FRAMED_INV_DOUBLE_CORNER_SLOPE_PANEL_W          ( true, false,  true, false,  true,  true, false, ConTexMode.FULL_EDGE, Outline.MODEL),
    FRAMED_EXT_DOUBLE_CORNER_SLOPE_PANEL            ( true,  true, false,  true,  true,  true, false, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_EXT_DOUBLE_CORNER_SLOPE_PANEL_W          ( true,  true, false, false,  true,  true, false, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_EXT_INNER_DOUBLE_CORNER_SLOPE_PANEL      ( true,  true, false,  true,  true,  true, false, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_EXT_INNER_DOUBLE_CORNER_SLOPE_PANEL_W    ( true,  true, false, false,  true,  true, false, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_STACKED_CORNER_SLOPE_PANEL               ( true, false,  true,  true,  true,  true, false, ConTexMode.FULL_EDGE, Outline.MODEL),
    FRAMED_STACKED_CORNER_SLOPE_PANEL_W             ( true, false,  true, false,  true,  true, false, ConTexMode.FULL_EDGE, Outline.MODEL),
    FRAMED_STACKED_INNER_CORNER_SLOPE_PANEL         ( true, false,  true,  true,  true,  true, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_STACKED_INNER_CORNER_SLOPE_PANEL_W       ( true, false,  true, false,  true,  true, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_SMALL_PRISM_CORNER_SLOPE_PANEL           (false, false,  true,  true,  true, false, false, ConTexMode.DETAILED,  Outline.MODEL),
    FRAMED_SMALL_PRISM_CORNER_SLOPE_PANEL_W         (false, false,  true, false,  true, false, false, ConTexMode.DETAILED,  Outline.MODEL),
    FRAMED_LARGE_PRISM_CORNER_SLOPE_PANEL           ( true, false,  true,  true,  true, false, false, ConTexMode.FULL_EDGE, Outline.MODEL),
    FRAMED_LARGE_PRISM_CORNER_SLOPE_PANEL_W         ( true, false,  true, false,  true, false, false, ConTexMode.FULL_EDGE, Outline.MODEL),
    FRAMED_SMALL_INNER_PRISM_CORNER_SLOPE_PANEL     ( true, false,  true,  true,  true, false, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_SMALL_INNER_PRISM_CORNER_SLOPE_PANEL_W   ( true, false,  true, false,  true, false, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_LARGE_INNER_PRISM_CORNER_SLOPE_PANEL     ( true, false,  true,  true,  true, false, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_LARGE_INNER_PRISM_CORNER_SLOPE_PANEL_W   ( true, false,  true, false,  true, false, false, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_PYRAMID                                  ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_PYRAMID_SLAB                             ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_ELEVATED_PYRAMID_SLAB                    ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_UPPER_PYRAMID_SLAB                       ( true, false,  true, false,  true, false,  true, ConTexMode.DETAILED,  Outline.SIMPLE),
    FRAMED_STACKED_PYRAMID_SLAB                     ( true, false,  true,  true,  true,  true,  true, ConTexMode.FULL_FACE, Outline.MODEL),
    FRAMED_TARGET                                   ( true,  true, false,  true,  true, false, false, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_GATE                                     ( true, false, false,  true, false, false,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_IRON_GATE                                ( true, false, false,  true, false, false,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_ITEM_FRAME                               (false,  true,  true,  true, false, false, false, null,                 Outline.CUSTOM),
    FRAMED_GLOWING_ITEM_FRAME                       (false,  true,  true,  true, false, false, false, null,                 Outline.CUSTOM),
    FRAMED_MINI_CUBE                                (false, false,  true,  true,  true, false, false, null,                 Outline.SIMPLE),
    FRAMED_ONE_WAY_WINDOW                           (false,  true, false,  true, false, false,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_BOOKSHELF                                ( true, false, false,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_CHISELED_BOOKSHELF                       ( true,  true, false,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_CENTERED_SLAB                            ( true, false,  true,  true,  true, false,  true, ConTexMode.DETAILED,  Outline.SIMPLE),
    FRAMED_CENTERED_PANEL                           ( true, false,  true,  true,  true, false,  true, ConTexMode.DETAILED,  Outline.SIMPLE),
    FRAMED_MASONRY_CORNER_SEGMENT                   ( true, false,  true, false,  true, false,  true, ConTexMode.FULL_EDGE, Outline.SIMPLE),
    FRAMED_MASONRY_CORNER                           ( true, false, false,  true,  true,  true,  true, ConTexMode.FULL_EDGE, Outline.SIMPLE),
    FRAMED_CHECKERED_CUBE_SEGMENT                   ( true, false,  true, false,  true, false,  true, ConTexMode.DETAILED,  Outline.SIMPLE),
    FRAMED_CHECKERED_CUBE                           ( true, false, false,  true,  true,  true,  true, ConTexMode.DETAILED,  Outline.SIMPLE),
    FRAMED_CHECKERED_SLAB_SEGMENT                   ( true, false,  true, false,  true, false,  true, ConTexMode.DETAILED,  Outline.SIMPLE),
    FRAMED_CHECKERED_SLAB                           ( true, false,  true,  true,  true,  true,  true, ConTexMode.DETAILED,  Outline.SIMPLE),
    FRAMED_CHECKERED_PANEL_SEGMENT                  ( true, false,  true, false,  true, false,  true, ConTexMode.DETAILED,  Outline.SIMPLE),
    FRAMED_CHECKERED_PANEL                          ( true, false,  true,  true,  true,  true,  true, ConTexMode.DETAILED,  Outline.SIMPLE),
    FRAMED_TUBE                                     ( true, false,  true,  true, false, false,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_CORNER_TUBE                              ( true, false,  true,  true, false, false,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_CHAIN                                    (false, false,  true,  true,  true, false, false, ConTexMode.DETAILED,  Outline.SIMPLE),
    FRAMED_LANTERN                                  (false, false,  true,  true, false, false,  true, null,                 Outline.SIMPLE),
    FRAMED_SOUL_LANTERN                             (false, false,  true,  true, false, false,  true, null,                 Outline.SIMPLE),
    FRAMED_COPPER_LANTERN                           (false, false,  true,  true, false, false,  true, null,                 Outline.SIMPLE),
    FRAMED_HOPPER                                   (false,  true, false,  true, false, false,  true, ConTexMode.FULL_EDGE, Outline.SIMPLE),
    FRAMED_LAYERED_CUBE                             ( true, false,  true,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_LIGHTNING_ROD                            (false, false,  true,  true, false, false,  true, null,                 Outline.SIMPLE),
    FRAMED_PATH                                     ( true, false, false,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_SHELF                                    ( true,  true,  true,  true,  true, false,  true, ConTexMode.FULL_FACE, Outline.SIMPLE),
    FRAMED_BANNER                                   (false,  true, false,  true, false, false, false, null,                 Outline.SIMPLE),
    FRAMED_WALL_BANNER                              (false,  true, false, false, false, false, false, null,                 Outline.SIMPLE),
    ;

    private final Identifier name = Utils.id(toString().toLowerCase(Locale.ROOT));
    private final boolean canOcclude;
    private final boolean specialOutline;
    private final boolean modelBasedOutline;
    private final boolean specialBlockEntity;
    private final boolean waterloggable;
    private final boolean blockItem;
    private final boolean allowIntangible;
    private final boolean doubleBlock;
    private final boolean supportsOverlays;
    private final boolean supportsCT;
    private final ConTexMode minCTMode;

    BlockType(boolean canOcclude, boolean specialBlockEntity, boolean waterloggable, boolean blockItem, boolean allowIntangible, boolean doubleBlock, boolean supportsOverlays, @Nullable ConTexMode minCTMode, Outline outline) {
        this.canOcclude = canOcclude;
        this.specialOutline = outline != Outline.SIMPLE;
        this.modelBasedOutline = outline == Outline.MODEL;
        this.specialBlockEntity = specialBlockEntity;
        this.waterloggable = waterloggable;
        this.blockItem = blockItem;
        this.allowIntangible = allowIntangible;
        this.doubleBlock = doubleBlock;
        this.supportsOverlays = supportsOverlays;
        this.supportsCT = minCTMode != null;
        this.minCTMode = Objects.requireNonNullElse(minCTMode, ConTexMode.NONE);
    }

    @Override
    public boolean canOccludeWithSolidCamo() {
        return canOcclude;
    }

    @Override
    public boolean hasSpecialOutline() {
        return specialOutline;
    }

    public boolean useModelBasedOutline() {
        return modelBasedOutline;
    }

    @Override
    public FullFacePredicate getFullFacePredicate() {
        return FullFacePredicates.PREDICATES.get(this);
    }

    @Override
    public SideSkipPredicate getSideSkipPredicate() {
        return SideSkipPredicates.PREDICATES.get(this);
    }

    @Override
    public ConnectionPredicate getConnectionPredicate() {
        return ConnectionPredicates.PREDICATES.get(this);
    }

    @Override
    public BlockOverlayPredicate getBlockOverlayPredicate() {
        return BlockOverlayPredicates.PREDICATES.get(this);
    }

    @Override
    public NullCullPredicate getNullCullPredicate() {
        return NullCullPredicates.PREDICATES.get(this);
    }

    @Override
    public ShapeGenerator getShapeGenerator() {
        return ShapeGenerators.GENERATORS.get(this);
    }

    @Override
    public boolean hasSpecialBlockEntity() {
        return specialBlockEntity;
    }

    @Override
    public boolean hasBlockItem() {
        return blockItem;
    }

    @Override
    public boolean isWaterloggable() {
        return waterloggable;
    }

    @Override
    public boolean supportsConnectedTextures() {
        return supportsCT;
    }

    @Override
    public ConTexMode getMinimumConTexMode() {
        return minCTMode;
    }

    @Override
    public boolean allowMakingIntangible() {
        return allowIntangible;
    }

    @Override
    public boolean isDoubleBlock() {
        return doubleBlock;
    }

    @Override
    public boolean consumesTwoCamosInCamoApplicationRecipe() {
        return doubleBlock || this == FRAMED_DOOR || this == FRAMED_IRON_DOOR;
    }

    @Override
    public boolean supportsBlockOverlays() {
        return supportsOverlays;
    }

    @Override
    public Identifier getName() {
        return name;
    }

    private enum Outline {
        SIMPLE,
        MODEL,
        CUSTOM,
    }
}
