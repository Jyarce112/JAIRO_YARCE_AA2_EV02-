package com.petco.web;

import com.petco.dao.ProductoDAO;
import com.petco.model.Producto;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name="CatalogoServlet", urlPatterns={"/catalogo"})
public class CatalogoServlet extends HttpServlet {
    private final ProductoDAO dao = new ProductoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String q = req.getParameter("q");
        String cat = req.getParameter("cat");

        try {
            List<Producto> productos = dao.listar(q, cat);
            req.setAttribute("productos", productos);
            req.setAttribute("q", q);
            req.setAttribute("cat", cat);
            req.getRequestDispatcher("/WEB-INF/views/catalogo.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException("Error consultando catálogo", e);
        }
    }
}