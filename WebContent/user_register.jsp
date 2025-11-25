<%@ page language="java" contentType="text/html; charset=utf-8"
    pageEncoding="utf-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
	<title>用户注册</title>
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<meta http-equiv="Content-Type" content="text/html; charset=utf-8">
	<link type="text/css" rel="stylesheet" href="css/bootstrap.css">
	<link type="text/css" rel="stylesheet" href="css/style.css">
	<script type="text/javascript" src="js/jquery.min.js"></script>
	<script type="text/javascript" src="js/bootstrap.min.js"></script>
	<script type="text/javascript" src="js/simpleCart.min.js"></script>
	<link rel="stylesheet" href="./layui/css/layui.css">
	<!-- 引入 layui.js -->
	<script src="./layui/layui.js"></script>
	<script src="layer.js"></script>
	<style type="text/css">
	.img{
	background-image:url(picture/1.jpg);
	 width: 100vw;
 	 height:100vh;
 	 margn-top:-30px;
	}
		.zhuci{
		margin-left:500px;
		border:2px solid green;
		width:450px;
		height:455px;
		margin-top:30px;
		background-color:rgba(30,50,50,0.7);
		 font-weight: 700;
		}
		.zhuci h3{
		margin-top:5px;
		margin-left:150px;
		color:white;
		}
		.zhuci lable{
		margin-top:25px;
		}
		.bt{
			margin-top:-15px;
		}
	</style>
</head>
<body>
	<div class="img">
	<jsp:include page="/header.jsp"></jsp:include>
	 <div class="container-fluid">
	
	<br><br>
	<div class="zhuci">
	  <form class="layui-form" action="${pageContext.request.contextPath }/user_register"  method="post">
			<div class="bt" ><h3>注册新用户</h3></div>
		  <div class="layui-form-item" >
		    <label class="layui-form-label" style="color:white;">用户名:</label>
		    <div class="layui-input-block" style="width:300px;">
		    <input type="text" name="username"  placeholder="请输入用户名" class="layui-input"  required lay-verify="required"  >
		    </div>
		  </div>
		  
		  <div class="layui-form-item">
		    <label class="layui-form-label" style="color:white;">邮箱:</label>
		    <div class="layui-input-block" style="width:300px;">
		      <input type="text" name="email"  placeholder="请输入邮箱" class="layui-input" required  lay-verify="required|email">
		    </div>
		  </div>
		  <div class="layui-form-item">
		    <label class="layui-form-label" style="color:white;">密码:</label>
		    <div class="layui-input-block" style="width:300px;">
		      <input type="text" name="password"  placeholder="请输入密码" class="layui-input" required  lay-verify="required">
		    </div>
		  </div><div class="layui-form-item">
		    <label class="layui-form-label" style="color:white;">收货人:</label>
		    <div class="layui-input-block" style="width:300px;">
		      <input type="text" name="name"  placeholder="请输入收货人姓名" class="layui-input" required  lay-verify="required">
		    </div>
		  </div>
		  <div class="layui-form-item">
		    <label class="layui-form-label" style="color:white;">电话:</label>
		    <div class="layui-input-block" style="width:300px;">
		      <input type="text" name="phone"  placeholder="请输入收货电话" class="layui-input" required  lay-verify="required|phone">
		    </div>
		  </div>
		   <div class="layui-form-item">
		    <label class="layui-form-label" style="color:white;">地址:</label>
		    <div class="layui-input-block" style="width:300px;">
		      <input type="text" name="address"  placeholder="请输入收货地址" class="layui-input" required  lay-verify="required">
		    </div>
		  </div>
		  <div class="layui-form-item">
		    <div class="layui-input-block">
		      <button class="layui-btn" style="margin-top:10px; margin-left:60px;" lay-submit lay-filter="formDemo">立即注册</button>
		    </div>
		  </div>
	</form>
	</div>
	</div>
	</div>
</body>
</html>