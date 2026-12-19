/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pallol.novela.util;

import org.hibernate.cfg.AnnotationConfiguration;
import org.hibernate.SessionFactory;

/**
 * Hibernate Utility class with a convenient method to get Session Factory
 * object.
 *
 * @author casa pallol
 */
public class HibernateUtil {

    private static final SessionFactory sessionFactory;
    
    static {
        try {
            AnnotationConfiguration config = new AnnotationConfiguration();
            config.configure();
            config.setProperty("hibernate.connection.url", ConfiguracionLocal.requerida("NOVELA_DB_URL"));
            config.setProperty("hibernate.connection.username", ConfiguracionLocal.requerida("NOVELA_DB_USER"));
            config.setProperty("hibernate.connection.password", ConfiguracionLocal.requerida("NOVELA_DB_PASSWORD"));
            sessionFactory = config.buildSessionFactory();
        } catch (Throwable ex) {
            throw new ExceptionInInitializerError(ex);
        }
    }
    
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}
