<%@ page import="com.wipro.book.bean.BookBean" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Book Details</title>
</head>
<body>

<h2>Book Details</h2>

<%
BookBean bookBean = (BookBean)request.getAttribute("bookBean");

if(bookBean == null){
%>

<h3>No Book Found!</h3>

<%
}
else{
%>

<table border="1" cellpadding="8">
    <tr>
        <th>ISBN</th>
        <td><%= bookBean.getIsbn() %></td>
    </tr>

    <tr>
        <th>Book Name</th>
        <td><%= bookBean.getBookName() %></td>
    </tr>

    <tr>
        <th>Author Name</th>
        <td><%= bookBean.getAuthor().getAuthorName() %></td>
    </tr>

    <tr>
        <th>Book Type</th>
        <td><%= bookBean.getBookType() %></td>
    </tr>

    <tr>
        <th>Cost</th>
        <td><%= bookBean.getCost() %></td>
    </tr>

</table>

<%
}
%>

<br><br>

<a href="Menu.html">Back to Menu</a>

</body>
</html>