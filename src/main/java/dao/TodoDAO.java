package dao;

import java.sql.*;
import java.util.*;
import model.Todo;
import util.DBConnection;

public class TodoDAO {

    // ADD TODO
    public static void saveTodo(String title) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO todos(title, status) VALUES (?, ?)"
        );
        ps.setString(1, title);
        ps.setString(2, "Pending");
        ps.executeUpdate();
    }

    // FETCH ALL TODOS
    public static List<Todo> getAllTodos() throws Exception {
        List<Todo> list = new ArrayList<>();
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM todos");

        while (rs.next()) {
            Todo t = new Todo();
            t.setId(rs.getInt("id"));
            t.setTitle(rs.getString("title"));
            t.setStatus(rs.getString("status"));
            list.add(t);
        }
        return list;
    }

    // MARK AS DONE
    public static void markAsDone(int id) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "UPDATE todos SET status = ? WHERE id = ?"
        );
        ps.setString(1, "Done");
        ps.setInt(2, id);
        ps.executeUpdate();
    }
}
