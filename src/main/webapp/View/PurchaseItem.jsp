<%@include file="menu.jsp" %>
<div class="main-content">
    <div class='title'>Item Details Entry</div>
    <div class='content'>

        <form id="myform" action="/ServeletProject/Item" method="post">
            <label>ItemName</label>
            <select name='item' id='item'></select>

            <label>Quantity</label>
            <input type="text" id='qty' name="quantity">
            <input type='button' onclick="addToCart();" value="add to cart" class="btn success">
            <br><br>
            <table class='display_table'>
                <tr>
                    <th>SN</th>
                    <th>ItemName</th>
                    <th>Price</th>
                    <th>Quantity</th>
                    <th>Total</th>
                </tr>
                <tbody id='cartbody'>
                    
                </tbody>
            </table>
            <br><br>
            
            <label>Vendor</label>
            <input type="text" id='vendor' name="vendor">
            <input type='submit' value="Purchase" name='Save' class='btn success' onclick="event.preventDefault();sendToServer();">
        </form>
    </div>
</div>
<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>

<script>


    $(document).ready(function () {
        $.ajax({
            url: '/ServeletProject/item?method=dropdown',
            method: "get",
            beforeSend: function () {
//                    $(".content").html("<div class='loader'></div>");
            },
            success: function (aa) {
                // Convert JSON string to JS array
                const data = JSON.parse(aa);
                const select = $('#item');
                select.empty(); // clear old options
//                select.append('<option value="">Select Item</option>');
                data.forEach(function (item) {
                    select.append(
                            '<option id='+item[0]+
                            ' price='+item[2]+
                            ' quantity='+item[3]+
                            '>'+item[1]+'</option>'
                            );
                });
                console.log(JSON.parse(aa));
            },
            error: function () {
                $(".content").html("error aayo hai");
            }
        })
    })
</script>
</body>
</html>
