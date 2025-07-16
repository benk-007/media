package com.smsmode.media.model;

import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(MediaModel.class)
@Generated("org.hibernate.processor.HibernateProcessor")
public abstract class MediaModel_ extends com.smsmode.media.model.base.AbstractBaseModel_ {

	public static final String FILE_NAME = "fileName";
	public static final String EXTENSION = "extension";
	public static final String SIZE = "size";
	public static final String FILE_PATH = "filePath";
	public static final String TYPE = "type";

	
	/**
	 * @see com.smsmode.media.model.MediaModel#fileName
	 **/
	public static volatile SingularAttribute<MediaModel, String> fileName;
	
	/**
	 * @see com.smsmode.media.model.MediaModel#extension
	 **/
	public static volatile SingularAttribute<MediaModel, String> extension;
	
	/**
	 * @see com.smsmode.media.model.MediaModel#size
	 **/
	public static volatile SingularAttribute<MediaModel, Long> size;
	
	/**
	 * @see com.smsmode.media.model.MediaModel#filePath
	 **/
	public static volatile SingularAttribute<MediaModel, String> filePath;
	
	/**
	 * @see com.smsmode.media.model.MediaModel#type
	 **/
	public static volatile SingularAttribute<MediaModel, String> type;
	
	/**
	 * @see com.smsmode.media.model.MediaModel
	 **/
	public static volatile EntityType<MediaModel> class_;

}

