# 📈 AI Trading Assistant (Discord Bot)

บอทผู้ช่วยเทรดหุ้นอัจฉริยะบน Discord ที่ผสานพลังของ **Gemini AI** เพื่อให้คำแนะนำ วิเคราะห์หุ้น และแจ้งเตือนความเคลื่อนไหวของตลาดแบบ Real-time โดยทำงานอัตโนมัติ 24 ชั่วโมง

## ✨ ฟีเจอร์หลัก (Features)
1. **Interactive AI Chat:** โต้ตอบและให้ข้อมูลพื้นฐานของบริษัท (เจ้าของ, ธุรกิจ, แนวโน้ม) รวมถึงแก้ไขการสะกดชื่อหุ้นที่ผิดให้อัตโนมัติ
2. **Persistent Memory:** มีระบบสมุดจดจำโปรไฟล์ผู้ใช้แต่ละคน (หุ้นเป้าหมาย, สไตล์การลงทุน) แบบถาวรผ่านฐานข้อมูลฝังตัว
3. **Real-time News Summarization:** ระบบดึงข้อมูลพาดหัวข่าวล่าสุดจาก Google News และให้ AI สรุปใจความสำคัญแบบอ่านง่าย
4. **Proactive Market Alerts:** ระบบ "สายตรวจ" ทำงานเบื้องหลัง คอยเช็คราคาหุ้นทุกๆ 15 นาที หากตรวจพบราคาสวิงแรง (ขึ้น/ลงเกิน 3%) บอทจะทักแชทแจ้งเตือนด่วน พร้อมบทวิเคราะห์แนวรับ-แนวต้านอัตโนมัติ

## 🛠️ เทคโนโลยีที่ใช้ (Tech Stack)
- **Language:** Java
- **AI Brain:** Google Gemini API
- **Bot Framework:** Discord JDA
- **Database:** DuckDB (SQL)
- **Data Scraping:** Jsoup (Google News RSS)
- **Market Data:** Yahoo Finance API

## 🙏 Credits & Acknowledgement
ขอขอบคุณโครงสร้างโปรเจกต์เริ่มต้นจาก ADK (Agent Development Kit) ที่เป็นแนวทางในการพัฒนาต่อยอดโปรเจกต์นี้ให้สมบูรณ์แบบ