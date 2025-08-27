package be.ggames.massivecoreupdate.command.editor;

import be.ggames.massivecoreupdate.MassiveException;
import be.ggames.massivecoreupdate.command.requirement.RequirementEditorPropertyCreated;

public class CommandEditDelete<O, V> extends CommandEditAbstract<O, V>
{	
	// -------------------------------------------- //
	// CONSTRUCT
	// -------------------------------------------- //
	
	public CommandEditDelete(EditSettings<O> settings, Property<O, V> property)
	{
		// Super	
		super(settings, property, true);
		
		// Aliases
		String alias = this.createCommandAlias();
		this.setAliases(alias);
		
		// Desc
		this.setDesc(alias + " " + this.getPropertyName());
		
		// Requirements
		this.addRequirements(RequirementEditorPropertyCreated.get(true));
	}
	
	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //
	
	@Override
	public void perform() throws MassiveException
	{
		this.attemptSet(null);
	}
	
}
