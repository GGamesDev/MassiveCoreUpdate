package be.ggames.massivecoreupdate.cmd;

import be.ggames.massivecoreupdate.MassiveException;
import be.ggames.massivecoreupdate.Multiverse;
import be.ggames.massivecoreupdate.MultiverseColl;
import be.ggames.massivecoreupdate.command.Parameter;
import be.ggames.massivecoreupdate.pager.Pager;
import be.ggames.massivecoreupdate.pager.Stringifier;
import be.ggames.massivecoreupdate.util.Txt;

public class CmdMassiveCoreUsysMultiverseList extends MassiveCoreCommand
{
	// -------------------------------------------- //
	// CONSTRUCT
	// -------------------------------------------- //
	
	public CmdMassiveCoreUsysMultiverseList()
	{
		// Parameters
		this.addParameter(Parameter.getPage());
	}
	
	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //
	
	@Override
	public void perform() throws MassiveException
	{
		// Args
		int page = this.readArg();
		
		// Pager Create
		Pager<Multiverse> pager = new Pager<>(this, "Multiverse List", page, MultiverseColl.get().getAll(), new Stringifier<Multiverse>()
		{
			@Override
			public String toString(Multiverse multiverse, int index)
			{
				return Txt.parse("<h>" + multiverse.getId() + " <i>has " + Txt.implodeCommaAndDot(multiverse.getUniverses(), "<aqua>%s", "<i>, ", " <i>and ", "<i>."));
			}
		}); 
		
		// Pager Message
		pager.message();
	}
	
}
