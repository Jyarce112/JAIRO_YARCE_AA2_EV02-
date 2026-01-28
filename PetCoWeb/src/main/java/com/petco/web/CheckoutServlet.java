package com.petco.web;

import com.petco.model.ItemCarrito;
import java.io.IOException;
import java.util.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name="CheckoutServlet", urlPatterns={"/checkout"})
public class CheckoutServlet extends HttpServlet {

    @SuppressWarnings("unchecked")
    private Collection<ItemCarrito> getItems(HttpSession session) {
        Object obj = session.getAttribute("CART");
        if (obj == null) return List.of();
        Map<Integer, ItemCarrito> cart = (Map<Integer, ItemCarrito>) obj;
        return cart.values();
    }

    private double total(Collection<ItemCarrito> items) {
        double t = 0;
        for (ItemCarrito it : items) t += it.getSubtotal();
        return t;
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(true);
        Collection<ItemCarrito> items = getItems(session);

        // Validaciones mínimas
        String nombre = req.getParameter("nombre");
        String email  = req.getParameter("email");
        String dir    = req.getParameter("direccion");

        if (items.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/carrito");
            return;
        }
        if (nombre == null || nombre.trim().length() < 3 ||
            email == null  || !email.contains("@") ||
            dir == null    || dir.trim().length() < 6) {
            req.setAttribute("error", "Completa tus datos correctamente.");
            req.setAttribute("items", items);
            req.setAttribute("total", total(items));
            req.getRequestDispatcher("/WEB-INF/views/carrito.jsp").forward(req, resp);
            return;
        }

        // Aquí normalmente: insertar pedido + detalle en BD, disminuir stock, etc.
        // Por ahora: "confirmar" y limpiar carrito
        session.removeAttribute("CART");

        req.setAttribute("nombre", nombre);
        req.getRequestDispatcher("/WEB-INF/views/checkout_ok.jsp").forward(req, resp);
    }
}