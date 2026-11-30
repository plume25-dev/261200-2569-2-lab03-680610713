Lab 03
1. How and Where to Store Data
   class Character: เก็บสถานะของตัวละคร ได้แก่ level, hp, mana, baseRunSpeed (r) และอุปกรณ์ที่สวมอยู่ sword และ shield (null = ไม่ได้สวม)
   class Sword: เก็บ level และ baseDamage (d)
   class Shield: เก็บ level และ baseDefense (s)
   field ทุกตัวเป็น private แก้ค่าได้ผ่าน method เท่านั้น
   ไม่เก็บ max HP, max mana, ดาเมจ และความเร็ว เป็น field เพราะคำนวณจากเลเวลได้เสมอ จะได้ไม่มีค่าที่ไม่ตรงกัน
2. What Operations are Needed
   Sword & Shield:
   levelUp(): อัปเลเวลอุปกรณ์ทีละ 1
   getLevel(): คืนค่าเลเวล
   damage() / defense(): คืนค่าพลังโจมตี / พลังป้องกัน
   runSpeedReduction(double r): คืนค่าความเร็วที่ลดลงเมื่อผู้ถือมีความเร็วพื้นฐาน r
   Character:
   การจัดการอุปกรณ์: equipSword(), unequipSword(), equipShield(), unequipShield() (แชร์ object เดิม ไม่ copy เพราะเป็นอุปกรณ์ชิ้นเดียวกัน)
   การต่อสู้และการเติบโต: levelUp() (เพิ่มเลเวลและเติม HP/มานาเต็ม), attackedBy(Sword attacker) (รับดาเมจจากดาบ หักด้วยพลังป้องกันของโล่)
   การอ่านสถานะ: maxHP(), maxMana(), getHP(), getMana(), getLevel(), runSpeed()
3. How and Where to Compute Information
   ใน Sword:
   พลังโจมตี: baseDamage × (1 + 0.1 × level)
   ลดความเร็ว: r × (0.1 + 0.04 × level)
   ใน Shield:
   พลังป้องกัน: baseDefense × (1 + 0.05 × level)
   ลดความเร็ว: r × (0.1 + 0.08 × level)
   ใน Character:
   Max HP & Max Mana: คำนวณใน maxHP() (100 + 10 × level) และ maxMana() (50 + 2 × level)
   ความเร็วสุทธิ: คำนวณใน runSpeed() โดยนำความเร็วสูงสุด r × (0.1 + 0.03 × level) ลบค่าลดความเร็วจาก sword และ shield ที่สวมอยู่ (ต่ำสุด 0) ตัวละครส่งค่า r ให้อุปกรณ์คำนวณเอง เพราะอุปกรณ์ไม่รู้ค่า r
   ดาเมจ: attackedBy() นำพลังโจมตีของดาบลบพลังป้องกันของโล่ (ถ้าสวม) แล้วหักออกจาก hp (ดาเมจและ HP ต่ำสุด 0)
