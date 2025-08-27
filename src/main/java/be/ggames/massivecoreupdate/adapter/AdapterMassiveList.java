package be.ggames.massivecoreupdate.adapter;

import be.ggames.massivecoreupdate.collections.MassiveList;
import be.ggames.massivecoreupdate.collections.MassiveListDef;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;

import java.lang.reflect.Type;
import java.util.Collection;

public class AdapterMassiveList extends AdapterMassiveX<MassiveList<?>>
{
	// -------------------------------------------- //
	// INSTANCE & CONSTRUCT
	// -------------------------------------------- //
	
	private static final AdapterMassiveList i = new AdapterMassiveList();
	public static AdapterMassiveList get() { return i; }

	// -------------------------------------------- //
	// OVERRIDE
	// -------------------------------------------- //
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public MassiveList<?> create(Object parent, boolean def, JsonElement json, Type typeOfT, JsonDeserializationContext context)
	{
		if (def)
		{
			return new MassiveListDef((Collection)parent);
		}
		else
		{
			return new MassiveList((Collection)parent);
		}
	}
	
}
