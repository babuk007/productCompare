<%@ taglib prefix="s" uri="/struts-tags" %>

<html>
<head>
<title>Product Comparison</title>
</head>
<body>

<h2>Select Products</h2>

<s:form action="compareProducts">

    <s:select
        name="product1Id"
        label="Product 1"
        list="products"
        listKey="id"
        listValue="name"/>

    <s:select
        name="product2Id"
        label="Product 2"
        list="products"
        listKey="id"
        listValue="name"/>

    <s:submit value="Compare"/>

</s:form>

</body>
</html>