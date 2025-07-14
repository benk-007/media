package com.smsmode.media.model.base;

import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.MappedSuperclassType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;
import java.time.LocalDateTime;

@StaticMetamodel(AbstractBaseModel.class)
@Generated("org.hibernate.processor.HibernateProcessor")
public abstract class AbstractBaseModel_ {

	public static final String CREATED_AT = "createdAt";
	public static final String CREATED_BY = "createdBy";
	public static final String MODIFIED_AT = "modifiedAt";
	public static final String MODIFIED_BY = "modifiedBy";
	public static final String ID = "id";

	
	/**
	 * @see com.smsmode.media.model.base.AbstractBaseModel#createdAt
	 **/
	public static volatile SingularAttribute<AbstractBaseModel, LocalDateTime> createdAt;
	
	/**
	 * @see com.smsmode.media.model.base.AbstractBaseModel#createdBy
	 **/
	public static volatile SingularAttribute<AbstractBaseModel, String> createdBy;
	
	/**
	 * @see com.smsmode.media.model.base.AbstractBaseModel#modifiedAt
	 **/
	public static volatile SingularAttribute<AbstractBaseModel, LocalDateTime> modifiedAt;
	
	/**
	 * @see com.smsmode.media.model.base.AbstractBaseModel#modifiedBy
	 **/
	public static volatile SingularAttribute<AbstractBaseModel, String> modifiedBy;
	
	/**
	 * @see com.smsmode.media.model.base.AbstractBaseModel#id
	 **/
	public static volatile SingularAttribute<AbstractBaseModel, String> id;
	
	/**
	 * @see com.smsmode.media.model.base.AbstractBaseModel
	 **/
	public static volatile MappedSuperclassType<AbstractBaseModel> class_;

}

