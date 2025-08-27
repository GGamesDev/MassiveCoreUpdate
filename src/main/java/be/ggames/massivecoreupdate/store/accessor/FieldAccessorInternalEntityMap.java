package be.ggames.massivecoreupdate.store.accessor;

import be.ggames.massivecoreupdate.store.EntityInternalMap;

import java.lang.reflect.Field;

public class FieldAccessorInternalEntityMap extends FieldAccessorSimple
{
	// -------------------------------------------- //
	// CONSTRUCT
	// -------------------------------------------- //
	
	public FieldAccessorInternalEntityMap(Field field)
	{
		super(field);
	}
	
	// -------------------------------------------- //
	// CORE
	// -------------------------------------------- //
	
	@SuppressWarnings("unchecked")
	public void set(Object entity, Object val)
	{
		EntityInternalMap entityMap = (EntityInternalMap) this.get(entity);
		EntityInternalMap that = (EntityInternalMap) val;
		
		entityMap.load(that);
	}

}
