package be.ggames.massivecoreupdate.command.requirement;

import be.ggames.massivecoreupdate.command.MassiveCommand;
import be.ggames.massivecoreupdate.predicate.Predicate;
import org.bukkit.command.CommandSender;

public interface Requirement extends Predicate<CommandSender>
{
	boolean apply(CommandSender sender, MassiveCommand command);
	
	// This just composes the error message and does NOT test the requirement at all.
	
	String createErrorMessage(CommandSender sender);
	String createErrorMessage(CommandSender sender, MassiveCommand command);
}
