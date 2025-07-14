package com.smsmode.media.model;

import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(DocumentModel.class)
@Generated("org.hibernate.processor.HibernateProcessor")
public abstract class DocumentModel_ extends com.smsmode.media.model.base.AbstractBaseModel_ {

	public static final String FILE_NAME = "fileName";
	public static final String IDENTITY_DOCUMENT = "identityDocument";

	
	/**
	 * @see com.smsmode.media.model.DocumentModel#fileName
	 **/
	public static volatile SingularAttribute<DocumentModel, String> fileName;
	
	/**
	 * @see com.smsmode.media.model.DocumentModel#identityDocument
	 **/
	public static volatile SingularAttribute<DocumentModel, IdentityDocumentModel> identityDocument;
	
	/**
	 * @see com.smsmode.media.model.DocumentModel
	 **/
	public static volatile EntityType<DocumentModel> class_;

}

