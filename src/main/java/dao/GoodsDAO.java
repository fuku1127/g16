package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Goods;

public class GoodsDAO {
	/**
	 * テーブルの中から、すべてのレコードを返すメソッド
	 * @return リスト
	 */
	public List<Goods> get() {
		List<Goods> list = new ArrayList<>();
		
		DBManager manager = DBManager.getInstance();
		try(Connection cn = manager.getConnection()) {
			String sql = "SELECT * FROM goods ORDER BY goodscode";
			
			PreparedStatement stmt = cn.prepareStatement(sql);	
			ResultSet rs = stmt.executeQuery();
		
			while(rs.next()) {
				list.add(rs2model(rs));
			}
		} catch(SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
	
	/**
	 * ResultSetの行データをモデルの形に変えるメソッド
	 * @param rs 変換前のデータ
	 * @return 変換後のデータ
	 */
	private Goods rs2model(ResultSet rs) throws SQLException {
		int id = rs.getInt("id");
		String code = rs.getString("goodscode");
		String name = rs.getString("goodsname");
		int price = rs.getInt("price");
		int stock = rs.getInt("stock");
		String image = rs.getString("image");
		
		return new Goods(id,code,name,price,stock,image);
	}
	
	public List<Goods> search(String keyword) {
		List<Goods> list = new ArrayList<>();
		
		DBManager manager = DBManager.getInstance();
		try(Connection cn = manager.getConnection()) {
			String sql = "SELECT * FROM goods WHERE goodsname LIKE ? ORDER BY goodscode";
			
			PreparedStatement stmt = cn.prepareStatement(sql);
			
			stmt.setString(1, "%" + keyword + "%");
			
			ResultSet rs = stmt.executeQuery();
			
			while (rs.next()) {
				list.add(rs2model(rs));
			}
			
		} catch(SQLException e) {
			e.printStackTrace();
		}
		
		return list;
	}
	
	/**
	 * テーブルの中から、主キーがidであるレコードを返すメソッド
	 * @param id 主キーの値
	 * @return レコード
	 */
	public Goods get(int id ) {
		Goods goods = null;
		
		DBManager manager = DBManager.getInstance();
		try(Connection cn = manager.getConnection()) {
			String sql = "SELECT * FROM goods WHERE id = ?";
			PreparedStatement stmt = cn.prepareStatement(sql);
			
			stmt.setInt(1, id);
			
			ResultSet rs = stmt.executeQuery();
			
			if (rs.next()) {
				goods = rs2model(rs);
			}
			
		} catch(SQLException e) {
			e.printStackTrace();
		}
		
		return goods;
	}
}
