<%@ include file="menu.jsp" %>

<div class="main-content">
    <h2 class="title">Sales Report</h2>
    <div class="content"></div>
</div>

<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<script>
$(document).ready(function () {
    $.ajax({
        url: "${pageContext.request.contextPath}/SalesServlet",
        type: "GET",
        beforeSend: function () {
            $(".content").html("Loading sales...");
        },
        success: function (response) {
            $(".content").html(response);
        },
        error: function () {
            $(".content").html("Error loading sales data");
        }
    });
});
</script>
