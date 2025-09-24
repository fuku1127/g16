package model;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import dao.GoodsDAO;
import jakarta.servlet.ServletContext;

public class ListLogic {
	public List<Goods> get(ServletContext app) {
		List<Goods> list = new ArrayList<>();
		
		InputStream is = app.getResourceAsStream("/WEB-INF/goods.txt");
        if (is != null) {
            try (BufferedReader br = new BufferedReader(new InputStreamReader(is, "UTF-8"))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length == 5) {
                        try {
                            String goodsCode = parts[0];
                    		String goodsName = parts[1];
                    		int price = Integer.parseInt(parts[2]);
                    		int stock = Integer.parseInt(parts[3]);
                    		String image = parts[4];
                            list.add(new Goods(goodsCode, goodsName, price, stock, image));
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                        }
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return list;
	}
	
	public List<Goods> search(ServletContext app, String keyword) {
		List<Goods> list = get(app);
		List<Goods> newlist = new ArrayList<>();
		
		if (keyword != null) {
			for (Goods g : list) {
				if (g.getGoodsName().contains(keyword)) {
					newlist.add(g);
				}
			}
		}
		
		return newlist;
	}
	
	public List<Goods> get() {
		GoodsDAO dao = new GoodsDAO();
		List<Goods> goodsList = dao.get();
		return goodsList;
	}
	
	public List<Goods> search(String keyword) {
		GoodsDAO dao = new GoodsDAO();
		List<Goods> goodsList = dao.search(keyword);
		
		return goodsList;
	}
	
	public Goods get(int id) {
		GoodsDAO dao = new GoodsDAO();
		Goods goods = dao.get(id);
		return goods;
	}
}
