package be.ggames.massivecoreupdate.cmd;

import be.ggames.massivecoreupdate.Aspect;
import be.ggames.massivecoreupdate.AspectColl;
import be.ggames.massivecoreupdate.MassiveException;
import be.ggames.massivecoreupdate.command.Parameter;
import be.ggames.massivecoreupdate.pager.Pager;
import be.ggames.massivecoreupdate.pager.Stringifier;
import be.ggames.massivecoreupdate.util.Txt;

public class CmdMassiveCoreUsysAspectList extends MassiveCoreCommand
{
	// -------------------------------------------- //
	// CONSTRUCT
	// -------------------------------------------- //
	
	public CmdMassiveCoreUsysAspectList()
	{
		// Parameters
		this.addParameter(Parameter.getPage()).setDesc("the page in the aspect list");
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
		Pager<Aspect> pager = new Pager<>(this, "Aspect List", page, AspectColl.get().getAllRegistered(), new Stringifier<Aspect>()
		{
			@Override
			public String toString(Aspect aspect, int index)
			{
				return Txt.parse("<h>" + aspect.getId() + " <white>--> <h>" + aspect.getMultiverse().getId());
			}
		}); 
		
		// Pager Message
		pager.message();
	}
	
}
