
package com.luminar.util;

import org.hibernate.cfg.Configuration;

import java.util.Properties;

import org.hibernate.service.ServiceRegistry;

import org.hibernate.*;

import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

import org.hibernate.cfg.Environment;

import com.luminar.entity.Student;

public class HibernateUtil {

    private static SessionFactory sessionFactory;

    private static Properties hibernateSettings;

    private static Properties getProperties() {

        Properties settings = new Properties();

        try {

            // hibernate settings equvalent to hibernate.cfg.xml properties Datatabase
            // Connection Settings

            settings.put(Environment.DRIVER, "com.mysql.cj.jdbc.Driver");

            settings.put(Environment.URL, "jdbc:mysql://localhost:3307/luminar_hibernate");

            settings.put(Environment.USER, "root");

            settings.put(Environment.PASS, "root");

            settings.put(Environment.DIALECT, "org.hibernate.dialect.MySQL8Dialect");

            settings.put(Environment.SHOW_SQL, "true");

            // settings.put(Environment.HBM2DDL_AUTO, "create-drop");

            settings.put(Environment.HBM2DDL_AUTO, "update");

        } catch (Exception ex) {

            ex.printStackTrace();

        }

        return settings;
    }

    public static SessionFactory getsesFactory() {

        ServiceRegistry serviceRegistry = null;

        Configuration configuration = new Configuration();

        hibernateSettings = getProperties();

        if (sessionFactory == null) {

            try {

                //method 1

                // configuration.setProperties(hibernateSettings);
                // configuration.addAnnotatedClass(Student.class);
                // configuration.buildSessionFactory();

                //method 2

                // configuration.setProperties(hibernateSettings)
                //     .addAnnotatedClass(Student.class)
                //     .buildSessionFactory();

                //method 3

                configuration.setProperties(hibernateSettings)
                             .addAnnotatedClass(Student.class);

                serviceRegistry = new StandardServiceRegistryBuilder()
                        .applySettings(configuration.getProperties())
                        .build();

                sessionFactory = configuration.buildSessionFactory(serviceRegistry);

            } catch (Exception e) {

                e.printStackTrace();

                if (serviceRegistry != null) {
                    StandardServiceRegistryBuilder.destroy(serviceRegistry);
                }
            }
        }

        return sessionFactory;
    }
}
