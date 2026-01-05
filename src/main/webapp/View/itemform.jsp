
<%@ include file="menu.jsp" %>

<div class="main-content">
    <h2> <div class="title">Item Detail Entry</div></h2>
    <div class="content">
    <form id='myform' action="/ServeletProject/item" method="get">
    
    <label>Item Name</label>
    <input type="text" name="itemname">

    <label>Price</label>
    <input type="text" name="price">

    <label>Quantity</label>
    <input type="text" name="quantity">

    <label>Remark</label>
    <textarea rows="10" cols="50" name="remark"></textarea>

    <input type="submit" value="Submit" class="btn success" onclick="event.preventDefault();openSubmitConfirm('Are you sure to save data');">

</form>
    </div>
</div>


</body>
</html>
