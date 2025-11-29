package utility;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Vehicle_Utility {
	
	private Vehicle_Utility() {
		
	}

	
private static SessionFactory sessionFactory;
	
	public static SessionFactory getSessionFactory() {
		if(sessionFactory==null) {
			
			sessionFactory=new Configuration().configure("Vehicle.cfg.xml").buildSessionFactory();
			
		}
		return sessionFactory;
		
		
	}

	public static void shutdown() {
		// TODO Auto-generated method stub
		
	
}
}

