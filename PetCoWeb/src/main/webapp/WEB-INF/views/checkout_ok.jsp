<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8" />
  <title>Pedido confirmado | Pet&Co</title>
  <style>
    body {
      font-family: Arial, sans-serif;
      background: #f9f9f9;
      color: #333;
      padding: 20px;
      text-align: center;
    }
    h1 {
      color: #4CAF50;
      margin-bottom: 20px;
    }
    a {
      color: #4CAF50;
      text-decoration: none;
      font-weight: bold;
    }
    a:hover {
      text-decoration: underline;
    }
  </style>
</head>
<body>
  <h1>¡Gracias, ${nombre}!</h1>
  <p>Tu pedido ha sido registrado correctamente.</p>
  <p>En una aplicación real, aquí se mostraría el número de orden y detalles adicionales.</p>
  <p><a href="${pageContext.request.contextPath}/catalogo">Seguir comprando</a></p>
</body>
</html>