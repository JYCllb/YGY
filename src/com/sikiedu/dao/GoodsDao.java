package com.sikiedu.dao;

import java.sql.SQLException; 
import java.util.List;
import java.util.Map;

import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;
import org.apache.commons.dbutils.handlers.MapHandler;
import org.apache.commons.dbutils.handlers.MapListHandler;
import org.apache.commons.dbutils.handlers.ScalarHandler;

import com.sikiedu.model.Goods;
import com.sikiedu.model.Recommend;
import com.sikiedu.utils.DBUtil;

public class GoodsDao {
	
	//热销商品和新品的查询
	public List<Map<String,Object>> getGoodsList(int recommendType) throws SQLException {
		QueryRunner r = new QueryRunner(DBUtil.getDataSource());
		String sql = "select g.id,g.name,g.cover,g.price,t.name typename from recommend r,goods g,type t where type=? and r.goods_id=g.id and g.type_id=t.id";
		return r.query(sql, new MapListHandler(),recommendType);
	}

	//条幅商品的查询
	public Map<String,Object> getScrollGoods() throws SQLException {
		QueryRunner r = new QueryRunner(DBUtil.getDataSource());
		String sql = "select g.id,g.name,g.cover,g.price from recommend r,goods g where type=1 and r.goods_id=g.id";
		return r.query(sql, new MapHandler());
	}
	
	//分页商品的查询
	public List<Goods> selectGoods(int typeId,int pageNo,int pageSize) throws SQLException{
		QueryRunner r = new QueryRunner(DBUtil.getDataSource());
		if(typeId==0) {
			String sql = "select g.id,g.name,g.cover,g.price,type_id from goods g limit ?,?";
			return r.query(sql, new BeanListHandler<Goods>(Goods.class), (pageNo-1)*pageSize,pageSize );
		}else {
			String sql = "select * from goods where type_id=? limit ?,?";

			return r.query(sql, new BeanListHandler<Goods>(Goods.class),typeId, (pageNo-1)*pageSize,pageSize );
		}
	}
	public int getGoodsCount(int typeId) throws SQLException {
		QueryRunner r = new QueryRunner(DBUtil.getDataSource());
		String sql = "";
		if(typeId==0) {
			sql = "select count(*) from goods";
			return r.query(sql, new ScalarHandler<Long>()).intValue();//当我们只获取一个单纯的数据时用ScalarHandler
															//当我们取数据时取到的是int类型的
		}else {
			sql = "select count(*) from goods where type_id=?";
			return r.query(sql, new ScalarHandler<Long>(),typeId).intValue();
		}
	}
	
	
	//热销商品的查询
	public List<Goods> selectGoodsRecommend(int type,int pageNo,int pageSize) throws SQLException {
		QueryRunner r = new QueryRunner(DBUtil.getDataSource());
		String sql = " select g.id,g.name,g.cover,g.image1,g.image2,g.intro,g.price,g.stock_id from goods g,recommend r where g.id=r.goods_id and r.type=? limit ?,?";
		return r.query(sql, new BeanListHandler<Goods>(Goods.class),type,(pageNo-1)*pageSize,pageSize);
	}
	public int selectGoodsRecommendCount(int type) throws SQLException {
		if(type==0)return getGoodsCount(0); 
		QueryRunner r = new QueryRunner(DBUtil.getDataSource());
		String sql = "select count(*) from recommend where type=?";
		return r.query(sql, new ScalarHandler<Long>(),type).intValue();
	}
	
	//商品详情的查询
	public Goods getById(int id) throws SQLException {
		QueryRunner r = new QueryRunner(DBUtil.getDataSource());
		String sql = "select g.id,g.name,g.cover,g.image1,g.image2,g.price,g.intro,g.stock_id,t.id typeid,t.name typename from goods g,type t where g.id = ? and g.type_id=t.id";
		return r.query(sql, new BeanHandler<Goods>(Goods.class),id);
	}

	public int getSearchCount(String keyword) throws SQLException {
		QueryRunner r = new QueryRunner(DBUtil.getDataSource());
		String sql = "select count(*) from goods where name like ?";
		return r.query(sql, new ScalarHandler<Long>(),"%"+keyword+"%").intValue();
	}

	public List<Goods> selectSearchGoods(String keyword, int pageNo, int pageSize) throws SQLException{
		QueryRunner r = new QueryRunner(DBUtil.getDataSource());
		String sql = "select * from goods where name like ? limit ?,?";
		return r.query(sql, new BeanListHandler<Goods>(Goods.class),"%"+keyword+"%",(pageNo-1)*pageSize,pageSize);
	}
	public boolean isScroll(Goods g) throws SQLException {
		return isRecommend(g, 1);
	}
	public boolean isHot(Goods g) throws SQLException {
		return isRecommend(g, 2);
	}
	public boolean isNew(Goods g) throws SQLException {
		return isRecommend(g, 3);
	}
	private boolean isRecommend(Goods g,int type) throws SQLException {
		QueryRunner r = new QueryRunner(DBUtil.getDataSource());
		String sql = "select * from recommend where type=? and goods_id=?";
		Recommend recommend = r.query(sql, new BeanHandler<Recommend>(Recommend.class),type,g.getId());
		if(recommend==null) {
			return false;
		}else {
			return true;
		}
	}
	public void addRecommend(int id,int type) throws SQLException {
		QueryRunner r = new QueryRunner(DBUtil.getDataSource());
		String sql = "insert into recommend(type,goods_id) values(?,?)";
		r.update(sql,type,id);
	}
	public void removeRecommend(int id,int type) throws SQLException {
		QueryRunner r = new QueryRunner(DBUtil.getDataSource());
		String sql = "delete from recommend where type=? and goods_id=?";
		r.update(sql,type,id);
	}
	public void insert(Goods g) throws SQLException {
		QueryRunner r = new QueryRunner(DBUtil.getDataSource());
		String sql = "insert into goods(name,cover,image1,image2,price,intro,stock_id,type_id) values(?,?,?,?,?,?,?,?)";
		r.update(sql,g.getName(),g.getCover(),g.getImage1(),g.getImage2(),g.getPrice(),g.getIntro(),g.getStock_id(),g.getType().getId());
	}
	public void update(Goods g) throws SQLException {
		QueryRunner r = new QueryRunner(DBUtil.getDataSource());
		String sql = "update goods set name=?,cover=?,image1=?,image2=?,price=?,intro=?,stock_id=?,type_id=? where id=?";
		r.update(sql,g.getName(),g.getCover(),g.getImage1(),g.getImage2(),g.getPrice(),g.getIntro(),g.getStock_id(),g.getType().getId(),g.getId());
	}
	public void delete(int id) throws SQLException {
		QueryRunner r = new QueryRunner(DBUtil.getDataSource());
		String sql = "delete from goods where id = ?";
		r.update(sql,id);
	}
}
