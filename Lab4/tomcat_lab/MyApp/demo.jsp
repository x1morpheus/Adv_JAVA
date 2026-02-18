<%@ page language="java" %>
<%!
int a = 10; // Declaration of instance variables
int b = 20;
%>
<%
int sum = a + b; // Scriptlet logic to calculate sum

%>
<html>
<body>
<h2>Sum is: <%= sum %></h2>
<!-- Expression output -->
</body>
</html>