<%@ include file="menu.jsp" %>

<div class="main-content">
    <h2><div class="title">Item Detail Entry</div></h2>
    <div class="content">
        <form id="myform">

            <input type="hidden" name="id">

            <label>Item Name</label>
            <input type="text" name="itemname">

            <label>Price</label>
            <input type="text" name="price">

            <label>Quantity</label>
            <input type="text" name="quantity">

            <label>Remark</label>
            <textarea rows="5" cols="40" name="remark"></textarea>

            <input type="submit" value="Submit" class="btn success">
        </form>
    </div>
</div>

<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>

<script>
$(document).ready(function () {

    const params = new URLSearchParams(window.location.search);
    const id = params.get("id");

    if (id) {
        $.ajax({
            url: "/ServeletProject/item?id=" + id,
            type: "GET",
            dataType: "json",  
            success: function (data) {

                console.log(data); 

                $("input[name='id']").val(data[0]);
                $("input[name='itemname']").val(data[1]);
                $("textarea[name='remark']").val(data[2]);
                $("input[name='price']").val(data[3]);
                $("input[name='quantity']").val(data[4]);
            },
            error: function (xhr) {
                console.error(xhr.responseText);
            }
        });
    }

});
</script>
