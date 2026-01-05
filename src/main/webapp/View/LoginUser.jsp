<!DOCTYPE html>
<html>
<head>
	<title>Inventory Management System</title>
	<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/View/css/style.css">
	<link rel="icon" type="image/x-icon" href="images/favicon.jpg">
	<script src="${pageContext.request.contextPath}/View/js/jquery.js"></script>
	
</head>
<body>
    <script src='${pageContext.request.contextPath}/View/js/myscript.js'></script>
    <div class="main-content">
         <div class='title'>Login Form</div>
        <div class='content'>
           
            <form id="myform" action="${pageContext.request.contextPath}/user" method="post">
                    <label>UserName</label>
                    <input type="text" name="username">
                    <label>Password</label>
                    <input type="password" name="password">
                    <div style='color:red' class='wrong-msg'></div>
                    <input type='submit' value='login' name='Save' class='btn success' onclick="event.preventDefault();onSubmitLoginUser();">
                </form>
        </div>
    </div>
    
   
    </body>
</html>
