package com.smsmode.media.model;

import com.smsmode.media.embeddable.AddressEmbeddable;
import com.smsmode.media.embeddable.ContactEmbeddable;
import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;
import java.time.LocalDate;

@StaticMetamodel(GuestModel.class)
@Generated("org.hibernate.processor.HibernateProcessor")
public abstract class GuestModel_ extends com.smsmode.media.model.base.AbstractBaseModel_ {

	public static final String FIRST_NAME = "firstName";
	public static final String LAST_NAME = "lastName";
	public static final String ADDRESS = "address";
	public static final String CONTACT = "contact";
	public static final String BIRTH_DATE = "birthDate";

	
	/**
	 * @see com.smsmode.media.model.GuestModel#firstName
	 **/
	public static volatile SingularAttribute<GuestModel, String> firstName;
	
	/**
	 * @see com.smsmode.media.model.GuestModel#lastName
	 **/
	public static volatile SingularAttribute<GuestModel, String> lastName;
	
	/**
	 * @see com.smsmode.media.model.GuestModel#address
	 **/
	public static volatile SingularAttribute<GuestModel, AddressEmbeddable> address;
	
	/**
	 * @see com.smsmode.media.model.GuestModel#contact
	 **/
	public static volatile SingularAttribute<GuestModel, ContactEmbeddable> contact;
	
	/**
	 * @see com.smsmode.media.model.GuestModel
	 **/
	public static volatile EntityType<GuestModel> class_;
	
	/**
	 * @see com.smsmode.media.model.GuestModel#birthDate
	 **/
	public static volatile SingularAttribute<GuestModel, LocalDate> birthDate;

}

