package be.ggames.massivecoreupdate.command.type.sender;

import be.ggames.massivecoreupdate.SenderPresence;
import be.ggames.massivecoreupdate.SenderType;
import be.ggames.massivecoreupdate.store.SenderColl;
import be.ggames.massivecoreupdate.store.SenderEntity;

public class TypeSenderEntity<T extends SenderEntity<T>> extends TypeSenderIdAbstract<T>
{
	// -------------------------------------------- //
	// FIELDS
	// -------------------------------------------- //
	
	protected final SenderColl<T> coll;
	public SenderColl<T> getColl() { return this.coll; }
	
	// -------------------------------------------- //
	// CONSTRUCT
	// -------------------------------------------- //
	
	private TypeSenderEntity(SenderColl<T> coll, SenderPresence presence, SenderType type)
	{
		super(SenderEntity.class, coll, presence, type);
		this.coll = coll;
	}
	
	private TypeSenderEntity(SenderColl<T> coll, SenderPresence presence)
	{
		super(SenderEntity.class, coll, presence);
		this.coll = coll;
	}
	
	private TypeSenderEntity(SenderColl<T> coll, SenderType type)
	{
		super(SenderEntity.class, coll, type);
		this.coll = coll;
	}
	
	private TypeSenderEntity(SenderColl<T> coll)
	{
		super(SenderEntity.class, coll);
		this.coll = coll;
	}
	
	// -------------------------------------------- //
	// GET
	// -------------------------------------------- //
	
	public static <T extends SenderEntity<T>> TypeSenderEntity<T> get(SenderColl<T> coll, SenderPresence presence, SenderType type) { return new TypeSenderEntity<>(coll, presence, type); }
	public static <T extends SenderEntity<T>> TypeSenderEntity<T> get(SenderColl<T> coll, SenderPresence presence) { return new TypeSenderEntity<>(coll, presence); }
	public static <T extends SenderEntity<T>> TypeSenderEntity<T> get(SenderColl<T> coll, SenderType type) { return new TypeSenderEntity<>(coll, type); }
	public static <T extends SenderEntity<T>> TypeSenderEntity<T> get(SenderColl<T> coll) { return new TypeSenderEntity<>(coll); }
	
	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //
	
	@Override
	public T getResultForSenderId(String senderId)
	{
		// Null check is done in SenderColl & IdUtil :)
		return this.coll.get(senderId);
	}

}
