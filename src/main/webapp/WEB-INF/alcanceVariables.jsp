<%--
  Created by IntelliJ IDEA.
  User: mathe
  Date: 25/11/2025
  Time: 20:48
  To change this template use File | Settings | File Templates.
--%>
<%--
 * Author: Mathew Lara
 * Fecha y version: 25/11/2025 version: 1.0
 * Descripcion: Vista ubicada dentro de WEB-INF (protegida).
 * Su objetivo es mostrar los valores de los tres objetos rectangulo
 * almacenados en los diferentes alcances (Request, Session, Application)
 * para demostrar su ciclo de vida.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Alcance de Variables</title>
</head>
<body>
<h1>Alcance de Variables</h1>
<br/>
<%-- Muestra el objeto que vive solo durante la peticion actual --%>
Variable request:
Base: ${rectanguloRequest.base}
Altura: ${rectanguloRequest.altura}
Area: ${rectanguloRequest.area}
<br/><br/>
<%-- Muestra el objeto que vive mientras el navegador no cierre la sesion --%>
Variable session:
Base: ${rectanguloSession.base}
Altura: ${rectanguloSession.altura}
Area: ${rectanguloSession.area}
<br/><br/>
<%-- Muestra el objeto que vive mientras el servidor este encendido --%>
Variable application:
Base: ${rectanguloApplication.base}
Altura: ${rectanguloApplication.altura}
Area: ${rectanguloApplication.area}
<br/><br/>
<a href="${pageContext.request.contextPath}/index.jsp">Regresar al inicio</a>

</body>
</html>

