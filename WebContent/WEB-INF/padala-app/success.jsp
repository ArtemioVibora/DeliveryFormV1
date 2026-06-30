<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html lang="en">
<head>
    <title>Success</title>
</head>
<body>
    <h1>Filed New Padala</h1>
    <p>Pickup: ${sessionScope.delivery.getPickUpAddress()}</p>
    <p>Drop-off: ${sessionScope.delivery.getDropOffAddress()}</p>
    <p>Vehicle: ${sessionScope.delivery.getVehicle()}</p>
    <p>
        <a href="${pageContext.request.contextPath}/register">Go Back to Form</a>
    </p>

    <% session.removeAttribute("delivery"); %>
</body>
</html>