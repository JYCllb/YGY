<%@ page language="java" contentType="text/html; charset=utf-8"
    pageEncoding="utf-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
	<title>个人中心</title>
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
		.geren1{
		margin-left:250px;
		border:2px solid green;
		width:450px;
		height:300px;
		margin-top:100px;
		background-color:rgba(30,50,50,0.7);
		 font-weight: 700;
		}
		.geren1 h3{
		margin-top:-50px;
		margin-left:150px;
		color:white;
		}
		.geren1 lable{
		margin-top:80px;
		}
		
		.geren{
		margin-left:750px;
		border:2px solid green;
		width:450px;
		height:300px;
		margin-top:-300px;
		background-color:rgba(30,50,50,0.7);
		 font-weight: 700;
		}
		.geren h3{
		margin-top:-300px;
		margin-left:150px;
		color:white;
		}
		.geren lable{
		margin-top:-80px;
		}
		.layui-form-label{
		width:100px;
		}
		
		.bt{
		font-size: 30px;
		margin-left:640px;
		color:white;
		}
		.xbt{
		 font-size: 16px;
		 	color:white;
		 	margin-left:5px;
		}
	</style>
</head>
<body>
<div class="img">
	<jsp:include page="/header.jsp">
		<jsp:param value="4" name="flag"/>
	</jsp:include> 
		

			
				<c:if test="${!empty msg }">
					<div class="alert alert-success">${msg }</div>
				</c:if>
				<c:if test="${!empty failMsg }">
					<div class="alert alert-danger">${failMsg }</div>
				</c:if>
				<div class="bt" >个人中心</div>
				<div class="geren1"> 
						
						<form action="${pageContext.request.contextPath }/user_changeaddress" method="post">
						<div class="xbt" >收货信息</div>
						<div class="layui-form-item">
		    <label class="layui-form-label" style="color:white;">收货人:</label>
		    <div class="layui-input-block" style="width: 300px;">
		      <input type="text" name="name"  placeholder="请输入收货" class="layui-input" value="${user.name }">
		    </div>
		  </div>
						<div class="layui-form-item">
						<label class="layui-form-label" style="color:white;">收货电话:</label>
		    <div class="layui-input-block" style="width: 300px;">
		      <input type="text" name="phone"  placeholder="请输入收货电话" class="layui-input" value="${user.phone }">
		    </div>
		  </div>
						<div class="layui-form-item">
						<label class="layui-form-label" style="color:white;">收货地址:</label>
		    <div class="layui-input-block" style="width: 300px; ">
		      <input type="text" name="address"  placeholder="请输入收货地址" class="layui-input" value="${user.address }">
		    </div>
		  </div>
						<div class="layui-form-item">
		    <div class="layui-input-block">
		      <button class="layui-btn" style="margin-top:10px; margin-left:80px;">提交</button>
		    </div>
		  </div>
						</form>
				</div>
				<div class="geren">
						<form action="${pageContext.request.contextPath }/user_changepwd" method="post"> 
						<div class="xbt">安全信息</div>
						<div style="color:white; float:left; margin-top:-107px;">
						<div class="layui-form-item">
						<label class="layui-form-label" style="color:white;">原密码:</label>
					    <div class="layui-input-block" style="width: 300px;">
					      <input type="text" name="password"  placeholder="请输入原密码" class="layui-input" required  lay-verify="required">
					    </div>
					  </div>
						<div class="layui-form-item">
						<label class="layui-form-label" style="color:white;">新密码:</label>
					    <div class="layui-input-block" style="width: 300px;">
					      <input type="text" name="newPassword"  placeholder="请输入新密码" class="layui-input" required  lay-verify="required">
					    </div>
					  </div>
						<div class="layui-form-item">
					    <div class="layui-input-block">
					    <button class="layui-btn" style=" margin-left:80px;">提交</button>
					    </div>
		    			</div>
		    			</div>
						</form>
					
			</div>
			</div>
</body>
</html>