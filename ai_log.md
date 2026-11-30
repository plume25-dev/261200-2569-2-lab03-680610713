# AI Usage Log — Lab 03 (Representation Choices for Objects)

- **AI ที่ใช้:** Claude (claude.ai) โดย Anthropic
- **วันที่ใช้:** จันทร์ 30 พฤศจิกายน 2569 (2026-11-30) ช่วงประมาณ 16:00–21:15 น.

## สิ่งที่สั่ง/ถาม AI (เรียงตามลำดับ)

| # | สิ่งที่ถาม/สั่ง | AI ช่วยอะไร |
|---|---|---|
| 1 | อัปโหลดสไลด์ lec03 แล้วถามว่า "แลปให้ทำอะไร ยังไง เริ่มยังไง" | สรุปโจทย์ RPG character, สูตรที่ให้มา และแนวทางแบ่งคลาส |
| 2 | "มันต้องส่งอะไรบ้าง" | บอกว่าสไลด์ไม่ได้ระบุรายละเอียด แนะนำให้เช็กหน้า Gradescope |
| 3 | "สอนทำไปเรื่อยๆ ได้ไหม ตั้งแต่เนื้อหาเลย" | สอนเนื้อหา modularity, encapsulation, access modifier, aliasing แล้วให้คำถามท้ายขั้น |
| 4 | ตอบคำถามเอง (ทำไม field ควรเป็น private, ควรเก็บข้อมูลอะไรบ้าง) | ตรวจคำตอบและอธิบายการจัดข้อมูลเป็นคลาส Sword / Shield / Character |
| 5 | เขียนโค้ดเองทีละส่วนแล้วส่งให้ตรวจ: constructor, `levelUp`, `getLevel`, `defense`, field ของ Character, `equip/unequip`, `runSpeed`, `getHP/getMana`, `attackedBy` | ชี้จุดผิด (ชื่อ constructor ตัวพิมพ์เล็ก, ใช้ `baseDamage` ใน Shield, พิมพ์ `๕` แทน `*`, เรียก method ที่ยังไม่มี) และเฉลยบางส่วนที่ติด (`levelUp` ของ Character, `runSpeedReduction(r)`, ช่องว่างใน `attackedBy`) |
| 6 | "ขอรวมโค้ดให้หน่อย" | รวมโค้ดเป็น 4 ไฟล์ (`Sword`, `Shield`, `Character`, `Lab03`) พร้อม comment และ `main` สำหรับทดสอบ |
| 7 | ส่งภาพหน้าจอ IntelliJ ถามว่า "กดรันยังไง" | แนะนำให้แยกไฟล์ตามชื่อคลาส ตั้ง content root, compiler output path และ Project SDK (JDK 25) |
| 8 | ขอคำสั่ง git push และให้ช่วยร่าง AI log นี้ | ให้คำสั่ง git และร่างไฟล์นี้ |

## สิ่งที่ทำเอง
- ตอบคำถามเชิงแนวคิดในขั้นแรก
- เขียน field, constructor, getter, `equipSword/unequipSword/equipShield/unequipShield` และโครง `runSpeed` / `attackedBy` เอง
- เลือกสมมติฐานเอง: เลเวลอัปแล้วเติม HP/มานาเต็ม
- รันทดสอบใน IntelliJ ได้ผล 110.0, 13.0, 22.0, 88.0, 76.5, 0.0, 120.0 ตรงกับที่คำนวณด้วยมือ
