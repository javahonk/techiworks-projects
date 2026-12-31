<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head><meta charset="UTF-8"><title>Hello</title></head>
<body>
  <h1><c:out value="${message}"/></h1>
  <form action="greet">
    <label for="name">Your name</label>
    <input id="name" name="name">
    <button type="submit">Say hello</button>
  </form>
</body>
</html>
