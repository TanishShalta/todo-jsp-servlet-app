package controller;

import dao.TodoDAO;
import model.Todo;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/todo")
public class TodoController extends HttpServlet {

    // ADD TODO
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        try {
            String title = req.getParameter("title");
            TodoDAO.saveTodo(title);
            res.sendRedirect("todo");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // LIST + MARK DONE
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        try {
            String action = req.getParameter("action");

            if ("done".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                TodoDAO.markAsDone(id);
                res.sendRedirect("todo");
                return;
            }

            List<Todo> todos = TodoDAO.getAllTodos();
            req.setAttribute("todos", todos);
            req.getRequestDispatcher("jsp/listTodo.jsp")
               .forward(req, res);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
