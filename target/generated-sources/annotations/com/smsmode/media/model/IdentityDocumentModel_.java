package com.smsmode.media.model;

import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;
import java.time.LocalDate;

@StaticMetamodel(IdentityDocumentModel.class)
@Generated("org.hibernate.processor.HibernateProcessor")
public abstract class IdentityDocumentModel_ extends com.smsmode.media.model.base.AbstractBaseModel_ {

	public static final String FILE_NAME = "fileName";
	public static final String GUEST = "guest";
	public static final String TYPE = "type";
	public static final String VALUE = "value";
	public static final String EXPIRATION_DATE = "expirationDate";

	
	/**
	 * @see com.smsmode.media.model.IdentityDocumentModel#fileName
	 **/
	public static volatile SingularAttribute<IdentityDocumentModel, String> fileName;
	
	/**
	 * @see com.smsmode.media.model.IdentityDocumentModel#guest
	 **/
	public static volatile SingularAttribute<IdentityDocumentModel, GuestModel> guest;
	
	/**
	 * @see com.smsmode.media.model.IdentityDocumentModel#type
	 **/
	public static volatile SingularAttribute<IdentityDocumentModel, IdentityDocumentTypeEnum> type;
	
	/**
	 * @see com.smsmode.media.model.IdentityDocumentModel
	 **/
	public static volatile EntityType<IdentityDocumentModel> class_;
	
	/**
	 * @see com.smsmode.media.model.IdentityDocumentModel#value
	 **/
	public static volatile SingularAttribute<IdentityDocumentModel, String> value;
	
	/**
	 * @see com.smsmode.media.model.IdentityDocumentModel#expirationDate
	 **/
	public static volatile SingularAttribute<IdentityDocumentModel, LocalDate> expirationDate;

}

