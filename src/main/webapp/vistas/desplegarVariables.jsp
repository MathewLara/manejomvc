<%--
  Created by IntelliJ IDEA.
  User: mathe
  Date: 25/11/2025
  Time: 20:49
  To change this template use File | Settings | File Templates.
--%>
<%--
 * Author: Mathew Lara
 * Fecha y version: 25/11/2025 version: 1.0
 * Descripcion: Vista auxiliar utilizada para desplegar los datos
 * de un rectangulo especifico (normalmente recuperado de la sesion)
 * cuando se accede al controlador sin parametros definidos.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Despliegue de Variables</title>
</head>
<body>
<h1>Despliegue de Variables</h1>
<%-- Muestra cualquier mensaje enviado por el request --%>
Variable en alcance request: ${mensaje}
<br/><br/>
Variable en alcance sesion:
<br/>
Rectangulo:
<%-- Muestra las propiedades del objeto "rectangulo" enviado por el Servlet --%>
Base: ${rectangulo.base}
Altura: ${rectangulo.altura}
Area: ${rectangulo.area}
<br/><br/>
<a href="${pageContext.request.contextPath}/index.jsp">Regresar al inicio</a>
</body>
</html>
