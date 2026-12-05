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

	private static final String INSERT_USER = "INSERT INTO emp (name, email) VALUES (?, ?);";
	private static final String DELETE_USER = "DELETE FROM emp WHERE id = ?;";
	private static final String UPDATE_USER = "UPDATE emp SET name = ?, email = ? WHERE id = ?;";
	private static final String DISPLAY_USER = "SELECT id, name, email FROM emp ORDER BY id;";
	private static final String GETBY_ID_USER = "SELECT id, name, email FROM emp WHERE id = ?;";

	protected Connection getConnection() throws SQLException {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			throw new SQLException("MySQL JDBC Driver not found.", e);
		}
		return DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
	}

	public void insertUser(User user) throws SQLException {
		try (Connection connection = getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(INSERT_USER)) {
			preparedStatement.setString(1, user.getName());
			preparedStatement.setString(2, user.getEmail());
			preparedStatement.executeUpdate();
		}
	}

	public boolean updateUser(User user) throws SQLException {
		try (Connection connection = getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_USER)) {
			preparedStatement.setString(1, user.getName());
			preparedStatement.setString(2, user.getEmail());
			preparedStatement.setInt(3, user.getId());
			return preparedStatement.executeUpdate() > 0;
		}
	}

	public User getByIdUser(int id) throws SQLException {
		User user = null;
		try (Connection connection = getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(GETBY_ID_USER)) {
			preparedStatement.setInt(1, id);
			try (ResultSet rs = preparedStatement.executeQuery()) {
				if (rs.next()) {
					int userId = rs.getInt("id");
					String name = rs.getString("name");
					String email = rs.getString("email");
					user = new User(userId, name, email);
				}
			}
		}
		return user;
	}

	public List<User> getUser() throws SQLException {
		List<User> users = new ArrayList<>();
		try (Connection connection = getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(DISPLAY_USER);
				ResultSet rs = preparedStatement.executeQuery()) {
			while (rs.next()) {
				int id = rs.getInt("id");
				String name = rs.getString("name");
				String email = rs.getString("email");
				users.add(new User(id, name, email));
			}
		}
		return users;
	}

	public boolean deleteUser(int id) throws SQLException {
		try (Connection connection = getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(DELETE_USER)) {
			preparedStatement.setInt(1, id);
			return preparedStatement.executeUpdate() > 0;
		}
	}

}
