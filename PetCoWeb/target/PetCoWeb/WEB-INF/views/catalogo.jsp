<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.*"%>
<%@page import="com.petco.model.Producto"%>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title>Catálogo | Pet&Co</title>
  <style>
    body { font-family: Arial, sans-serif; background: #f9f9f9; color: #333; padding: 20px; }
    h1 { color: #4CAF50; }
    .producto { border: 1px solid #ccc; background: #fff; padding: 15px; margin-bottom: 15px; border-radius: 8px; }
    .producto b { font-size: 1.2em; }
    form { margin-bottom: 20px; }
    input, select, button { padding: 8px; margin-right: 10px; border-radius: 4px; border: 1px solid #ccc; }
    button { background-color: #4CAF50; color: white; border: none; cursor: pointer; }
    button:hover { background-color: #45a049; }
  </style>
</head>
<body>
  <h1>Catálogo de Productos</h1>

  <form method="get" action="${pageContext.request.contextPath}/catalogo">
    <input type="text" name="q" placeholder="Buscar..." value="${param.q != null ? param.q : ''}" />
    <select name="cat">
      <option value="all" ${param.cat == null || param.cat == 'all' ? 'selected' : ''}>Todo</option>
      <option value="alimento" ${param.cat == 'alimento' ? 'selected' : ''}>Alimento</option>
      <option value="juguete" ${param.cat == 'juguete' ? 'selected' : ''}>Juguete</option>
      <option value="higiene" ${param.cat == 'higiene' ? 'selected' : ''}>Higiene</option>
      <option value="accesorio" ${param.cat == 'accesorio' ? 'selected' : ''}>Accesorio</option>
    </select>
    <button type="submit">Buscar</button>
  </form>

  <p><a href="${pageContext.request.contextPath}/carrito">Ver carrito</a></p>

  <%
    List<Producto> productos = (List<Producto>) request.getAttribute("productos");
    if (productos == null || productos.isEmpty()) {
  %>
    <p>No hay productos disponibles.</p>
  <%
    } else {
      for (Producto p : productos) {
  %>
    <div class="producto">
      <b><%= p.getNombre() %></b><br/>
      Categoría: <%= p.getCategoria() %> | Mascota: <%= p.getMascota() %><br/>
      Precio: $<%= String.format(Locale.US, "%.2f", p.getPrecio()) %> | Stock: <%= p.getStock() %><br/>

      <form method="post" action="${pageContext.request.contextPath}/carrito" style="margin-top: 10px;">
        <input type="hidden" name="action" value="add"/>
        <input type="hidden" name="id" value="<%= p.getId() %>"/>
        <button type="submit">Añadir al carrito</button>
      </form>
    </div>
  <%
      }
    }
  %>
</body>
</html>