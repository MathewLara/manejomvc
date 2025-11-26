<%--
 * Author: Mathew Lara
 * Fecha y version: 25/11/2025 version: 1.0
 * Descripcion: Pagina de inicio de la aplicacion. Muestra el menu principal
 * con enlaces que envian diferentes parametros "accion" al ServletControlador.
 * Tambien muestra mensajes de estado provenientes del servidor.
--%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Ejemplo MVC</title>
</head>
<body>
<h1>Ejemplo MVC</h1>
<br/>
<%-- Div para mostrar mensajes (ej: confirmacion de agregado o errores) --%>
<div style="color:red">${mensaje}</div>
<br/>
<%-- Link 1: Llama al Servlet sin enviar ningun parametro "accion" --%>
<a href="${pageContext.request.contextPath}/ServletControlador">
    Link al servlet controlador SIN parámetros
</a>
<br/><br/>
<%-- Link 2: Envia accion="agregarVariables" para crear los objetos en memoria --%>
<a href="${pageContext.request.contextPath}/ServletControlador?accion=agregarVariables">
    Link al servlet controlador para agregar las variables
</a>
<br/><br/>
<%-- Link 3: Envia accion="listarVariables" para ver los objetos creados --%>
<a href="${pageContext.request.contextPath}/ServletControlador?accion=listarVariables">
    Link al servlet controlador para listar variables
</a>
</body>
</html>