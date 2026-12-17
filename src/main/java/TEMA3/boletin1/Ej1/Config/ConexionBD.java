package TEMA3.boletin1.Ej1.Config;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConexionBD {
	private static final Properties props = cargarPropiedades();
	
	public static Connection getConnection() throws SQLException {
		
	    return DriverManager.getConnection(props.getProperty("db.url"),
	    props.getProperty("db.user"), props.getProperty("db.password"));
	}
	
	private static Properties cargarPropiedades() {
	    Properties p = new Properties();
	    InputStream in = null;
	    
	    try {
	      in = ConexionBD.class.getClassLoader().getResourceAsStream("db.properties");
	      if (in == null) {
	    	  throw new IllegalStateException("No se encuentra db.properties");
	      }       
	      
	      p.load(in);
	    } catch (IOException e) {
	    	throw new IllegalStateException("Error al leer db.properties", e);
	    	
	    } finally {
	    	if (in != null) {
	    		try { in.close(); 
	    		} catch (IOException e) { /* solo lectura */ 
	    			
	    		}
	    	}    
	    }
	    
	    return p;
	}
}
