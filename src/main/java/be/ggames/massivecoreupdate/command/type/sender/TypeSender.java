package be.ggames.massivecoreupdate.command.type.sender;

import be.ggames.massivecoreupdate.SenderPresence;
import be.ggames.massivecoreupdate.SenderType;
import be.ggames.massivecoreupdate.store.SenderIdSourceMixinAllSenderIds;
import be.ggames.massivecoreupdate.util.IdUtil;
import org.bukkit.command.CommandSender;

public class TypeSender extends TypeSenderIdAbstract<CommandSender>
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static final TypeSender i = new TypeSender();
	public static TypeSender get() { return i; }
	private TypeSender()
	{
		super(CommandSender.class, SenderIdSourceMixinAllSenderIds.get(), SenderPresence.LOCAL, SenderType.ANY);
	}
	
	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //
	
	@Override
	public CommandSender getResultForSenderId(String senderId)
	{
		// Null check is done in IdUtil
		return IdUtil.getSender(senderId);
	}

}
