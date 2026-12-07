# Lab3_02_Group_Repository

## โจทย์: FizzBuzz (TDD with JUnit)

พัฒนาซอฟต์แวร์ด้วยภาษา Java ตามกระบวนการ **Test-Driven Development (TDD)** โดยใช้ **JUnit** สำหรับการทำ Unit Testing

กำหนดให้โปรแกรมแสดงผลตัวเลขจำนวนเต็ม `1 - 100` โดยมีเงื่อนไขดังต่อไปนี้:
1. เมื่อตัวเลขเป็นผลคูณของ `3` ให้แสดงผลคำว่า `Fizz` แทนตัวเลขนั้น
2. เมื่อตัวเลขเป็นผลคูณของ `5` ให้แสดงผลคำว่า `Buzz` แทนตัวเลขนั้น
3. เมื่อตัวเลขเป็นผลคูณของทั้ง `3` และ `5` ให้แสดงผลคำว่า `FizzBuzz` แทนตัวเลขนั้น

## โครงสร้างโปรเจกต์และการออกแบบ (Architecture)

โปรเจกต์นี้ออกแบบโดยแยกแต่ละเงื่อนไขออกเป็นคลาสย่อยภายใต้ Interface กลาง (`Rule`) เพื่อให้สมาชิกในทีมทั้ง 3 คนสามารถพัฒนาและทำ TDD ควบคู่กันได้โดยไม่เกิด Conflict:

```text
fizzbuzz/
├── pom.xml
├── README.md
└── src/
    ├── main/java/com/example/
    │   ├── Rule.java             # Interface กลางกำหนดรูปแบบกฎ (matches, getOutput)
    │   ├── FizzRule.java         # กฎสำหรับเลขที่หาร 3 ลงตัว -> "Fizz"
    │   ├── BuzzRule.java         # กฎสำหรับเลขที่หาร 5 ลงตัว -> "Buzz"
    │   ├── FizzBuzzRule.java     # กฎสำหรับเลขที่หาร 3 และ 5 ลงตัว -> "FizzBuzz"
    │   ├── FizzBuzzGame.java     # ตัวจัดการลำดับกฎและสร้างผลลัพธ์ตามช่วงตัวเลข
    │   └── Main.java             # จุดเริ่มต้นโปรแกรม แสดงผล 1-100
    └── test/java/com/example/
        ├── FizzRuleTest.java     # Unit Test ทดสอบ FizzRule
        ├── BuzzRuleTest.java     # Unit Test ทดสอบ BuzzRule
        ├── FizzBuzzRuleTest.java # Unit Test ทดสอบ FizzBuzzRule
        └── FizzBuzzGameTest.java # Unit Test ทดสอบการทำงานร่วมกันของทุกกฎ (1-100)
```
## สมาชิกในกลุ่มและการแบ่งหน้าที่รับผิดชอบ (Team & Task Division)

โปรเจกต์นี้แบ่งงานตามรูปแบบ **Rule-based Separation** โดยให้สมาชิกแต่ละคนรับผิดชอบคนละ 1 เงื่อนไข แยก Branch และทำครบทุกขั้นตอนของ **TDD (Red → Green → Refactor)** ในส่วนของตนเองก่อนทำการ Merge เข้า `main`

| สมาชิกในกลุ่ม | รหัสนักศึกษา | Git Branch | ไฟล์ที่รับผิดชอบ (Code & Test) | หน้าที่รับผิดชอบหลัก |
| :--- | :--- | :--- | :--- | :--- |
| **1. นายวิภู หากันได้** | `673380291-7` | `Viphu_2917` | `FizzRule.java`<br>`FizzRuleTest.java` | - ตั้งค่าโครงสร้างโปรเจกต์ Maven, JUnit 5 และ Interface `Rule.java`<br>- เขียน Unit Test และโค้ดสำหรับเงื่อนไขหาร `3` ลงตัว (`"Fizz"`) |
| **2. นายชาคริต ภักมี** | `673380265-8` | `Chakrit_2658` | `BuzzRule.java`<br>`BuzzRuleTest.java` | - เขียน Unit Test และโค้ดสำหรับเงื่อนไขหาร `5` ลงตัว (`"Buzz"`)|
| **3. นายปิยชญานินท์ โทนะพันธ์** | `673380049-4` | `Piyachayanin_0494` | `FizzBuzzRule.java`<br>`FizzBuzzRuleTest.java` | - เขียน Unit Test และโค้ดสำหรับเงื่อนไขหาร `3` และ `5` ลงตัว (`"FizzBuzz"`)|
