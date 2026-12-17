# Lesson 11: Problems 2: 'Report Exporter'

**Principles:** OCP and DIP

---

## The Situation

A report has to be exported in different **formats** and sent to different **destinations**. Any format should work with any destination.

**The report:** title `Monthly Sales`

| Item | Amount |
|------|--------|
| Laptops | 1200.0 |
| Phones | 800.5 |
| Tablets | 450.0 |

**Formats:**
- **Plain text:** the title on the first line, then one `Name: amount` line per item
- **CSV:** a header line `Item,Amount`, then one `Name,amount` line per item (no title)

**Destinations:**
- **Console:** prints the text
- **Memory:** keeps the text in a `String` and returns it from `getContent()`

---

## Your Task

Build it with an **exporter** class that takes a report and exports it.

**Rules:**
- Formats and destinations are **interfaces** with separate classes
- The exporter gets its format and destination through its **constructor**
- The exporter must not mention any specific format or destination class
- No `if / else if` on a format or destination name

The rest of the structure is your call.

---

## In Your `main`

- Export the report as plain text to the console
- Export the report as CSV to the memory destination, then **print** what `getContent()` returns

**Expected output:**
```
Monthly Sales
Laptops: 1200.0
Phones: 800.5
Tablets: 450.0
Item,Amount
Laptops,1200.0
Phones,800.5
Tablets,450.0
```

---

## Pass Criteria

- Compiles and runs with the output above
- The exporter depends only on interfaces and gets both through its constructor

---

## My Notes

*(Write anything you want to remember about this problem here)*