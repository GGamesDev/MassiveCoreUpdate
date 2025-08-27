package be.ggames.massivecoreupdate.cmd;

import be.ggames.massivecoreupdate.MassiveException;
import be.ggames.massivecoreupdate.SoundEffect;
import be.ggames.massivecoreupdate.command.requirement.RequirementIsPlayer;
import be.ggames.massivecoreupdate.command.type.combined.TypeSoundEffect;
import be.ggames.massivecoreupdate.command.type.container.TypeList;

import java.util.List;

public class CmdMassiveCoreHearsound extends MassiveCoreCommand
{
	// -------------------------------------------- //
	// CONSTRUCT
	// -------------------------------------------- //
	
	public CmdMassiveCoreHearsound()
	{
		// Aliases
		this.addAliases("hearsounds");
		
		// Parameters
		this.addParameter(TypeList.get(TypeSoundEffect.get()), "sound(s)", true).setDesc("the sounds to hear");
		
		// Requirements
		this.addRequirements(RequirementIsPlayer.get());
	}
	
	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //

	@Override
	public void perform() throws MassiveException
	{
		// Args
		List<SoundEffect> soundEffects = this.readArg();
		
		// Apply
		SoundEffect.runAll(soundEffects, me);
	}
	
}
