package com.example.agent;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class NewsFetcher {

    public static String getLatestNews(String stockName) {
        try {
            // สั่งให้ค้นหาข่าวจาก Google News (ใช้คำว่า "หุ้น + ชื่อหุ้น")
            String searchUrl = "https://news.google.com/rss/search?q=หุ้น+" + stockName + "&hl=th&gl=TH&ceid=TH:th";

            // Jsoup จะวิ่งไปโหลดหน้าเว็บนั้นมา
            Document doc = Jsoup.connect(searchUrl).get();
            Elements items = doc.select("item"); // ดึงหัวข้อข่าวทั้งหมดมา

            StringBuilder newsData = new StringBuilder();
            int count = 0;

            // คัดเอาแค่ 3 ข่าวล่าสุด
            for (Element item : items) {
                if (count >= 3) break;
                String title = item.select("title").text();
                newsData.append("- ").append(title).append("\n");
                count++;
            }

            if (newsData.length() == 0) return "ไม่มีข่าวสดใหม่ในตอนนี้ครับ";
            return newsData.toString();

        } catch (Exception e) {
            return "ระบบดึงข่าวขัดข้องครับ";
        }
    }
}