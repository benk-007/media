package com.smsmode.media.embeddable;

import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EmbeddableType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(ContactEmbeddable.class)
@Generated("org.hibernate.processor.HibernateProcessor")
public abstract class ContactEmbeddable_ {

	public static final String MOBILE = "mobile";
	public static final String EMAIL = "email";

	
	/**
	 * @see com.smsmode.media.embeddable.ContactEmbeddable#mobile
	 **/
	public static volatile SingularAttribute<ContactEmbeddable, String> mobile;
	
	/**
	 * @see com.smsmode.media.embeddable.ContactEmbeddable
	 **/
	public static volatile EmbeddableType<ContactEmbeddable> class_;
	
	/**
	 * @see com.smsmode.media.embeddable.ContactEmbeddable#email
	 **/
	public static volatile SingularAttribute<ContactEmbeddable, String> email;

}

