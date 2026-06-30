<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html lang="en">
    <head>
        <title>Submission Error - Padala App</title>
    </head>
    <body>
        <h1>Error</h1>
        <c:choose>
            <c:when test="${errorType == 1}">
                <p>Weight cannot be zero</p>
            </c:when>
            <c:when test="${errorType == 2}">
                <ul>
                    <li>Pick Up Address is empty</li>
                    <li>Drop off Address is empty</li>
                    <li>Weight is empty</li>
                </ul>
            </c:when>
        </c:choose>
        <p>
            <a href="${pageContext.request.contextPath}/register">Return to Form</a>
        </p>

</body>
</html>