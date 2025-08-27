package be.ggames.massivecoreupdate.command.requirement;

import be.ggames.massivecoreupdate.Lang;
import be.ggames.massivecoreupdate.command.MassiveCommand;
import be.ggames.massivecoreupdate.mixin.MixinTitle;
import be.ggames.massivecoreupdate.util.Txt;
import org.bukkit.command.CommandSender;

public class RequirementTitlesAvailable extends RequirementAbstract
{
	private static final long serialVersionUID = 1L;
	
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static RequirementTitlesAvailable i = new RequirementTitlesAvailable();
	public static RequirementTitlesAvailable get() { return i; }
	
	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //
	
	@Override
	public boolean apply(CommandSender sender, MassiveCommand command)
	{
		return MixinTitle.get().isAvailable();
	}
	
	@Override
	public String createErrorMessage(CommandSender sender, MassiveCommand command)
	{
		return Txt.parse(Lang.COMMAND_TITLES_MUST_BE_AVAILABLE);
	}
	
}
