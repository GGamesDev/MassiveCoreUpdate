package be.ggames.massivecoreupdate.command;

import be.ggames.massivecoreupdate.MassiveException;
import be.ggames.massivecoreupdate.command.type.Type;
import be.ggames.massivecoreupdate.command.type.sender.TypeSenderId;
import be.ggames.massivecoreupdate.event.EventMassiveCoreCommandSet;
import be.ggames.massivecoreupdate.mixin.MixinEvent;
import be.ggames.massivecoreupdate.util.IdUtil;
import be.ggames.massivecoreupdate.util.PermissionUtil;

import java.io.Serializable;
import java.util.List;

public abstract class MassiveCommandSetSharding<T extends Serializable> extends MassiveCommand
{
	// -------------------------------------------- //
	// FIELD
	// -------------------------------------------- //

	private final Type<T> type;
	public Type<T> getType() { return this.type; }

	private String permSetOther;
	public String getPermSetOther() { return permSetOther; }
	public void setPermSetOther(String permSetOther) { this.permSetOther = permSetOther; }
	public boolean hasPermSetOther() { return this.getPermSetOther() != null; }
	
	private PlayerValue<T> playerValue;
	public PlayerValue<T> getPlayerValue() { return playerValue; }
	public void setPlayerValue(PlayerValue<T> playerValue) { this.playerValue = playerValue; }
	
	// -------------------------------------------- //
	// CONSTRUCT
	// -------------------------------------------- //

	public MassiveCommandSetSharding(Type<T> type)
	{
		this(type, TypeSenderId.get());
	}

	public MassiveCommandSetSharding(Type<T> type, Type<String> typeSenderId)
	{
		this.type = type;

		// Parameters
		this.addParameter(type);
		this.addParameter(typeSenderId, "player", "you");
	}
	
	// -------------------------------------------- //
	// NAME
	// -------------------------------------------- //
	
	public String getName()
	{
		List<String> aliases = this.getAliases();
		return aliases.get(aliases.size() - 1);
	}

	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //
	
	@Override
	public void perform() throws MassiveException
	{
		// Args
		T after = this.readArg();

		String senderId = IdUtil.getId(sender);
		String targetId = this.readArg(senderId);
		boolean other = !targetId.equals(senderId);

		// Check other
		if (other && this.hasPermSetOther())
		{
			if (!PermissionUtil.hasPermission(sender, this.getPermSetOther(), true)) return;
		}
		
		EventMassiveCoreCommandSet event = new EventMassiveCoreCommandSet<T>(senderId, targetId, after, this.getPlayerValue(), this.getName());
		MixinEvent.get().distribute(event, true);
	}

}
