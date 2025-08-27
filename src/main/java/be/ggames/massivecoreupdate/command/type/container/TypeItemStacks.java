package be.ggames.massivecoreupdate.command.type.container;

import be.ggames.massivecoreupdate.command.editor.CommandEditAbstract;
import be.ggames.massivecoreupdate.command.editor.CommandEditItemStacks;
import be.ggames.massivecoreupdate.command.editor.EditSettings;
import be.ggames.massivecoreupdate.command.editor.Property;
import be.ggames.massivecoreupdate.command.type.TypeItemStack;
import org.bukkit.inventory.ItemStack;

import java.util.List;

public class TypeItemStacks extends TypeList<ItemStack>
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static TypeItemStacks i = new TypeItemStacks();
	public static TypeItemStacks get() { return i; }
	public TypeItemStacks()
	{
		super(TypeItemStack.get());
	}

	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //
	
	@Override
	public <O> CommandEditAbstract<O, List<ItemStack>> createEditCommand(EditSettings<O> settings, Property<O, List<ItemStack>> property)
	{
		return new CommandEditItemStacks<>(settings, property);
	}
	
}
