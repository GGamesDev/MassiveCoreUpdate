package be.ggames.massivecoreupdate.cmd;

import be.ggames.massivecoreupdate.MassiveException;
import be.ggames.massivecoreupdate.command.type.container.TypeSet;
import be.ggames.massivecoreupdate.command.type.store.TypeColl;
import be.ggames.massivecoreupdate.store.Coll;
import be.ggames.massivecoreupdate.store.cleanable.Cleanable;
import be.ggames.massivecoreupdate.store.cleanable.CleaningUtil;
import be.ggames.massivecoreupdate.util.IdUtil;
import be.ggames.massivecoreupdate.util.MUtil;
import org.bukkit.command.CommandSender;

import java.util.Set;

public class CmdMassiveCoreStoreClean extends MassiveCoreCommand
{
	// -------------------------------------------- //
	// CONSTRUCT
	// -------------------------------------------- //
	
	public CmdMassiveCoreStoreClean()
	{
		// Parameters
		this.addParameter(TypeSet.get(TypeColl.get()), "coll", true).setDesc("the coll to clean");
	}
	
	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //
	
	@Override
	public void perform() throws MassiveException
	{
		Set<Coll<? extends Cleanable>> colls = this.readArg();
		
		Set<CommandSender> receivers = MUtil.set(sender, IdUtil.getConsole());
		
		for (Coll<? extends Cleanable> coll : colls)
		{
			CleaningUtil.considerClean(coll, receivers);
		}
	}
	
}
