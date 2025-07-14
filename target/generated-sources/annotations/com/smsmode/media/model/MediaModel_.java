package com.smsmode.media.model;

import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(MediaModel.class)
@Generated("org.hibernate.processor.HibernateProcessor")
public abstract class MediaModel_ extends com.smsmode.media.model.base.AbstractBaseModel_ {

	public static final String RESOURCE_REF = "resourceRef";
	public static final String FILE_NAME = "fileName";
	public static final String FILE_SIZE = "fileSize";
	public static final String CONTENT_TYPE = "contentType";

	
	/**
	 * @see com.smsmode.media.model.MediaModel#resourceRef
	 **/
	public static volatile SingularAttribute<MediaModel, ResourceRefModel> resourceRef;
	
	/**
	 * @see com.smsmode.media.model.MediaModel#fileName
	 **/
	public static volatile SingularAttribute<MediaModel, String> fileName;
	
	/**
	 * @see com.smsmode.media.model.MediaModel#fileSize
	 **/
	public static volatile SingularAttribute<MediaModel, Long> fileSize;
	
	/**
	 * @see com.smsmode.media.model.MediaModel
	 **/
	public static volatile EntityType<MediaModel> class_;
	
	/**
	 * @see com.smsmode.media.model.MediaModel#contentType
	 **/
	public static volatile SingularAttribute<MediaModel, String> contentType;

}

