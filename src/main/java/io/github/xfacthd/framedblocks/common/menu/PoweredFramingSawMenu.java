package io.github.xfacthd.framedblocks.common.menu;

import com.google.common.base.Preconditions;
import io.github.xfacthd.framedblocks.common.FBContent;
import io.github.xfacthd.framedblocks.common.blockentity.special.PoweredFramingSawBlockEntity;
import io.github.xfacthd.framedblocks.common.capability.item.RecipeInputItemResourceHandler;
import io.github.xfacthd.framedblocks.common.crafting.saw.FramingSawRecipe;
import io.github.xfacthd.framedblocks.common.crafting.saw.FramingSawRecipeCache;
import io.github.xfacthd.framedblocks.common.crafting.saw.FramingSawRecipeMatchResult;
import io.github.xfacthd.framedblocks.common.util.FramedUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.transfer.IndexModifier;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ResourceHandlerSlot;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Objects;

public class PoweredFramingSawMenu extends AbstractContainerMenu implements IFramingSawMenu {
    private final PoweredFramingSawBlockEntity blockEntity;
    private final RecipeInputItemResourceHandler itemHandler;
    private final DataSlot progressSlot;
    private final DataSlot recipeIdxSlot;
    private final DataSlot recipeStatusSlot;
    private final DataSlot energySlot;
    private final DataSlot capacitySlot;
    private final DataSlot durationSlot;
    private final FramingSawRecipeCache cache;
    @Nullable
    private RecipeHolder<FramingSawRecipe> lastRecipe = null;

    public PoweredFramingSawMenu(int windowId, Inventory inv, FriendlyByteBuf buf) {
        this(windowId, inv, inv.player.level(), buf.readBlockPos());
    }

    public PoweredFramingSawMenu(int windowId, Inventory inv, Level level, BlockPos pos) {
        super(FBContent.MENU_TYPE_POWERED_FRAMING_SAW.value(), windowId);

        BlockEntity be = level.getBlockEntity(pos);
        Preconditions.checkState(be instanceof PoweredFramingSawBlockEntity);
        this.blockEntity = (PoweredFramingSawBlockEntity) be;

        this.cache = FramingSawRecipeCache.get(level.isClientSide());
        this.progressSlot = addDataSlot(DataSlot.standalone());
        this.recipeIdxSlot = addDataSlot(!level.isClientSide() ? DataSlot.standalone() : new RecipeIndexDataSlot());
        this.recipeStatusSlot = addDataSlot(DataSlot.standalone());
        this.energySlot = addDataSlot(DataSlot.standalone());
        this.capacitySlot = addDataSlot(DataSlot.standalone());
        this.durationSlot = addDataSlot(DataSlot.standalone());

        this.itemHandler = makeItemHandler(blockEntity.getItemHandler(), level);
        for (int i = 0; i <= FramingSawMenu.SLOT_RESULT; i++) {
            int x = switch (i) {
                case FramingSawMenu.SLOT_INPUT -> 34;
                case FramingSawMenu.SLOT_RESULT -> 148;
                default -> 38 + i * 18;
            };
            IndexModifier<ItemResource> indexModifier = this.itemHandler::set;
            if (i >= FramingSawMenu.SLOT_ADDITIVE_FIRST && i < FramingSawMenu.SLOT_RESULT) {
                addSlot(new AdditiveSlot(itemHandler, indexModifier, i, x, 46));
            } else {
                Slot.Section section = switch (i) {
                    case FramingSawMenu.SLOT_INPUT -> Slot.Section.INPUT;
                    case FramingSawMenu.SLOT_RESULT -> Slot.Section.RESULT;
                    default -> throw new IllegalArgumentException("Invalid slot index: " + i);
                };
                addSlot(new ResourceHandlerSlot(itemHandler, indexModifier, i, x, 46, section));
            }
        }
        FramedUtils.addPlayerInvSlots(this::addSlot, inv, 8, 100);

        recipeIdxSlot.set(-1);
        if (!level.isClientSide()) {
            capacitySlot.set(blockEntity.getEnergyCapacity());
            durationSlot.set(blockEntity.getCraftingDuration());
        }
    }

    private static RecipeInputItemResourceHandler makeItemHandler(RecipeInputItemResourceHandler handler, Level level) {
        if (level.isClientSide()) {
            handler = new RecipeInputItemResourceHandler(handler.size());
        }
        return handler;
    }

    @Override
    public void broadcastChanges() {
        progressSlot.set(blockEntity.getProgress());
        RecipeHolder<FramingSawRecipe> recipe = blockEntity.getSelectedRecipe();
        if (!Objects.equals(lastRecipe, recipe)) {
            recipeIdxSlot.set(recipe == null ? -1 : cache.getRecipeIndex(recipe.value()));
            handleRecipeChange(recipe);
        }
        FramingSawRecipeMatchResult matchResult = blockEntity.getMatchResult();
        recipeStatusSlot.set(matchResult == null ? -1 : matchResult.ordinal());
        energySlot.set(blockEntity.getEnergy());

        super.broadcastChanges();
    }

    private void handleRecipeChange(@Nullable RecipeHolder<FramingSawRecipe> recipe) {
        lastRecipe = recipe;
        int additiveCount = recipe != null ? recipe.value().getAdditives().size() : FramingSawRecipe.MAX_ADDITIVE_COUNT;
        for (int i = 0; i < FramingSawRecipe.MAX_ADDITIVE_COUNT; i++) {
            AdditiveSlot slot = (AdditiveSlot) getSlot(FramingSawMenu.SLOT_ADDITIVE_FIRST + i);
            slot.active = i < additiveCount;
        }
    }

    @Override
    public boolean clickMenuButton(Player player, int id) {
        if (id == -1) {
            blockEntity.selectRecipe(null);
            return true;
        }

        List<RecipeHolder<FramingSawRecipe>> recipes = cache.getRecipes();
        if (id >= 0 && id < recipes.size()) {
            blockEntity.selectRecipe(recipes.get(id));
            return true;
        }
        return super.clickMenuButton(player, id);
    }

    public @Nullable RecipeHolder<FramingSawRecipe> getSelectedRecipe() {
        return lastRecipe;
    }

    public int getProgress() {
        return progressSlot.get();
    }

    public @Nullable FramingSawRecipeMatchResult getMatchResult() {
        int result = recipeStatusSlot.get();
        return result == -1 ? null : FramingSawRecipeMatchResult.valueOf(result);
    }

    public int getEnergy() {
        return energySlot.get();
    }

    public int getEnergyCapacity() {
        return capacitySlot.get();
    }

    public int getCraftingDuration() {
        return durationSlot.get();
    }

    @Override
    public ItemStack getInputStack() {
        return getSlot(FramingSawMenu.SLOT_INPUT).getItem();
    }

    @Override
    public RecipeInput getRecipeInput() {
        return itemHandler;
    }

    @Override
    public ItemStack getAdditiveStack(int slot) {
        return getSlot(FramingSawMenu.SLOT_ADDITIVE_FIRST + slot).getItem();
    }

    @Override
    public boolean isValidRecipeIndex(int idx) {
        return idx >= 0 && idx < cache.getRecipes().size();
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack remainder = ItemStack.EMPTY;
        Slot slot = slots.get(index);
        if (slot.hasItem()) {
            ItemStack stack = slot.getItem();
            remainder = stack.copy();

            if (index == FramingSawMenu.SLOT_RESULT) {
                stack.getItem().onCraftedBy(stack, player);
                if (!moveItemStackTo(stack, FramingSawMenu.SLOT_INV_FIRST, slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
                slot.onQuickCraft(stack, remainder);
            } else if (index < FramingSawMenu.SLOT_INV_FIRST) {
                if (!moveItemStackTo(stack, FramingSawMenu.SLOT_INV_FIRST, slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else if (cache.getMaterialValue(stack.getItem()) > 0) {
                if (!moveItemStackTo(stack, FramingSawMenu.SLOT_INPUT, FramingSawMenu.SLOT_INPUT + 1, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (!moveItemStackTo(stack, FramingSawMenu.SLOT_ADDITIVE_FIRST, FramingSawMenu.SLOT_ADDITIVE_FIRST + FramingSawRecipe.MAX_ADDITIVE_COUNT, false)) {
                return ItemStack.EMPTY;
            }

            if (stack.isEmpty()) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }

            if (stack.getCount() == remainder.getCount()) {
                return ItemStack.EMPTY;
            }

            slot.onTake(player, stack);
        }
        return remainder;
    }

    @Override
    public boolean stillValid(Player player) {
        return blockEntity.isUsableByPlayer(player);
    }

    private static final class AdditiveSlot extends ResourceHandlerSlot {
        private boolean active = true;

        public AdditiveSlot(ResourceHandler<ItemResource> handler, IndexModifier<ItemResource> indexModifier, int idx, int x, int y) {
            super(handler, indexModifier, idx, x, y, Section.SECOND_INPUT);
        }

        @Override
        public boolean isActive() {
            return active || hasItem();
        }

        @Override
        public boolean isHighlightable() {
            return active || hasItem();
        }

        @Override
        public boolean mayPlace(ItemStack stack) {
            return active && super.mayPlace(stack);
        }
    }

    private final class RecipeIndexDataSlot extends DataSlot {
        private int index = -1;

        @Override
        public int get() {
            return index;
        }

        @Override
        public void set(int value) {
            index = value;
            handleRecipeChange(value == -1 ? null : cache.getRecipes().get(value));
        }
    }
}
