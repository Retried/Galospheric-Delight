package ru.nub5s.galosphericdelight.jei;

import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.Tags;
import ru.nub5s.galosphericdelight.GalosphericDelight;
import ru.nub5s.galosphericdelight.registry.GDBlockRegistry;

public class AzaleaPetalCategory implements IRecipeCategory<AzaleaPetalCategory.Recipe> {
    public record Recipe() {
    }

    public static final RecipeType<Recipe> TYPE = RecipeType.create(GalosphericDelight.MODID, "azalea_petals", Recipe.class);
    private final IDrawable background;
    private final IDrawable icon;

    public AzaleaPetalCategory(IGuiHelper helper) {
        background = helper.createDrawable(GalosphericDelight.id("textures/gui/azalea_petal_gui.png"), 0, 0, 118, 58);
        icon = helper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(GDBlockRegistry.AZALEA_PETALS.get()));
    }

    @Override
    public RecipeType<Recipe> getRecipeType() {
        return TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("jei.galospheric_delight.azalea_petals");
    }

    @Override
    public IDrawable getBackground() {
        return background;
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, Recipe recipe, IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.INPUT, 20, 20).addIngredients(Ingredient.of(ItemTags.create(GalosphericDelight.id("flowering_azalea"))));
        builder.addSlot(RecipeIngredientRole.CATALYST, 14, 10).addIngredients(Ingredient.of(Tags.Items.SHEARS));
        builder.addSlot(RecipeIngredientRole.OUTPUT, 75, 20).addItemStack(new ItemStack(GDBlockRegistry.AZALEA_PETALS.get()));
    }
}
