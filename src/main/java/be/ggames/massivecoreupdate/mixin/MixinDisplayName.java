package be.ggames.massivecoreupdate.mixin;

import be.ggames.massivecoreupdate.mson.Mson;
import be.ggames.massivecoreupdate.util.IdUtil;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

public class MixinDisplayName extends Mixin
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static MixinDisplayName d = new MixinDisplayName();
	private static MixinDisplayName i = d;
	public static MixinDisplayName get() { return i; }
	
	// -------------------------------------------- //
	// METHODS
	// -------------------------------------------- //
	
	public final static ChatColor DEFAULT_COLOR = ChatColor.WHITE;
	
	public Mson getDisplayNameMson(Object senderObject, Object watcherObject)
	{
		String displayName = this.getDisplayName(senderObject, watcherObject);
		if (displayName == null) return null;
		return Mson.fromParsedMessage(displayName);
	}
	
	public String getDisplayName(Object senderObject, Object watcherObject)
	{
		String senderId = IdUtil.getId(senderObject);
		if (senderId == null) return null;
		
		// Ret
		String ret = null;
		
		// Bukkit
		if (ret == null)
		{
			Player player = IdUtil.getPlayer(senderObject);
			if (player != null)
			{
				ret = player.getDisplayName(); 
			}
		}
		
		// Fixed Name
		if (ret == null)
		{
			ret = IdUtil.getName(senderObject);
		}
		
		// Id Fallback
		if (ret == null)
		{
			ret = senderId;
		}
		
		// Ensure Colored
		if (ChatColor.stripColor(ret).equals(ret))
		{
			ret = DEFAULT_COLOR.toString() + ret;
		}
		
		return ret;
	}

}
