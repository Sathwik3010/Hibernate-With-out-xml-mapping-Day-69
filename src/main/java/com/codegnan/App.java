package com.codegnan;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

import com.codegnan.entity.Police;


public class App 
{
    public static void main( String[] args ){
    	StandardServiceRegistry registry= null;
    	SessionFactory sessionFactory=null;
    	
    	try {
    		//1. create StandardServiceRegistry
    		registry=new StandardServiceRegistryBuilder()
    				.configure("hibernate.cfg.xml")
    				.build();
    		//2. create metadata
    		Metadata metadata=new MetadataSources(registry)
    				 .getMetadataBuilder()
    				 .build();
    		//3. create Sessionfactory
    		sessionFactory=metadata.getSessionFactoryBuilder()
    				.build();
    		//4. try with resources for session(auto-close)
    		try(Session session=sessionFactory.openSession()){
//    			Transaction tx=null;
//    			try {
//    				//5. begin transaction
//    				tx=session.beginTransaction();
//    				// create and persist police
//    				Police p1=new Police(444,"Raghav","raghav@gmail.com",98800.0);
    			// session.save(p1); to insert
				// session.update(p1); to update
//    				session.delete(p1);
//    			
//
//    				//7. commit transaction
//    				tx.commit();
//    				System.out.println("Record succesfully inserted");
//    				System.out.println(p1);
//    			
//
//    			}catch(Exception ex) {
//    				if(tx!=null) {
//    					tx.rollback();
//    					ex.printStackTrace();
//    				}
//    			}
    			
    			// single record retrieval
//    			Police plc = session.get(Police.class, 111);
//    			if(plc!=null) {
//    				System.out.println("Police record found");
//    				System.out.println(plc);
//    			} else {
//    				System.out.println("Police record not found");
//    			}
    			
    			
    			// multiple record retrieval
    			List<Police> police = 
    					session.createQuery("from Police",Police.class).list();
    			if(police.isEmpty()) {
    				System.out.println("Police records not found in database");
    			} else {
    				System.out.println("Police Records");
    				for(Police p :police) {
    					System.out.println(p);
    				}
    			}
    			
    		}
    	} catch(Exception e) {
    		System.out.println("Hibernate SetUp failed");
    		e.printStackTrace();
    	} finally {
    		if(sessionFactory!=null) {
    			sessionFactory.close();
    		}if(registry!=null) {
    			StandardServiceRegistryBuilder.destroy(registry);
    		}
    	}
    }
}
