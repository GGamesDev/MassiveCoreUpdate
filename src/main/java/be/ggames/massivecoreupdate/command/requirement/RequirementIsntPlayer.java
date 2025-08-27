package be.ggames.massivecoreupdate.command.requirement;

import be.ggames.massivecoreupdate.Lang;
import be.ggames.massivecoreupdate.command.MassiveCommand;
import be.ggames.massivecoreupdate.util.Txt;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class RequirementIsntPlayer extends RequirementAbstract
{
	private static final long serialVersionUID = 1L;
	
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static RequirementIsntPlayer i = new RequirementIsntPlayer();
	public static RequirementIsntPlayer get() { return i; }
	
	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //
	
	@Override
	public boolean apply(CommandSender sender, MassiveCommand command)
	{
		return ! (sender instanceof Player);
	}
	
	@Override
	public String createErrorMessage(CommandSender sender, MassiveCommand command)
	{
		return Txt.parse(Lang.COMMAND_SENDER_MUSNT_BE_PLAYER);
	}
	
}
