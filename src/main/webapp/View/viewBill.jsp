<%@page import="Model.Item"%>
<%@page import="java.util.logging.Level"%>
<%@page import="Model.CartRequest"%>
<%@ include file="menu.jsp" %>



<%
     CartRequest cart = new CartRequest();
     try {
            
            int pid=Integer.parseInt(request.getParameter("purchase_id"));
            cart.setPurchase_id(pid);
            cart.setCartFromDb();
            
        } catch (Exception ex) {
        response.getWriter().println(ex.getMessage());
            
            }
    
    
    %>


  <script type="text/javascript" src="https://cdnjs.cloudflare.com/ajax/libs/jQuery.print/1.6.2/jQuery.print.js"></script>
    <script type='text/javascript'>
            $(document).ready(function () {
                $("#printBillBtn").click(function () {
                    $.print("#bill-container");
                })
            })
        </script>


  
        <div class="main-content">
            <div class="title">Bill </div>
            <div class="content">
                <div class="btn clear" id='printBillBtn'>Print Bill</div>
                <div class="bill-container" id="bill-container">
                    <div class="header">
                        <div class="col1">
                            <div class="brand">ABC Company</div>

                            <div class="invoice-to"><i>Invoice To:</i><span><%= cart.getVendor()  %></span></div>

                        </div>
                        <div class="col2">
                            <div class="invoice">Invoice</div>
                            <div class="total-amount">Amount<br><span>Rs. 0.00</span></div>
                            <div class="invoice-id">Invoice ID: #<%=  cart.getPurchase_id() %><br> <span>Date  </span></div>
                        </div>
                    </div>
                    <div class="bill-data">
                        <table >
                            <tr>
                                <th>Item Description</th>
                                <th>Price</th>
                                <th>Quantity</th>
                                <th>Total</th>
                            </tr>
                            
                            <%
                                int total=0;
                                for(Item item:cart.getItemDetails()){
                                  total+=item.getPrice()*item.getQuantity();
                                
                                %>
                                
                                <tr>
                                    <td><%= item.getItemname()  %>
                                    <td><%= item.getPrice()%>
                                    <td><%= item.getQuantity()%>
                                    
                                    <td><%= item.getQuantity()*item.getPrice()  %>
                                </tr>
                                
                                <% } %>
                                
                                
                                <tr><td colspan="3">Total<td id='total_amt'><%= total  %></tr>

                        </table>
                    </div>


                </div>

            </div>
        </div>
                                
                                <script>
                                    $(document).ready(function(){
                                        $(".total-amount span").html("Rs."+$("#total_amt").html())
                                    })
                                    
                                </script>

  
