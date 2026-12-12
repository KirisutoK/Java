# Lesson 11: Practice 4: 'Interface Segregation Principle'

---

## Quick Introduction

**Interface Segregation Principle (ISP)**
- No class should be forced to implement methods it does not need
- Many small, focused interfaces are better than one large interface that tries to do everything

**The warning signs:**
- A class implements a method just to leave it empty
- A class implements a method just to throw `UnsupportedOperationException`
- You add a method to an interface and every implementing class suddenly breaks, even the ones that have nothing to do with it

---

## The Situation

This `Machine` interface assumes every machine can print, scan, and fax. That is true for an all-in-one device, but not for a basic printer.

```java
public interface Machine {
    void print(String document);
    void scan(String document);
    void fax(String document);
}
```

```java
public class AllInOnePrinter implements Machine {
    public void print(String document) { System.out.println("Printing: " + document); }
    public void scan(String document)  { System.out.println("Scanning: " + document); }
    public void fax(String document)   { System.out.println("Faxing: " + document); }
}
```

```java
public class BasicPrinter implements Machine {
    public void print(String document) { System.out.println("Printing: " + document); }
    public void scan(String document)  { throw new UnsupportedOperationException("Basic printer can't scan"); }
    public void fax(String document)   { throw new UnsupportedOperationException("Basic printer can't fax"); }
}
```

`BasicPrinter` is forced to carry two methods it can never honor. Anyone holding a `Machine` can call `fax()` and get a crash.

---

## Your Task

**Part A: Segregate the interface**

- Break `Machine` into **small, focused interfaces**, one per capability
- Rewrite `AllInOnePrinter` and `BasicPrinter` so each implements **only** what it can really do
- Add a third class, `PhotoScanner`, that can **only scan**

**Part B: Use the capabilities**

Write one helper method per capability. Each one must accept the **smallest interface it needs**, not a whole machine:

- one that sends a document to be printed
- one that sends a document to be scanned
- one that sends a document to be faxed

**Rules:**
- No `UnsupportedOperationException` anywhere
- No empty method bodies that exist just to satisfy an interface
- Try passing a `BasicPrinter` to your fax helper. It should be impossible, so the compiler should reject it. Once you've confirmed that, comment that line out and leave a note on why

---

## In Your `main`

- A `BasicPrinter` prints `"Report.pdf"`
- An `AllInOnePrinter` prints `"Report.pdf"`, scans `"Contract.pdf"`, and faxes `"Contract.pdf"`
- A `PhotoScanner` scans `"Photo.png"`
- Use your helper methods for every call, and **print** the output of each

**Expected output** (in this order):
```
Printing: Report.pdf
Printing: Report.pdf
Scanning: Contract.pdf
Faxing: Contract.pdf
Scanning: Photo.png
```

---

## Pass Criteria

- The code compiles and runs with the output above
- Every class implements only the methods it can really perform
- Each helper method accepts the smallest interface it needs
- A `BasicPrinter` can not be passed to the fax helper

---

## My Notes

*(Write anything you want to remember about this practice here)*