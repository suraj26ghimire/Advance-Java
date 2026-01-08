$(document).ready(function () {
    pagename = getPageName($(location).attr("href"));
    setActiveClass(pagename);
});

function getPageName(url) {
    var index = url.lastIndexOf("/") + 1;
    var filename = url.substr(index);

    return filename;
}

var cart = [];
function addToCart() {
    var optiontag = $("#item option:selected");
    item = {
        "itemname": optiontag.html(),
        "id": optiontag.attr("id"),
        "price": optiontag.attr("price"),
        "quantity": $("#qty").val()
    }
    cart.push(item)
    console.clear()
    console.log(cart)
    displayCartInTable()
}

function displayCartInTable() {
    $("#cartbody").html = ""
    var body = "";
    var total = 0;
    for (var i = 0; i < cart.length; i++) {
        body += "<tr>"
        item = cart[i];
        body += "<td>" + (i + 1)
        body += "<td>" + item.itemname;
        body += "<td>" + item.price;
        body += "<td>" + item.quantity;
        body += "<td>" + item.price * item.quantity;
        total += item.price * item.quantity;
        body += "<td><button class='btn delete' onclick='event.preventDefault();cart.splice(" + i + ",1);displayCartInTable();'>Delete</button>";


        body += "</tr>"
    }
    body += "<tr><td colspan=4 align=center>total<td>" + total
    console.log(body)
    $("#cartbody").html(body)
}

function sendToServer() {
    var finalCart = {'itemDetails': cart, "vendor": $("#vendor").val(), "transaction_date": new Date().toDateString()}
    console.clear()
    console.log(finalCart);

    $.ajax({
        url: "/ServeletProject/savePurchase", // URL where you want to send the file
        type: 'POST',
        data: JSON.stringify(finalCart),
        beforeSend: function () {
            $(".content").html("<div class='loader'></div>");
        },
        success: function (response) {
            window.location.href = response;
        },
        error: function (jqXHR, textStatus, errorThrown) {

            alert(jqXHR.responseText);
        }
    });



}

function setActiveClass(pname) {
    $('.menu a').each(function (index, element) {
        if ($(element).attr("href") == pname) {
            $(element).addClass('active');
        }
    });
}
function submitForm(form) {
    event.preventDefault(); // Prevent default form submission
    var formData = new FormData(form);
    var url = form.action; // Get the action attribute of the form

    $.ajax({
        url: url, // URL where you want to send the file
        type: 'POST',
        data: formData,
        processData: false,
        contentType: false,
        beforeSend: function () {
            form.innerHTML = "<div class='loader'></div>";
        },
        success: function (response) {
            // Handle success
            form.innerHTML = "<div class='msg success ok-icon'>" + response + "</div>";
        },
        error: function (jqXHR, textStatus, errorThrown) {
            // Handle error
            form.innerHTML = "<div class='msg delete ok-icon'>" + jqXHR.responseText + "</div>";
        }
    });
}


function DeleteItem(id) {
    showConfirm("Are you sure to delete?", function (response) {
        if (response) {


            $.ajax({
                url: '/ServeletProject/Item?id=' + id,
                method: 'delete',
                data: {'id': id},
                beforeSend: function () {
                    $(".content").html("<div class='loader'></div>");
                },
                success: function (response) {
                    $(".content").html("<div class='msg success'>" + response + "</div>");
                },
                error: function (response) {
                    $(".content").html("<div class='msg delete'>" + response.responseText + "</div>");
                }
            });

        }
    });

}

function EditItem(id) {
    showConfirm("Are you sure to Edit?", function (response) {
        if (response) {

            $.ajax({
                url: '/ServeletProject/Item?id=' + id,
                method: 'get',
                data: {'id': id},
                beforeSend: function () {

                },
                success: function (response) {
                    var data = JSON.parse(response);
                    console.log(data)
                },
                error: function (response) {
                    $(".content").html("<div class='msg delete'>" + response.responseText + "</div>");
                }
            });

        }
    })

}

var myCart = []
function addDataToTable() {
    var itemName = $("select[name='item']").val()
    var quantity = $("input[name='quantity']").val()
    var price = $("select[name='item'] option:selected").attr("price");
    var id = $("select[name='item'] option:selected").attr("myid");
    var obj = {"id": id, "itemName": itemName, "quantity": quantity, "price": price}
    myCart.push(obj)
    console.log(myCart)
    displayInTable()
}

function displayInTable() {
    var table = "<table border=1 class='display_table'>";
    table += "<tr><th>SN<th>ItemName<th>Quantity<th>Price<th>Total<th>Action</tr>";
    var sumTotal = 0
    for (var i = 0; i < myCart.length; i++) {
        table += "<tr>";

        table += "<td>" + (i + 1);
        table += "<td>" + myCart[i]['itemName']
        table += "<td>" + myCart[i]['quantity']
        table += "<td>" + myCart[i]['price']
        var total = myCart[i]['quantity'] * myCart[i]['price']
        sumTotal += total
        table += "<td>" + total
        table += "<td><button class='btn delete' onclick='deleteDataFromTable(" + (i) + ")'>Delete</button>"
        table += "</tr>";
    }
    table += "<tr><td align=center colspan=4>Total</td>"
    table += "<td>" + sumTotal
    table += "</table>";
    $("#tbl").html(table)
}

function deleteDataFromTable(index) {
    event.preventDefault();
    myCart.splice(index, 1);
    displayInTable()
}

function saveData() {
    var vendor = $("input[name='vendor']").val();
    var data = {"vendor": vendor}
    $.ajax({
        url: "savePurchase.php",
        method: "post",
        data: data,
        beforeSend: function () {},
        success: function (id) {
            saveBill(id);
        },
        error: function () {}
    });
}



function saveBill(id) {
    // console.clear();
    for (var i = 0; i < myCart.length; i++) {
        var obj = myCart[i];
        obj.vendor_id = id
        $.ajax({
            url: "saveBill.php",
            method: "post",
            data: obj,
            beforeSend: function () {},
            success: function (response) {
                $(".content").html(response);
            },
            error: function () {}
        });
    }


}

function onSubmitSaveUser(message) {
    showConfirm(message, function (response) {
        if (response) {
            console.log($("form").serializeArray());
//            document.querySelector("form").submit();
            $.ajax({
                url: "/ServeletProject/user",
                method: "post",
                data: $("form").serializeArray(),
                beforeSend: function () {
                    $("#myform").html("<div class='loader'></div>")
                },
                success: function (response) {
                    $("#myform").html(response)
                },
                error: function () {
                    $("#myform").html("error")
                }
            });
        }
    });
}


function onSubmitLoginUser() {


    $.ajax({
        url: "/ServeletProject/Login",
        method: "post",
        data: $("form").serializeArray(),
        beforeSend: function () {
            $(".wrong-msg").html("<div class='loader'></div>")
        },
        success: function (response) {
            console.log(response)
            if (response.trim() === "false") {
                $(".wrong-msg").html("Wrong Credential");
            } else {
                $(".wrong-msg").html("");
                window.location.href = "/ServeletProject/View/menu.jsp";
            }
        },
        error: function () {
            $("#myform").html("error")
        }
    });


}


function suspendUser(id) {
    showConfirm("Are you sure to Suspend?", function (response) {
        if (response) {
            $.ajax({
                url: '/ServeletProject/user?id=' + id + '&action=suspend',
                method: 'put',
                data: {'id': id},
                beforeSend: function () {
                    $(".content").html("<div class='loader'></div>");
                },
                success: function (response) {
                    $(".content").html("<div class='msg success'>" + response + "</div>");
                },
                error: function (response) {
                    $(".content").html("<div class='msg delete'>" + response.responseText + "</div>");
                }
            });
        }
    });

}

function activateUser(id) {
    showConfirm("Are you sure to Activate?", function (response) {
        if (response) {

            $.ajax({
                url: '/ServeletProject/user?id=' + id + '&action=activate',
                method: 'put',
                data: {'id': id},
                beforeSend: function () {
                    $(".content").html("<div class='loader'></div>");
                },
                success: function (response) {
                    $(".content").html("<div class='msg success'>" + response + "</div>");
                },
                error: function (response) {
                    $(".content").html("<div class='msg delete'>" + response.responseText + "</div>");
                }
            });
        }
    });

}


function openSubmitConfirm(message) {
    showConfirm(message, function (response) {
        if (response) {
            console.log($("form").serializeArray());
//            document.querySelector("form").submit();
            $.ajax({
                url: "/ServeletProject/Item",
                method: "post",
                data: $("form").serializeArray(),
                beforeSend: function () {
                    $("#myform").html("<div class='loader'></div>")
                },
                success: function (response) {
                    $("#myform").html(response)
                },
                error: function () {
                    $("#myform").html("error")
                }
            });
        }
    });
}


function openUpdateConfirm(message) {
    console.log($("form").serializeArray())
    showConfirm(message, function (response) {
        if (response) {
            console.log($("form").serializeArray());
//            document.querySelector("form").submit();
            $.ajax({
                url: "/ServeletProject/Item",
                method: "post",
                data: $("form").serializeArray(),
                beforeSend: function () {
                    $("#myform").html("<div class='loader'></div>")
                },
                success: function (response) {
                    $("#myform").html(response)
                },
                error: function () {
                    $("#myform").html("error")
                }
            });
        }
    });
}

function buyItem(id) {
    let qty = document.getElementById("qty_" + id).value;
    $.ajax({
        url: "${pageContext.request.contextPath}/item",
        type: "POST",
        data: {
            action: "purchase",
            itemId: itemId,
            buyQty: qty
        },
        success: function () {
            // reload Display Items
            location.href = "${pageContext.request.contextPath}/View/DisplayItem.jsp";
        }
    });

}




// ========== SHOW CONFIRMATION MODAL ==========
function showConfirm(message, callback) {
    document.getElementById("confirm-message").innerText = message;
    document.getElementById("modal-overlay").style.display = "block";
    document.getElementById("confirm-modal").style.display = "block";

    // Yes Click
    document.getElementById("confirm-yes").onclick = function () {
        closeModals();
        callback(true);
    };

    // No Click
    document.getElementById("confirm-no").onclick = function () {
        closeModals();
        callback(false);
    };
}

// ========== SHOW SUCCESS MODAL ==========
function showSuccess(message) {
    document.getElementById("success-message").innerText = message;
    document.getElementById("modal-overlay").style.display = "block";
    document.getElementById("success-modal").style.display = "block";

    // OK Button
    document.getElementById("success-ok").onclick = function () {
        closeModals();
    };

    // Auto close after 2 sec
    setTimeout(closeModals, 2000);
}

// ========== CLOSE ALL MODALS ==========
function closeModals() {
    document.getElementById("modal-overlay").style.display = "none";
    document.getElementById("confirm-modal").style.display = "none";
    document.getElementById("success-modal").style.display = "none";
}

