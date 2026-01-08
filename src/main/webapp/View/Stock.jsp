<%@ include file="menu.jsp" %>

<div class="main-content">
    <h2 class="title">Stock Details</h2>
    <div class="content"></div>
</div>

<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>

<script>
$(document).ready(function () {
    $.ajax({
        url: "${pageContext.request.contextPath}/item?method=stock",
        type: "GET",
        beforeSend: function () {
            $(".content").html("Loading stock...");
        },
        success: function (response) {
            $(".content").html(response);
        },
        error: function () {
            $(".content").html("Error loading stock");
        }
    });
});
</script>
