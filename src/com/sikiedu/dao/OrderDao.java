package com.sikiedu.dao;

import java.math.BigInteger; 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.sql.DataSource;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanListHandler;
import org.apache.commons.dbutils.handlers.ScalarHandler;

import com.mchange.v2.c3p0.ComboPooledDataSource;
import com.sikiedu.model.Goods;
import com.sikiedu.model.Order;
import com.sikiedu.model.OrderItem;
import com.sikiedu.utils.DBUtil;

public class OrderDao {
	public void insertOrder(Connection con,Order order) throws SQLException {
		QueryRunner r = new QueryRunner();
		String sql = "insert into `order`(total,amount,status,paytype,name,phone,address,datetime,user_id) values(?,?,?,?,?,?,?,?,?)";
		r.update(con,sql,
				order.getTotal(),order.getAmount(),order.getStatus(),
				order.getPaytype(),order.getName(),order.getPhone(),
				order.getAddress(),order.getDatetime(),order.getUser().getId() );
	}
	
	//查询到最后一条数据的ID
	public int getLastInsertId(Connection con) throws SQLException {
		QueryRunner r = new QueryRunner();
		String sql = "select last_insert_id()";
		BigInteger bi = r.query(con, sql,new ScalarHandler<BigInteger>());
		return Integer.parseInt(bi.toString());
	}
	public void insertOrderItem(Connection con,OrderItem item) throws SQLException {
		QueryRunner r = new QueryRunner();
		String sql ="insert into orderitem(price,amount,goods_id,order_id) values(?,?,?,?)";
		r.update(con,sql,item.getPrice(),item.getAmount(),item.getGoods().getId(),item.getOrder().getId());
		
		DataSource ds  = new ComboPooledDataSource();
		Connection conn;
		try {
			int q = item.getGoods().getId();
			conn = ds.getConnection();
			String sql1 = "SELECT * from goods WHERE id=?";
			PreparedStatement statement =conn.prepareStatement(sql1);
			statement.setInt(1, q);
			ResultSet rs = statement.executeQuery();
			List<Integer>list=new ArrayList<Integer>();
			while(rs.next()) {
				List<Integer>list2=new ArrayList<Integer>();
				list2.add(rs.getInt("id"));
				list2.add(rs.getInt("xiaoNum")+1);
				list.addAll(list2);
			}
			
			int i=list.get(0);
			int x=list.get(1);
			String sql2 = "update goods set xiaoNum=? where id=?";
			r.update(con,sql2,x,i);
			
			Connection conn3= ds.getConnection();
			String sql3 = "SELECT * from stock WHERE goods_id=?";
			PreparedStatement statement3 =conn3.prepareStatement(sql3);
			statement3.setInt(1, i);
			ResultSet rs3 = statement3.executeQuery();
			List<Integer>list3=new ArrayList<Integer>();
			while(rs3.next()) {
				List<Integer>list4=new ArrayList<Integer>();
				list4.add(rs3.getInt("number")-1);
				list3.addAll(list4);
			}
			int sum = list3.get(0);
			
			String sql4 = "update stock set number=? where goods_id=?";
			r.update(con,sql4,sum,i);
			rs.close();
			statement.close();
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
		}
	}
	
	public List<Order> selectAll(int userid) throws SQLException {
		QueryRunner r = new QueryRunner(DBUtil.getDataSource());
		String sql = "select * from `order` where user_id=? order by datetime desc";
		return r.query(sql, new BeanListHandler<Order>(Order.class),userid);
	}
	public List<OrderItem> selectAllItem(int orderid) throws SQLException{
		QueryRunner r = new QueryRunner(DBUtil.getDataSource());
		String sql = "select i.id,i.price,i.amount,g.name from orderitem i,goods g where order_id=? and i.goods_id=g.id";
		return r.query(sql, new BeanListHandler<OrderItem>(OrderItem.class),orderid);
	}
	public int getOrderCount(int status) throws SQLException {
		QueryRunner r = new QueryRunner(DBUtil.getDataSource());
		String sql = "";
		if(status==0) {
			sql = "select count(*) from `order`";
			return r.query(sql, new ScalarHandler<Long>()).intValue();
		}else {
			sql = "select count(*) from `order` where status=?";
			return r.query(sql, new ScalarHandler<Long>(),status).intValue();
		}
	}
	public List<Order> selectOrderList(int status, int pageNo, int pageSize) throws SQLException {
		QueryRunner r = new QueryRunner(DBUtil.getDataSource());
		if(status==0) {
			String sql = "select o.id,o.total,o.amount,o.status,o.paytype,o.name,o.phone,o.address,o.datetime,u.username from `order` o,user u where o.user_id=u.id order by o.datetime desc limit ?,?";
			return r.query(sql, new BeanListHandler<Order>(Order.class), (pageNo-1)*pageSize,pageSize );
		}else {
			String sql = "select o.id,o.total,o.amount,o.status,o.paytype,o.name,o.phone,o.address,o.datetime,u.username from `order` o,user u where o.user_id=u.id and o.status=? order by o.datetime desc limit ?,?";
			return r.query(sql, new BeanListHandler<Order>(Order.class),status, (pageNo-1)*pageSize,pageSize );
		}
	}
	public void updateStatus(int id,int status) throws SQLException {
		QueryRunner r = new QueryRunner(DBUtil.getDataSource());
		String sql ="update order set status=? where id =?";
		r.update(sql,status,id);
	}
	public void deleteOrder(Connection con ,int id) throws SQLException {
		QueryRunner r = new QueryRunner();
		String sql ="delete from `order` where id = ?";
		r.update(con,sql,id);
	}
	public void deleteOrderItem(Connection con ,int id) throws SQLException {
		QueryRunner r = new QueryRunner();
		String sql ="delete from orderitem where order_id=?";
		r.update(con,sql,id);
	}
}
