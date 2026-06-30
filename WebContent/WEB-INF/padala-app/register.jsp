<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html lang="en">
    <head>
        <title>Registration Form</title>
    </head>
    <body>
        <h2>File New Padala</h2>
        <!-- this is where the annotations come in handy -->
        <form action="${pageContext.request.contextPath}/register" method="post">
            <label>Pick Up Address</label><br>
            <textarea name="pickUpAddress" required></textarea><br>
            <label>Drop Off Address</label><br>
            <textarea name="dropOffAddress" required></textarea><br>
            <label>Payload Weight (in KG)</label><br>
            <input type="number" name="weight" min="0" required/><br>
            <button type="submit">Submit</button>
        </form>
    </body>

</html>