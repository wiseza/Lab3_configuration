# TeamWorkflow

Created by: Sirirat Chaichana
Created time: December 5, 2026 1:44 PM
Last edited by: Phapawarin Namuangrak
Last updated time: December 5, 2026 2:11 PM

# Background

# Team Workflow

เรื่อง: Fizz Buzz (Java + JUnit, พัฒนาตามกระบวนการ TDD)
วิชา: CP353004 Software Engineering ปีการศึกษา 2/2569

## สมาชิกในทีม

| ลำดับ | ชื่อ-นามสกุล | รหัสนักศึกษา | GitHub Username | บทบาท | ชื่อ Branch |           อีเมล |
| --- | --- | --- | --- | --- | --- | --- |
| 1 | นางสาวณัฐนันทน์ บุษดี	 | 673380037-1 | (username) | Coder, Refactorer | [Natthanan_0371](https://github.com/wiseza/Lab3_configuration/tree/Natthanan_0371) | [natthanan.bo@kkumail.com](mailto:natthanan.bo@kkumail.com) |
| 2 | นางสาววิภาวี ฤทธิหาญ | 673380514-3   | (username) | Coder, Refactorer | [wiphawi_5143](https://github.com/wiseza/Lab3_configuration/tree/wiphawi_5143) | [wiphawi_ri@kkumail.com](mailto:wiphawi_ri@kkumail.com) |
| 3 | นางสาวศิริรัตน์ ชัยชนะ | 673380060-6 | siriratchai-cyber | Tester, Refactorer | [Sirirat_0606](https://github.com/wiseza/Lab3_configuration/tree/Sirirat_0606) | [sirirat.chai@kkumail.com](mailto:sirirat.chai@kkumail.com) |
| 4 | นางสาวปภาวรินทร์ นาเมืองรักษ์ | 673380275-5 | LynxelSins | Tester, Refactorer | [Phapawarin_2755](https://github.com/wiseza/Lab3_configuration/tree/Phapawarin_2755) | [phapawarin.n@kkumail.com](mailto:phapawarin.n@kkumail.com) |

## หน้าที่ของสมาชิก

- **Coder (2 คน):** เขียนโค้ดภาษา Java ของโปรแกรม Fizz Buzz ให้แสดงผลเลข 1-100 ตามเงื่อนไข (ผลคูณของ 3 แสดง Fizz, ผลคูณของ 5 แสดง Buzz, ผลคูณของทั้ง 3 และ 5 แสดง FizzBuzz)
- **Tester (2 คน):** เขียน Unit test ด้วย JUnit ตรวจสอบการทำงานของโค้ดตามเงื่อนไขข้างต้น และรันทดสอบให้ผ่านทั้งหมดก่อนรวมงาน
- **Refactorer (ทุกคน):** สมาชิกทุกคนในทีมร่วมกันทำหน้าที่ Refactor คือปรับปรุงโครงสร้างโค้ดให้อ่านง่ายและลดความซ้ำซ้อน โดยไม่เปลี่ยนผลลัพธ์การทำงาน และต้องรัน test ให้ผ่านทั้งหมดหลังปรับปรุงทุกครั้ง

## กระบวนการทำงานร่วมกันของทีม

1. สมาชิกหนึ่งคนสร้าง Team Repository บน GitHub และเพิ่มสมาชิกที่เหลือเป็น Collaborators
2. เพิ่มคำอธิบายโครงการใน README.md และสร้างโฟลเดอร์ `AboutMyTeam` และ `Project`
3. เพิ่มไฟล์ `TeamWorkflow.md` ในโฟลเดอร์ `AboutMyTeam` พร้อมรายละเอียดสมาชิกและกระบวนการทำงาน
4. สมาชิกแต่ละคนสร้าง Branch ของตนเอง ตั้งชื่อด้วยชื่อจริงตามด้วยรหัส 4 ตัวท้าย เช่น `Somsri_1234`
5. สมาชิกแต่ละคน `git clone` และทำงานบน Branch ของตนเองเท่านั้น ไม่ commit ตรงบน `main`
6. ซอร์สโค้ดทั้งหมดเก็บไว้ในโฟลเดอร์ `Project`
7. ทำตามลำดับ TDD: เขียน test ที่ไม่ผ่าน (Red) → เขียนโค้ดให้ test ผ่าน (Green) → ปรับปรุงโค้ด (Refactor) โดยขั้น Refactor สมาชิกทุกคนในทีมร่วมกันทำ
8. ทุกคนสร้างไฟล์ `About_Author.md` บน Branch ของตนเอง โดยคัดลอกข้อมูลจาก `Startfile.txt` ของกิจกรรม 3.1
9. เมื่อมั่นใจว่างานถูกต้องแล้ว จึง Merge เข้า `main` โดยให้ Coder Merge ก่อน แล้ว Tester ดึงโค้ดล่าสุดจาก `main` (`git pull origin main`) รัน test ให้ผ่าน แล้วจึง Merge
10. ก่อน Push ให้ตรวจสอบและ Commit งานใน Local repository ให้เรียบร้อย แล้ว Push ขึ้น Team Repository
11. หากเกิด Conflict ระหว่าง Merge ให้สมาชิกที่เกี่ยวข้องแก้ไขร่วมกัน แล้ว Commit ผลที่แก้

## ภาพ Branch และ Workflow

![Team Workflow](team_workflow.png)

## โครงสร้างโฟลเดอร์

```
Lab3_configuration/
├── README.md
├── AboutMyTeam/
│   ├── team_workflow.png
│   └── TeamWorkflow.md
├── Project/
│   └── FizzBuzz/
│        ├── FizzBuzz.java
│        ├── FizzBuzzTest.java
│        ├── Fizz.java
│        ├── FizzTest.java
│        ├── Buzz.java
│        ├── BuzzTest.java
│        ├── Main.java
│        └── MainTest.java
└── TestScreenshot
    └── fizz_and_buzz_test.png
```

## **Action Items**

| **#** | **Task** | **Owner** | **Output** |
| --- | --- | --- | --- |
| 1 | Create the repository, add collaborators, enable branch protection | Repository owner (one member) | Team repo on GitHub |
| 2 | Write **`README.md`**, create the folders, add **`TeamWorkflow.md`** | Repository owner | Base structure on **`main`** |
| 3 | Create personal branches and **`About_Author.md`** | All members | 4 branches |
| 4 | Agree on the method signature, JDK and JUnit versions | All members | Shared interface |
| 5 | Write failing tests: number, Fizz, Buzz, FizzBuzz (Red) | Testers (Sirirat, Phapawarin) | **`FizzBuzzTest.java`** |
| 6 | Write code that makes the tests pass (Green) | Coders (Natthanan, Wiphawi) | **`FizzBuzz.java`** |
| 7 | Refactor and re-run all tests | All members | Clean code, all tests passing |
| 8 | Coders merge into **`main`** | Coders | Updated **`main`** |
| 9 | Testers pull **`main`**, run tests, merge | Testers | Final **`main`** |
| 10 | Resolve conflicts and do a final review | Members involved | Stable final version |
