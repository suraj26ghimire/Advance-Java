<%@ include file="menu.jsp" %>

<div class="main-content">
    <h2 class="title">Display Items</h2>
    <div class="content"></div>
</div>


<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>

<script>
$(document).ready(function () {
    $.ajax({
        url: "/ServeletProject/savePurchase",
        type: "GET",
        beforeSend: function () {
            $(".content").html("Loading...");
        },
        success: function (response) {
            $(".content").html(response);
        },
        error: function () {
            $(".content").html("An error has occurred");
        }
    });
});
</script>

</body>
</html>
