package com.sikiedu.servelt;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.sql.Timestamp;
import java.util.Date;
import java.util.UUID;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.beanutils.BeanUtils;

import com.sikiedu.model.Order;
import com.sikiedu.model.User;
import com.sikiedu.service.OrderService;
import com.sikiedu.utils.UUIDGenerator;

/**
 * Servlet implementation class OrderConfirmServlet
 */
@WebServlet("/order_confirm")
public class OrderConfirmServlet extends HttpServlet {
	
	private OrderService oService = new OrderService();

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Order o = (Order) request.getSession().getAttribute("order");
		try {
			BeanUtils.copyProperties(o, request.getParameterMap());
		} catch (IllegalAccessException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Date date = new Date();     
		o.setDatetime(new Timestamp(date.getTime()));
		o.setStatus(2);
		o.setUser((User) request.getSession().getAttribute("user"));
		o.setId(UUIDGenerator.getUUID().hashCode());
		
		System.out.println(o.getId()+o.getName());
		HttpSession session = request.getSession();
		session.setAttribute("o", o);
		request.setAttribute("o", o);
		//request.getSession().removeAttribute("order");
		request.getRequestDispatcher("/payindex.jsp").forward(request, response);
		//oService.addOrder(o);
		//request.setAttribute("msg", "订单支付成功！");
		//request.getRequestDispatcher("/order_success.jsp").forward(request, response);
	}

}
