<%@ include file="menu.jsp" %>

<div class="main-content">
    <h2><div class="title">Item Detail</div></h2>
    <div class="content"></div>
</div>
<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<script>
    $(document).ready(function(){
    $.ajax({
        url: "/ServeletProject/user", 
        method: "GET",               
        beforeSend: function(){
            $(".content").html("Loading...");
        },
        success: function(f){
            $(".content").html(f);
        },
        error: function(){
            $(".content").html("An error has occurred");
        }
    });
});
</script>
</body>
</html>
