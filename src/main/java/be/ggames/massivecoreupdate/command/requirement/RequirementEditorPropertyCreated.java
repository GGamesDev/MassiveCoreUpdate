package be.ggames.massivecoreupdate.command.requirement;

import be.ggames.massivecoreupdate.command.MassiveCommand;
import be.ggames.massivecoreupdate.command.editor.CommandEditAbstract;
import be.ggames.massivecoreupdate.command.editor.Property;
import be.ggames.massivecoreupdate.util.Txt;
import org.bukkit.command.CommandSender;

public class RequirementEditorPropertyCreated extends RequirementAbstract
{
	private static final long serialVersionUID = 1L;
	
	// -------------------------------------------- //
	// FIELDS
	// -------------------------------------------- //
	
	protected final boolean createdTarget;
	public boolean isCreatedTarget() { return this.createdTarget; }
	
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	public static RequirementEditorPropertyCreated get(boolean createdTarget) { return new RequirementEditorPropertyCreated(createdTarget); }
	public RequirementEditorPropertyCreated(boolean createdTarget)
	{
		this.createdTarget = createdTarget;
	}
	
	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //
	
	@Override
	public boolean apply(CommandSender sender, MassiveCommand command)
	{
		return this.applyInner(sender, command);
	}
	
	public <O, V> boolean applyInner(CommandSender sender, MassiveCommand command)
	{
		if ( ! (command instanceof CommandEditAbstract)) return false;
		
		@SuppressWarnings("unchecked")
		CommandEditAbstract<O, V> commandEditor = (CommandEditAbstract<O, V>)command;
		
		Property<O, V> property = commandEditor.getProperty();
		if (property == null) return false;
		
		O used = commandEditor.getObject(sender);
		if (used == null) return false;
		
		boolean created = (property.getRaw(used) != null);
		
		return created == this.isCreatedTarget();
	}
	
	@Override
	public String createErrorMessage(CommandSender sender, MassiveCommand command)
	{
		if ( ! (command instanceof CommandEditAbstract)) return Txt.parse("<b>This is not an editor!");
		CommandEditAbstract<?, ?> commandEditor = (CommandEditAbstract<?, ?>)command;
		
		Property<?, ?> property = commandEditor.getProperty();
		return Txt.parse("<b>You must " + (this.isCreatedTarget() ? "create" : "delete") + " " + (property != null ? property.getName() : "the property")  + " before you " + getDesc(command) + ".");
	}
	
}
