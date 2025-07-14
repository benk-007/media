package com.smsmode.media.model;

import com.smsmode.media.enumeration.ServiceTypeEnum;
import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(ResourceRefModel.class)
@Generated("org.hibernate.processor.HibernateProcessor")
public abstract class ResourceRefModel_ extends com.smsmode.media.model.base.AbstractBaseModel_ {

	public static final String SERVICE_TYPE = "serviceType";
	public static final String RESOURCE_ID = "resourceId";

	
	/**
	 * @see com.smsmode.media.model.ResourceRefModel#serviceType
	 **/
	public static volatile SingularAttribute<ResourceRefModel, ServiceTypeEnum> serviceType;
	
	/**
	 * @see com.smsmode.media.model.ResourceRefModel#resourceId
	 **/
	public static volatile SingularAttribute<ResourceRefModel, String> resourceId;
	
	/**
	 * @see com.smsmode.media.model.ResourceRefModel
	 **/
	public static volatile EntityType<ResourceRefModel> class_;

}

