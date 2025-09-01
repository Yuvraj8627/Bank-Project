<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.model.Account" %>
<%
    Account account = (Account) request.getAttribute("account");
    if (account == null) {
%>
    <p>Account not found!</p>
<%
    } else {
%>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Account</title>
</head>
<body>
    <h1>Edit Account</h1>
    <form action="UpdateAccount" method="post">
        Account Number: <input type="text" name="accountNumber" value="<%= String.valueOf(account.getAccountNumber()) %>" readonly> <br><br>
        Holder Name: <input type="text" name="holderName" value="<%= account.getHolderName() %>" required> <br><br>
        Bank Name: <input type="text" name="bankName" value="<%= account.getBankName() %>" required> <br><br>
        Balance: <input type="text" name="balance" value="<%= account.getBalance() %>" required> <br><br>
        <input type="submit" value="Update">
        <a href="ListAccounts">Cancel</a>
    </form>
</body>
</html>
<%
    }
%>
