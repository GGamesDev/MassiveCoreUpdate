package be.ggames.massivecoreupdate.command.type.sender;

import be.ggames.massivecoreupdate.SenderPresence;
import be.ggames.massivecoreupdate.SenderType;
import be.ggames.massivecoreupdate.store.SenderIdSourceMixinAllSenderIds;
import be.ggames.massivecoreupdate.util.IdUtil;
import org.bukkit.entity.Player;

public class TypePlayer extends TypeSenderIdAbstract<Player>
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static final TypePlayer i = new TypePlayer();
	public static TypePlayer get() { return i; }
	private TypePlayer()
	{
		super(Player.class, SenderIdSourceMixinAllSenderIds.get(), SenderPresence.LOCAL, SenderType.PLAYER);
	}
	
	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //
	
	@Override
	public Player getResultForSenderId(String senderId)
	{
		// Null check is done in IdUtil
		return IdUtil.getPlayer(senderId);
	}

}
