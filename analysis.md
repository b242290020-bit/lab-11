# analysis.md

Энэ файлд `logs/app.log` дээр ажиллах командууд болон жишиг гаралтыг нэгтгэлээ.

## 1. Бүх ERROR мөрийг шүүх

```bash
grep "ERROR" logs/app.log
```

Жишиг гаралт:

```text
2026-04-15 10:02:18 [main] ERROR BankAccount:43 - Зарлага цуцлагдлаа: 5000.0 дүн нь одоогийн үлдэгдэл 1130.0-ээс их байна
```

## 2. Лог урсгалыг real-time харах

```bash
tail -f logs/app.log
```

Жишиг урсгал:

```text
2026-04-15 10:02:12 [main] INFO  Main:10 - Lab11 logging demo эхэллээ
2026-04-15 10:02:12 [main] FATAL Main:31 - Критик тохиргоо дутуу байна: BANK_REGION environment variable тохируулагдаагүй
2026-04-15 10:02:13 [main] TRACE BankAccount:11 - BankAccount() руу орж байна. initialBalance=1000.0
2026-04-15 10:02:13 [main] INFO  BankAccount:18 - Банкны данс үүслээ. Үлдэгдэл=1000.0
2026-04-15 10:02:14 [main] INFO  BankAccount:31 - 250.0 төгрөгийн орлого хийгдлээ. Шинэ үлдэгдэл=1250.0
2026-04-15 10:02:16 [main] WARN  BankAccount:23 - Буруу орлого хийх оролдлого: -50.0 дүн 0-ээс их байх ёстой
2026-04-15 10:02:18 [main] ERROR BankAccount:43 - Зарлага цуцлагдлаа: 5000.0 дүн нь одоогийн үлдэгдэл 1130.0-ээс их байна
2026-04-15 10:02:20 [main] WARN  Customer:24 - customer=S***a дээр email null эсвэл хоосон байна. UNKNOWN буцаана
```

## 3. WARN мөрүүдийг урсгалаас шүүх

```bash
tail -f logs/app.log | grep "WARN"
```

Жишиг гаралт:

```text
2026-04-15 10:02:16 [main] WARN  BankAccount:23 - Буруу орлого хийх оролдлого: -50.0 дүн 0-ээс их байх ёстой
2026-04-15 10:02:20 [main] WARN  Customer:24 - customer=S***a дээр email null эсвэл хоосон байна. UNKNOWN буцаана
2026-04-15 10:02:21 [main] WARN  Customer:31 - customer=B***d дээр email буруу форматтай байна: in***
```

## 4. Log level-ийн баганыг тоолох

```bash
awk '{print $4}' logs/app.log | sort | uniq -c
```

Жишиг гаралт:

```text
      7 DEBUG
      1 ERROR
      1 FATAL
      6 INFO
      6 TRACE
      3 WARN
```

Тайлбар: энэ pattern дээр 4 дэх багана нь level байна. Хэрэв өөр layout ашиглавал баганын индекс өөрчлөгдөж болно.

## 5. Тодорхой цагийн мөрүүдийг шүүх

```bash
grep "2026-04-15 10:" logs/app.log
```

Жишиг гаралт:

```text
2026-04-15 10:02:12 [main] INFO  Main:10 - Lab11 logging demo эхэллээ
2026-04-15 10:02:12 [main] FATAL Main:31 - Критик тохиргоо дутуу байна: BANK_REGION environment variable тохируулагдаагүй
2026-04-15 10:02:13 [main] INFO  BankAccount:18 - Банкны данс үүслээ. Үлдэгдэл=1000.0
2026-04-15 10:02:14 [main] DEBUG BankAccount:30 - Орлого хийсний дараах үлдэгдэл: 1250.0
2026-04-15 10:02:20 [main] WARN  Customer:24 - customer=S***a дээр email null эсвэл хоосон байна. UNKNOWN буцаана
```

## 6. `tail -f` яагаад debug-д илүү хэрэгтэй вэ

`tail -f` нь ажиллаж байгаа программын логийг яг нэмэгдэж буй дарааллаар нь шууд харуулдаг тул алдаа хэдийд, ямар үйлдлийн дараа гарч байгааг амархан олж чадна. `cat` нь зөвхөн тухайн мөчийн бүх агуулгыг нэг удаа үзүүлдэг, `less` нь хайлт хийхэд сайн ч real-time урсгал ажиглахад төвөгтэй. Тиймээс runtime зан үйлийг ажиглах debug ажилд `tail -f` хамгийн тохиромжтой.

## 7. Customer debug-ийн өмнөх ба дараах байдал

Өмнө:

```java
public String getDomain() {
    return email.substring(email.indexOf("@") + 1).toUpperCase();
}
```

Асуудал:

- `email == null` үед `NullPointerException`
- `email` буруу форматтай үед буруу үр дүн
- Алдаа хаанаас гарсныг логгүй тул хурдан тогтоох боломжгүй

Дараа:

- `TRACE`, `DEBUG`, `WARN`, `INFO` лог нэмсэн
- `null`, `blank`, `@` тэмдэггүй нөхцөлд `UNKNOWN` буцаадаг болсон
- Имэйл болон хэрэглэгчийн нэрийг маскалж логлодог болсон
