# README

Created by: Phapawarin Namuangrak
Created time: December 5, 2026 1:44 PM
Last edited by: Sirirat Chaichana
Last updated time: December 5, 2026 2:28 PM

# Lab3\_configuration

โครงการ Fizz Buzz พัฒนาด้วยภาษา Java ตามกระบวนการ Test-Driven Development โดยใช้ JUnit สำหรับ Unit testing
เป็นงานในรายวิชา CP353004 Software Engineering ปีการศึกษา 2/2569                         กิจกรรมที่ 3.3 Working with collaborators
ผู้สอน: ผศ. ดร. ชิตสุธา สุ่มเล็ก วิทยาลัยการคอมพิวเตอร์ มหาวิทยาลัยขอนแก่น

## โจทย์

โปรแกรมแสดงผลตัวเลขจำนวนเต็ม 1-100 โดยมีเงื่อนไข ดังนี้

1. ตัวเลขที่เป็นผลคูณของ 3 แสดงผลเป็น `Fizz`
2. ตัวเลขที่เป็นผลคูณของ 5 แสดงผลเป็น `Buzz`
3. ตัวเลขที่เป็นผลคูณของทั้ง 3 และ 5 แสดงผลเป็น `FizzBuzz`
4. ตัวเลขอื่นแสดงผลเป็นตัวเลขนั้น

ผลลัพธ์การรัน

* Result

&#x20;   ```jsx
    1
    2
    Fizz
    4
    Buzz
    Fizz
    7
    8
    Fizz
    Buzz
    11
    Fizz
    13
    14
    FizzBuzz
    16
    17
    Fizz
    19
    Buzz
    Fizz
    22
    23
    Fizz
    Buzz
    26
    Fizz
    28
    29
    FizzBuzz
    31
    32
    Fizz
    34
    Buzz
    Fizz
    37
    38
    Fizz
    Buzz
    41
    Fizz
    43
    44
    FizzBuzz
    46
    47
    Fizz
    49
    Buzz
    Fizz
    52
    53
    Fizz
    Buzz
    56
    Fizz
    58
    59
    FizzBuzz
    61
    62
    Fizz
    64
    Buzz
    Fizz
    67
    68
    Fizz
    Buzz
    71
    Fizz
    73
    74
    FizzBuzz
    76
    77
    Fizz
    79
    Buzz
    Fizz
    82
    83
    Fizz
    Buzz
    86
    Fizz
    88
    89
    FizzBuzz
    91
    92
    Fizz
    94
    Buzz
    Fizz
    97
    98
    Fizz
    Buzz
    ```



## สมาชิกในทีม

|ลำดับ|ชื่อ-นามสกุล|รหัสนักศึกษา|GitHub Username|บทบาท|ชื่อ Branch|อีเมล|
|-|-|-|-|-|-|-|
|1|นางสาวณัฐนันทน์ บุษดี|673380037-1|(username)|Coder, Refactorer|[Natthanan\_0371](https://github.com/wiseza/Lab3_configuration/tree/Natthanan_0371)|[natthanan.bo@kkumail.com](mailto:natthanan.bo@kkumail.com)|
|2|นางสาววิภาวี ฤทธิหาญ|673380514-3|(username)|Coder, Refactorer|[wiphawi\_5143](https://github.com/wiseza/Lab3_configuration/tree/wiphawi_5143)|[wiphawi\_ri@kkumail.com](mailto:wiphawi_ri@kkumail.com)|
|3|นางสาวศิริรัตน์ ชัยชนะ|673380060-6|siriratchai-cyber|Tester, Refactorer|[Sirirat\_0606](https://github.com/wiseza/Lab3_configuration/tree/Sirirat_0606)|[sirirat.chai@kkumail.com](mailto:sirirat.chai@kkumail.com)|
|4|นางสาวปภาวรินทร์ นาเมืองรักษ์|673380275-5|LynxelSins|Tester, Refactorer|[Phapawarin\_2755](https://github.com/wiseza/Lab3_configuration/tree/Phapawarin_2755)|[phapawarin.n@kkumail.com](mailto:phapawarin.n@kkumail.com)|

รายละเอียดการทำงานร่วมกันของทีมอยู่ที่ [AboutMyTeam/TeamWorkflow.md](https://claude.ai/chat/AboutMyTeam/TeamWorkflow.md)

## โครงสร้างโฟลเดอร์

```
Lab3\_configuration/

├── .gitignore

├── README.md

├── AboutMyTeam/

│   └── TeamWorkflow.md

└── Project/

&#x20;   └── FizzBuzz/

&#x20;       ├── Buzz.java

&#x20;       ├── Fizz.java

&#x20;       ├── FizzBuzz.java

&#x20;       ├── Main.java

&#x20;       ├── FizzTest.java        (Tester 1)

&#x20;       ├── BuzzTest.java        (Tester 1)

&#x20;       ├── FizzBuzzTest.java    (Tester 1)

&#x20;       └── MainTest.java        (Tester 2)

```

* `AboutMyTeam` เก็บข้อมูลสมาชิกและกระบวนการทำงานของทีม
* `Project` เก็บซอร์สโค้ดทั้งหมดของโปรแกรม

## กติกาการทำงานด้วย Git

* สมาชิกแต่ละคนทำงานบน Branch ของตนเองเท่านั้น ตั้งชื่อด้วยชื่อจริงตามด้วยรหัส 4 ตัวท้าย เช่น `Somsri\_1234`
* ไม่ commit ตรงบน `main`
* เมื่อมั่นใจว่างานถูกต้องและ test ผ่านทั้งหมดแล้ว จึง Merge เข้า `main`
* หากเกิด Conflict ให้แก้ไขร่วมกันในทีม

## 

