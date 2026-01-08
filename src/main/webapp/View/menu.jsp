
<!DOCTYPE html>
<html>
<head>
	<title>Inventory Management System</title>
	<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/View/css/style.css">
	<link rel="icon" type="image/x-icon" href="images/favicon.jpg">
	<script src="${pageContext.request.contextPath}/View/js/jquery.js"></script>
	<style type="text/css">

	</style>
</head>
<body>
    <script src="${pageContext.request.contextPath}/View/js/myscript.js"></script>
	<div class="nav-bar">
		<div class="system-name">Inventory System</div>
		<a href="${pageContext.request.contextPath}/Login"> logout</a> 
		<div class="user">Welcome :  </div>
		
	</div>
<div class="menu">
        <a href="${pageContext.request.contextPath}/View/itemform.jsp">Insert Items</a>
	<a href="${pageContext.request.contextPath}/View/DisplayItem.jsp" >Display Items</a>
      

	<a href="${pageContext.request.contextPath}/View/Registeruser.jsp" >Register User</a>
	<a href="${pageContext.request.contextPath}/View/DisplayUser.jsp" >Display User</a>
	<a href="${pageContext.request.contextPath}/View/PurchaseItem.jsp" >Purchase</a>
	<a href="${pageContext.request.contextPath}/View/DisplayPurchase.jsp" >Display Purchase Data</a>
	<a href="${pageContext.request.contextPath}/View/Sales.jsp" >Sales</a>
	<a href="${pageContext.request.contextPath}/View/Stock.jsp">Stock</a>
</div>
    
    
    
    <!-- ====== Modal Background ====== -->
<div id="modal-overlay" class="modal-overlay" style="display:none;"></div>

<!-- ====== Confirm Dialog ====== -->
<div id="confirm-modal" class="modal-box" style="display:none;">
    <div class="modal-title">Confirmation</div>
    <div class="modal-message" id="confirm-message"></div>
    <div class="modal-buttons">
        <button class="btn delete" id="confirm-yes">Yes</button>
        <button class="btn clear" id="confirm-no">No</button>
    </div>
</div>

<!-- ====== Success Dialog ====== -->
<div id="success-modal" class="modal-box" style="display:none;">
    <div class="modal-title success-title">Success</div>
    <div class="modal-message" id="success-message"></div>
    <div class="modal-buttons">
        <button class="btn success" id="success-ok">OK</button>
    </div>
</div>



<script type="text/javascript" src="${pageContext.request.contextPath}/View/js/myscript.js"></script>


