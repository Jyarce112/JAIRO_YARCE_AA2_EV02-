package com.petco.web;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.petco.dao.ProductoDAO;
import com.petco.model.ItemCarrito;
import com.petco.model.Producto;

import java.io.IOException;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;

@WebServlet(name="CarritoServlet", urlPatterns={"/carrito"})
public class CarritoServlet extends HttpServlet {
    private final ProductoDAO dao = new ProductoDAO();

    @SuppressWarnings("unchecked")
    private Map<Integer, ItemCarrito> getCart(HttpSession session) {
        Object obj = session.getAttribute("CART");
        if (obj == null) {
            Map<Integer, ItemCarrito> cart = new LinkedHashMap<>();
            session.setAttribute("CART", cart);
            return cart;
        }
        return (Map<Integer, ItemCarrito>) obj;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(true);
        Map<Integer, ItemCarrito> cart = getCart(session);

        req.setAttribute("items", cart.values());
        req.getRequestDispatcher("/WEB-INF/views/carrito.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        HttpSession session = req.getSession(true);
        Map<Integer, ItemCarrito> cart = getCart(session);

        if ("clear".equalsIgnoreCase(action)) {
            cart.clear();
            resp.sendRedirect(req.getContextPath() + "/carrito");
            return;
        }

        int id;
        try {
            id = Integer.parseInt(req.getParameter("id"));
        } catch (Exception e) {
            resp.sendRedirect(req.getContextPath() + "/carrito");
            return;
        }

        try {
            if ("add".equalsIgnoreCase(action)) {
                Producto p = dao.buscarPorId(id);
                if (p != null) {
                    ItemCarrito it = cart.get(id);
                    if (it == null) {
                        cart.put(id, new ItemCarrito(p, 1));
                    } else {
                        it.setCantidad(it.getCantidad() + 1);
                    }
                }
            } else if ("remove".equalsIgnoreCase(action)) {
                ItemCarrito it = cart.get(id);
                if (it != null) {
                    int c = it.getCantidad() - 1;
                    if (c <= 0) cart.remove(id);
                    else it.setCantidad(c);
                }
            }
        } catch (SQLException e) {
            throw new ServletException("Error actualizando carrito", e);
        }

        resp.sendRedirect(req.getContextPath() + "/carrito");
    }
}