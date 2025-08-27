package be.ggames.massivecoreupdate.adapter;

import be.ggames.massivecoreupdate.collections.MassiveSet;
import be.ggames.massivecoreupdate.collections.MassiveSetDef;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;

import java.lang.reflect.Type;
import java.util.Collection;

public class AdapterMassiveSet extends AdapterMassiveX<MassiveSet<?>>
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static final AdapterMassiveSet i = new AdapterMassiveSet();
	public static AdapterMassiveSet get() { return i; }

	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public MassiveSet<?> create(Object parent, boolean def, JsonElement json, Type typeOfT, JsonDeserializationContext context)
	{
		if (def)
		{
			return new MassiveSetDef((Collection)parent);
		}
		else
		{
			return new MassiveSet((Collection)parent);
		}
	}
	
}
