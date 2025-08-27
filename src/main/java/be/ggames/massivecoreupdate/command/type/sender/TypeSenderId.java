package be.ggames.massivecoreupdate.command.type.sender;

import be.ggames.massivecoreupdate.SenderPresence;
import be.ggames.massivecoreupdate.SenderType;
import be.ggames.massivecoreupdate.store.SenderIdSource;
import be.ggames.massivecoreupdate.store.SenderIdSourceMixinAllSenderIds;

public class TypeSenderId extends TypeSenderIdAbstract<String>
{
	// -------------------------------------------- //
	// CONSTRUCT
	// -------------------------------------------- //
	
	private TypeSenderId(SenderIdSource source, SenderPresence presence, SenderType type)
	{
		super(String.class, source, presence, type);
	}
	
	private TypeSenderId(SenderIdSource source, SenderPresence presence)
	{
		super(String.class, source, presence);
	}
	
	private TypeSenderId(SenderIdSource source, SenderType type)
	{
		super(String.class, source, type);
	}
	
	private TypeSenderId(SenderIdSource source)
	{
		super(String.class, source);
	}
	
	// -------------------------------------------- //
	// INSTANCE
	// -------------------------------------------- //
	
	private static final TypeSenderId i = new TypeSenderId(SenderIdSourceMixinAllSenderIds.get());
	public static TypeSenderId get() { return i; }
	
	// -------------------------------------------- //
	// GET
	// -------------------------------------------- //
	
	public static TypeSenderId get(SenderIdSource source, SenderPresence presence, SenderType type) { return new TypeSenderId(source, presence, type); }
	public static TypeSenderId get(SenderIdSource source, SenderPresence presence) { return new TypeSenderId(source, presence); }
	public static TypeSenderId get(SenderIdSource source, SenderType type) { return new TypeSenderId(source, type); }
	public static TypeSenderId get(SenderIdSource source) { return new TypeSenderId(source); }
	
	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //
	
	@Override
	public String getResultForSenderId(String senderId)
	{
		return senderId;
	}

}
