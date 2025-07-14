package com.smsmode.media.embeddable;

import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EmbeddableType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(AddressEmbeddable.class)
@Generated("org.hibernate.processor.HibernateProcessor")
public abstract class AddressEmbeddable_ {

	public static final String COUNTRY = "country";
	public static final String CITY = "city";
	public static final String STREET1 = "street1";
	public static final String POST_CODE = "postCode";
	public static final String STREET2 = "street2";

	
	/**
	 * @see com.smsmode.media.embeddable.AddressEmbeddable#country
	 **/
	public static volatile SingularAttribute<AddressEmbeddable, String> country;
	
	/**
	 * @see com.smsmode.media.embeddable.AddressEmbeddable#city
	 **/
	public static volatile SingularAttribute<AddressEmbeddable, String> city;
	
	/**
	 * @see com.smsmode.media.embeddable.AddressEmbeddable#street1
	 **/
	public static volatile SingularAttribute<AddressEmbeddable, String> street1;
	
	/**
	 * @see com.smsmode.media.embeddable.AddressEmbeddable#postCode
	 **/
	public static volatile SingularAttribute<AddressEmbeddable, String> postCode;
	
	/**
	 * @see com.smsmode.media.embeddable.AddressEmbeddable#street2
	 **/
	public static volatile SingularAttribute<AddressEmbeddable, String> street2;
	
	/**
	 * @see com.smsmode.media.embeddable.AddressEmbeddable
	 **/
	public static volatile EmbeddableType<AddressEmbeddable> class_;

}

