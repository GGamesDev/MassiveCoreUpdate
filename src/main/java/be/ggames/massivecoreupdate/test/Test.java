package be.ggames.massivecoreupdate.test;

import be.ggames.massivecoreupdate.Engine;
import be.ggames.massivecoreupdate.MassiveCoreMConf;
import be.ggames.massivecoreupdate.collections.MassiveList;
import be.ggames.massivecoreupdate.mixin.MixinMessage;
import be.ggames.massivecoreupdate.util.IdUtil;
import be.ggames.massivecoreupdate.util.Txt;

import java.util.List;


public abstract class Test extends Engine
{
	// -------------------------------------------- //
	// FIELDS
	// -------------------------------------------- //
	
	private final List<Object> issues = new MassiveList<>();
	protected void addIssue(Object issue)
	{
		this.issues.add(issue);
	}
	
	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //
	
	@Override
	public void setActiveInner(boolean active)
	{
		if (!MassiveCoreMConf.get().debugEnabled) return;
		
		this.test();
		
		if (this.issues.isEmpty()) return;
		
		Object message;
		
		message = Txt.parse("<b>Issues Detected by %s in %s", this.getClass().getSimpleName(), this.getActivePlugin().getName());
		message = Txt.titleize(message);
		MixinMessage.get().messageOne(IdUtil.CONSOLE_ID, message);
		
		for (Object issue : issues)
		{
			MixinMessage.get().messageOne(IdUtil.CONSOLE_ID, issue);
		}
		
		try
		{
			Thread.sleep(20000L);
		}
		catch (InterruptedException ignored)
		{
			
		}
	}
	
	
	// -------------------------------------------- //
	// ABSTRACT
	// -------------------------------------------- //
	
	protected abstract void test();
}
