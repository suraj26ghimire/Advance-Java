
<%@ include file="menu.jsp" %>

<div class="main-content">
    <h2> <div class="title">Signup User</div></h2>
    <div class="content">
    <form id='myform' action="/ServeletProject/user" method="get">
    
    <label>User Name</label>
    <input type="text" name="username">

    <label>Password</label>
    <input type="text" name="password">


    <input type="submit" value="Submit" class="btn success" onclick="event.preventDefault();onSubmitSaveUser('Are you sure to Register User')">

</form>
    </div>
</div>


</body>
</html>
