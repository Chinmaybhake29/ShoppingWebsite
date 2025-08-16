<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ page import="java.util.*, com.shop.servlet.Product" %>

<%
    List<Product> products = (List<Product>) request.getAttribute("products");
    if (products == null) {
        response.sendRedirect("products");
        return;
    }
    String user = (String) session.getAttribute("userName");
    List<String> images = Arrays.asList(
        "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSR7iQWpGQhJ36qLRKiwNxpdPlo3BABkU3vAA&s",
        "https://img-cdn.publive.online/fit-in/1200x675/socialsamosa/media/post_banners/4Ysna3nyUtp7GfS6IOJB.jpg",
        "https://connect-assets.prosple.com/cdn/ff/arSl_KC_NBTo4bLxMXb_0cydpBri8UhLcdU5CbOEsZc/1628947035/public/2021-08/hp-banner-.jpg",
        "https://prod-cms-992382728807-ap-south-1.s3.ap-south-1.amazonaws.com/small_Fastrack_brand_Tab_banner_f45ba03b91.webp"
    );
%>
<!DOCTYPE html>
<html lang="en">
<head>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<meta charset="UTF-8">
<title>Home - MyShop</title>
<style>
/* Same styling */
* { margin: 0; padding: 0; box-sizing: border-box; }
body { font-family: Arial, sans-serif; background-color: #f7f7f7; }
header { background: #222; color: white; padding: 15px 30px; display: flex; justify-content: space-between; align-items: center; }
header h2 { margin: 0; }
nav a { color: white; text-decoration: none; margin-left: 20px; font-weight: bold; transition: color 0.2s ease; }
nav a:hover { color: #ddd; }
main { max-width: 1200px; margin: auto; padding: 30px; }
h2.page-title { margin-bottom: 20px; color: #333; }
.product-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(220px, 1fr)); gap: 25px; }
.product { background: #fff; border: 1px solid #ddd; border-radius: 5px; padding: 15px; text-align: center; box-shadow: 0 2px 5px rgba(0,0,0,0.05); transition: transform 0.2s ease; }
.product:hover { transform: translateY(-5px); }
.product img { width: 180px; height: 180px; object-fit: cover; border-radius: 5px; margin-bottom: 10px; }
.product h3 { font-size: 1.1em; margin-bottom: 8px; color: #333; }
.product p { font-size: 0.9em; color: #555; margin-bottom: 8px; }
.price { font-weight: bold; color: #d32f2f; font-size: 1.1em; margin-bottom: 10px; }
button { background: #ff9800; border: none; padding: 8px 12px; color: white; border-radius: 3px; cursor: pointer; transition: background 0.2s ease; }
.button2 { background-color: #008000; }
.button2:hover { background: #086623; }
button:hover { background: #e68900; }
footer { background-color: #222; color: #ccc; text-align: center; padding: 15px; margin-top: 40px; }
</style>

<script>
function addToCart(pid) {
    fetch('<%= request.getContextPath() %>/AddToCartServlet?productId=' + pid, { method: 'GET' })
    .then(response => response.text())
    .then(message => { alert(message); })
    .catch(error => { console.error('Error adding to cart:', error); });
}

function buynow(pid, price) {
    window.location.href = '<%= request.getContextPath() %>/payment.jsp?product_id=' 
        + encodeURIComponent(pid) + '&amount=' + encodeURIComponent(price);
}
</script>
</head>
<body>

<header>
    <h2>🛒 MyShop</h2>
    <nav>
        <% if (user != null) { %>
            <span style="margin-right: 15px;">Welcome, <%= user %></span>
            <a href="logout.jsp">Logout</a>
            <a href="cart.jsp">MyCart</a>
            <a href="orders">Orders</a>
        <% } else { %>
            <a href="login.jsp">Login</a>
            <a href="register.jsp">Register</a>
        <% } %>
    </nav>
</header>

<main>
<div id="carouselExample" class="carousel slide mb-4" data-bs-ride="carousel" data-bs-interval="3000">
  <div class="carousel-inner">
    <% for (int i = 0; i < images.size(); i++) { %>
      <div class="carousel-item <%= (i == 0) ? "active" : "" %>">
        <img src="<%= images.get(i) %>" class="d-block w-100" style="height:420px; object-fit:cover;">
      </div>
    <% } %>
  </div>
  <button class="carousel-control-prev" type="button" data-bs-target="#carouselExample" data-bs-slide="prev">
    <span class="carousel-control-prev-icon"></span>
  </button>
  <button class="carousel-control-next" type="button" data-bs-target="#carouselExample" data-bs-slide="next">
    <span class="carousel-control-next-icon"></span>
  </button>
</div>

<div class="product-grid">
    <% if (!products.isEmpty()) {
        for (Product p : products) { 
            String imgPath = "";
            if (p.getImage() != null) {
                imgPath = new String(p.getImage(), "UTF-8");
            }
    %>
        <div class="product">
            <% if (imgPath.startsWith("http")) { %>
                <img src="<%= imgPath %>" />
            <% } else { %>
                <img src="<%= request.getContextPath() %>/image?pid=<%= p.getPid() %>" />
            <% } %>

            <h3><%= p.getPname() %></h3>
            <p><%= p.getPinfo() %></p>
            <p>InStock: <%= p.getPquantity() %></p>
            <p class="price">₹<%= p.getPprice() %></p>
            <button onclick="addToCart(<%= p.getPid() %>)">Add to Cart</button>
            <button class="button button2" onclick="buynow(<%= p.getPid() %>, <%= p.getPprice() %>)">Buy Now</button>
        </div>
    <% } 
    } else { %>
        <p>No products available.</p>
    <% } %>
</div>
</main>

<footer> &copy; 2025 MyShop. All rights reserved. </footer>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
