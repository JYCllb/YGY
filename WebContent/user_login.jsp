<%@ page language="java" contentType="text/html; charset=utf-8"
    pageEncoding="utf-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
	<title>用户登录</title>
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
		.denglu{
		margin-left:530px; 
		border:1px solid green;
		width:450px;
		height:300px;
		margin-top:155px;
		 background-color:rgba(30,50,50,0.7);
		 font-weight: 700;
		}
		.denglu h3{
		margin-top:5px;
		margin-left:150px;
		color:white;
		font-weight: 700;
		}
		.denglu lable{
		margin-top:25px;
		}
		
	</style>
</head>
	
<body>
	<div class="img">
	<jsp:include page="/header.jsp"></jsp:include>
<div class="denglu"> 
	  <form class="layui-form" action="${pageContext.request.contextPath }/user_login"  method="post">
			<div class="bt"><h3>用户登录</h3></div>
		  <div class="layui-form-item" >
		    <label class="layui-form-label" style="color:white;">用户名:</label>
		    <div class="layui-input-block" style="width: 300px;  margin-top:30px;">
		      <input type="text" name="ue" required lay-verify="required" placeholder="请输入用户名" class="layui-input"  required  lay-verify="required">
		    </div>
		  </div>
		  
		  <div class="layui-form-item">
		    <label class="layui-form-label" style="color:white;">密码:</label>
		    <div class="layui-input-block" style="width: 300px;">
		      <input type="password" name="password"  placeholder="请输入密码" class="layui-input" required  lay-verify="required|number">
		    </div>
		  </div>
		  <div class="layui-form-item">
		    <div class="layui-input-block">
		      <button class="layui-btn" style="margin-top:10px; width:300px;">登录</button>
		    </div>
		  </div>
	</form>
</div>
</div>	
</body>
</html>