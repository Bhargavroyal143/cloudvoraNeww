<%@ page contentType="application/json; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true" %><%
    // Plain JSP: works on Tomcat 9, 10 and 11. All logic is in com.cloudvora.web.Api (pure Java).
    session.setMaxInactiveInterval(60 * 60 * 24 * 30); // keep learner progress for 30 days of activity
    response.setHeader("Cache-Control", "no-store");
    com.cloudvora.web.Api.Result r = com.cloudvora.web.Api.handle(
            request.getParameter("action"),
            request.getParameter("id"),
            request.getParameter("q"),
            request.getParameter("status"),
            request.getParameter("answers"),
            session.getId(),
            request.getMethod());
    response.setStatus(r.status());
    out.print(r.body());
%>
