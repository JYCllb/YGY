package com.sikiedu.servelt;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.beanutils.BeanUtils;

import com.sikiedu.model.Order;
import com.sikiedu.service.OrderService;

/**
 * Servlet implementation class OrderConfirmServlet2
 */
@WebServlet("/OrderConfirm")
public class OrderConfirmServlet2 extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private OrderService oService = new OrderService();
    public OrderConfirmServlet2() {
        super();
    }
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		Order o = new Order();
		o =  (Order) session.getAttribute("o");
		oService.addOrder(o);
		request.getSession().removeAttribute("o");
		request.setAttribute("msg", "订单支付成功！");
		request.getRequestDispatcher("/order_list").forward(request, response);
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
