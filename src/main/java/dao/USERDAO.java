package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import user.model.User;

public class USERDAO {
	private String jdbcURL = "jdbc:mysql://localhost:3306/employee_db2?useSSL=false&allowPublicKeyRetrieval=true";

	private String jdbcUsername = "root";
	private String jdbcPassword = "@ayan_2004";

	private static final String INSERT_USER = "insert into emp (name,email) values (?,?);";
	private static final String DELETE_USER = "delete from emp where id =? ;";
	private static final String UPDATE_USER = "update emp set name=?,email=? where id =?;";
	private static final String DISPLAY_USER = "select *from emp;";
	private static final String GETBY_ID_USER = "select *from user where id =?;";

	protected Connection getConnection() {
		Connection connection = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
		} catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		return connection;
	}

	public void insertUser(User user) throws SQLException {
		Connection connection = getConnection();
		try (PreparedStatement preparedStatement = connection.prepareStatement(INSERT_USER)) {
			preparedStatement.setString(1, user.getName());
			preparedStatement.setString(2, user.getEmail());
			preparedStatement.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public boolean updateUser(User user) throws SQLException {
		boolean rowupdated = false;
		Connection connection = getConnection();
		try (PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_USER)) {
			preparedStatement.setString(1, user.getName());
			preparedStatement.setString(2, user.getEmail());
			preparedStatement.setInt(3, user.getId());
			rowupdated = preparedStatement.executeUpdate() > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rowupdated;
	}

	
	public User getByIdUser(int id) throws SQLException {
		User user = null;
		Connection connection = getConnection();
		try (PreparedStatement preparedStatement = connection.prepareStatement(GETBY_ID_USER)) {
			preparedStatement.setInt(1, id);
			ResultSet rs = preparedStatement.executeQuery();
			while (rs.next()) {
				String name = rs.getString("name");
				String email = rs.getString("email");
				user = new User(name, email);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return user;
	}

	public List<User> getUser() throws SQLException {
		List<User> user = new ArrayList<>();
		Connection connection = getConnection();
		try (PreparedStatement preparedStatement = connection.prepareStatement(DISPLAY_USER)) {
			ResultSet rs = preparedStatement.executeQuery();
			while (rs.next()) {
				int id = rs.getInt("id");
				String name = rs.getString("name");
				String email = rs.getString("email");
				user.add(new User(id, name, email));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return user;
	}
	public boolean deleteUser(int id) throws SQLException {
		boolean rowupdated =false;
		Connection connection = getConnection();
		try (PreparedStatement preparedStatement = connection.prepareStatement(DELETE_USER)) {
			preparedStatement.setInt(1, id);
			preparedStatement.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rowupdated;
	}

}
