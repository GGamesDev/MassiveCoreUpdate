package be.ggames.massivecoreupdate.command.type.sender;

import be.ggames.massivecoreupdate.SenderPresence;
import be.ggames.massivecoreupdate.SenderType;
import be.ggames.massivecoreupdate.store.SenderIdSource;
import be.ggames.massivecoreupdate.store.SenderIdSourceMixinAllSenderIds;
import be.ggames.massivecoreupdate.util.IdUtil;

public class TypeSenderName extends TypeSenderIdAbstract<String>
{
	// -------------------------------------------- //
	// CONSTRUCT
	// -------------------------------------------- //
	
	private TypeSenderName(SenderIdSource source, SenderPresence presence, SenderType type)
	{
		super(String.class, source, presence, type);
	}
	
	private TypeSenderName(SenderIdSource source, SenderPresence presence)
	{
		super(String.class, source, presence);
	}
	
	private TypeSenderName(SenderIdSource source, SenderType type)
	{
		super(String.class, source, type);
	}
	
	private TypeSenderName(SenderIdSource source)
	{
		super(String.class, source);
	}
	
	// -------------------------------------------- //
	// INSTANCE
	// -------------------------------------------- //
	
	private static final TypeSenderName i = new TypeSenderName(SenderIdSourceMixinAllSenderIds.get());
	public static TypeSenderName get() { return i; }
	
	// -------------------------------------------- //
	// GET
	// -------------------------------------------- //
	
	public static TypeSenderName get(SenderIdSource source, SenderPresence presence, SenderType type) { return new TypeSenderName(source, presence, type); }
	public static TypeSenderName get(SenderIdSource source, SenderPresence presence) { return new TypeSenderName(source, presence); }
	public static TypeSenderName get(SenderIdSource source, SenderType type) { return new TypeSenderName(source, type); }
	public static TypeSenderName get(SenderIdSource source) { return new TypeSenderName(source); }
	
	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //
	
	@Override
	public String getResultForSenderId(String senderId)
	{
		return IdUtil.getName(senderId);
	}

}
