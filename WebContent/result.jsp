<%@ taglib prefix="s" uri="/struts-tags" %>

<html>
<head>
<title>Comparison Result</title>
</head>
<body>

<h2>Product Comparison</h2>

<table border="1" cellpadding="10">

<tr>
    <th>Attribute</th>
    <th><s:property value="product1.name"/></th>
    <th><s:property value="product2.name"/></th>
</tr>

<tr>
    <td>Brand</td>
    <td><s:property value="product1.brand"/></td>
    <td><s:property value="product2.brand"/></td>
</tr>

<tr>
    <td>Price</td>
    <td><s:property value="product1.price"/></td>
    <td><s:property value="product2.price"/></td>
</tr>

<tr>
    <td>Memory (GB)</td>
    <td><s:property value="product1.memory"/></td>
    <td><s:property value="product2.memory"/></td>
</tr>

</table>

<br>

<a href="productCompare.action">Compare Another Product</a>

</body>
</html>