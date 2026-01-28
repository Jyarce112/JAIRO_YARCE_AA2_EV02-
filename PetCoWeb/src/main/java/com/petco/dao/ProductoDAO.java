package com.petco.dao;

import com.petco.model.Producto;
import java.sql.*;
import java.util.*;

public class ProductoDAO {

    public List<Producto> listar(String q, String categoria) throws SQLException {
        List<Producto> out = new ArrayList<>();

        StringBuilder sql = new StringBuilder(
            "SELECT id, nombre, categoria, mascota, precio, stock " +
            "FROM producto WHERE 1=1 "
        );

        List<Object> params = new ArrayList<>();

        if (q != null && !q.trim().isEmpty()) {
            sql.append("AND (LOWER(nombre) LIKE ? OR LOWER(categoria) LIKE ? OR LOWER(mascota) LIKE ?) ");
            String like = "%" + q.trim().toLowerCase() + "%";
            params.add(like); params.add(like); params.add(like);
        }

        if (categoria != null && !categoria.trim().isEmpty() && !"all".equalsIgnoreCase(categoria)) {
            sql.append("AND categoria = ? ");
            params.add(categoria.trim().toLowerCase());
        }

        sql.append("ORDER BY id DESC");

        try (Connection cn = DB.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql.toString())) {

            for (int i=0; i<params.size(); i++) {
                ps.setObject(i+1, params.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Producto p = new Producto(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("categoria"),
                        rs.getString("mascota"),
                        rs.getDouble("precio"),
                        rs.getInt("stock")
                    );
                    out.add(p);
                }
            }
        }

        return out;
    }

    public Producto buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nombre, categoria, mascota, precio, stock FROM producto WHERE id=?";
        try (Connection cn = DB.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Producto(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("categoria"),
                        rs.getString("mascota"),
                        rs.getDouble("precio"),
                        rs.getInt("stock")
                    );
                }
            }
        }
        return null;
    }
}