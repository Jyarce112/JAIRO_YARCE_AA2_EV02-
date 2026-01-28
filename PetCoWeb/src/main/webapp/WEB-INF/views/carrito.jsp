<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.*"%>
<%@page import="com.petco.model.ItemCarrito"%>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title>Carrito | Pet&Co</title>
  <style>
    body { font-family: Arial, sans-serif; background: #f9f9f9; color: #333; padding: 20px; }
    h1 { color: #4CAF50; }
    .item { border: 1px solid #ccc; background: #fff; padding: 15px; margin-bottom: 15px; border-radius: 8px; }
    .item b { font-size: 1.1em; }
    form { display: inline; }
    input, button { padding: 6px 10px; margin-right: 5px; border-radius: 4px; border: 1px solid #ccc; }
    button { background-color: #4CAF50; color: white; border: none; cursor: pointer; }
    button:hover { background-color: #45a049; }
    .error { color: red; font-weight: bold; margin-bottom: 15px; }
  </style>
</head>
<body>
  <h1>Carrito de Compras</h1>
  <p><a href="${pageContext.request.contextPath}/catalogo">Volver al catálogo</a></p>

  <%
    Collection<ItemCarrito> items = (Collection<ItemCarrito>) request.getAttribute("items");
    if (items == null) items = List.of();

    double total = 0;
    for (ItemCarrito it : items) total += it.getSubtotal();

    String error = (String) request.getAttribute("error");
    if (error != null) {
  %>
    <div class="error"><%= error %></div>
  <%
    }
  %>

  <%
    if (items.isEmpty()) {
  %>
    <p>Tu carrito está vacío.</p>
  <%
    } else {
      for (ItemCarrito it : items) {
  %>
    <div class="item">
      <b><%= it.getProducto().getNombre() %></b><br/>
      Cantidad: <%= it.getCantidad() %><br/>
      Subtotal: $<%= String.format(Locale.US, "%.2f", it.getSubtotal()) %>

      <div style="margin-top: 10px;">
        <form method="post" action="${pageContext.request.contextPath}/carrito" style="display:inline;">
          <input type="hidden" name="action" value="remove"/>
          <input type="hidden" name="id" value="<%= it.getProducto().getId() %>"/>
          <button type="submit">-</button>
        </form>
        <form method="post" action="${pageContext.request.contextPath}/carrito" style="display:inline;">
          <input type="hidden" name="action" value="add"/>
          <input type="hidden" name="id" value="<%= it.getProducto().getId() %>"/>
          <button type="submit">+</button>
        </form>
      </div>
    </div>
  <%
      }
    }
  %>

  <h3>Total: $<%= String.format(Locale.US, "%.2f", total) %></h3>

  <form method="post" action="${pageContext.request.contextPath}/carrito" style="margin-bottom: 20px;">
    <input type="hidden" name="action" value="clear"/>
    <button type="submit">Vaciar carrito</button>
  </form>

  <hr/>

  <h2>Checkout</h2>
  <form method="post" action="${pageContext.request.contextPath}/checkout">
    <input name="nombre" placeholder="Nombre completo" required/><br/><br/>
    <input name="email" type="email" placeholder="Correo electrónico" required/><br/><br/>
    <input name="direccion" placeholder="Dirección de envío" required/><br/><br/>
    <button type="submit">Confirmar compra</button>
  </form>
</body>
</html>