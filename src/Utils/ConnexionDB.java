package Utils;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class ConnexionDB {
	private static String URL="jdbc:mysql://localhost:3306/mabase3";
	private static String USER="root";
	private static String PASSWORD="";
	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(URL,USER,PASSWORD);
	}
}
