<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<body>
<h1> Dear Employee,please enter your info:</h1>
<br>
<form:form action="showDetail" modelAttribute="employee">
    Name<form:input path="name"/>
    <br>
    Surname<form:input path="surname"/>
    <br>
    Salary<form:input path="salary"/>
    <br>
    <input type="submit" value="ok">

</form:form>
</form>
</body>
</html>
