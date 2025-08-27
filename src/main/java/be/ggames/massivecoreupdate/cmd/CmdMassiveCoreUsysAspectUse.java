package be.ggames.massivecoreupdate.cmd;

import be.ggames.massivecoreupdate.Aspect;
import be.ggames.massivecoreupdate.MassiveException;
import be.ggames.massivecoreupdate.Multiverse;
import be.ggames.massivecoreupdate.command.type.store.TypeAspect;
import be.ggames.massivecoreupdate.command.type.store.TypeMultiverse;

public class CmdMassiveCoreUsysAspectUse extends MassiveCoreCommand
{
	// -------------------------------------------- //
	// CONSTRUCT
	// -------------------------------------------- //
	
	public CmdMassiveCoreUsysAspectUse()
	{
		// Parameters
		this.addParameter(TypeAspect.get(), "aspect").setDesc("the aspect to modify");
		this.addParameter(TypeMultiverse.get(), "multiverse").setDesc("the multiverse which the aspect should use");
	}
	
	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //
	
	@Override
	public void perform() throws MassiveException
	{
		Aspect aspect = this.readArg();
		Multiverse multiverse = this.readArg();
		
		aspect.setMultiverse(multiverse);
		
		msg("<g>The aspect <h>%s<g> now use multiverse <h>%s<g>.", aspect.getId(), multiverse.getId());
	}
	
}
