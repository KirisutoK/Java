# 📝 Lesson 12 Quiz — Enums

---

## 📌 Instructions
- Read each question carefully
- Choose the **best answer** from the options provided
- Fill in your answers in the **My Answers** section at the bottom

---

## ❓ Questions

---

### Question 1
What is an enum?

- A) A class that can only have static methods
- B) A special class that represents a fixed set of named constants
- C) An interface that holds constant values
- D) A type of array that cannot be resized

---

### Question 2
What will this code print?

```java
enum Day { MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY }

System.out.println(Day.FRIDAY.ordinal());
```

- A) 5
- B) FRIDAY
- C) 4
- D) 0

---

### Question 3
What happens when this line runs, using the same `Day` enum?

```java
Day d = Day.valueOf("Monday");
```

- A) `d` becomes `MONDAY`
- B) `d` becomes `null`
- C) It does not compile
- D) It throws an `IllegalArgumentException`

---

### Question 4
What is the recommended way to check whether `status` is `CLOSED`?

- A) `status == Status.CLOSED`
- B) `status.name() == "CLOSED"`
- C) `status.ordinal() == "CLOSED"`
- D) `status.equals("CLOSED")`

---

### Question 5
Which `case` label is correct inside `switch (day)`, where `day` is a `Day`?

- A) `case Day.SATURDAY:`
- B) `case "SATURDAY":`
- C) `case SATURDAY:`
- D) `case day.SATURDAY:`

---

### Question 6
What is true about an enum's constructor?

- A) It must be declared `public`
- B) It is always private, even if you don't write `private`
- C) You call it with `new` to create a constant
- D) An enum can not have a constructor

---

### Question 7
Which statement about enums and inheritance is TRUE?

- A) An enum can implement interfaces, but it can not extend a class
- B) An enum can extend a class, but it can not implement interfaces
- C) An enum can both extend a class and implement interfaces
- D) An enum can neither extend a class nor implement interfaces

---

### Question 8
What will this code print?

```java
EnumMap<Day, String> plan = new EnumMap<>(Day.class);
plan.put(Day.WEDNESDAY, "Gym");
plan.put(Day.MONDAY, "Study");
System.out.println(plan);
```

- A) `{WEDNESDAY=Gym, MONDAY=Study}`
- B) `{Gym, Study}`
- C) It throws an exception because `MONDAY` was added after `WEDNESDAY`
- D) `{MONDAY=Study, WEDNESDAY=Gym}`

---

### Question 9
An enum declares this method:

```java
public abstract boolean canClose(boolean ownTicket, boolean resolved);
```

What does this require?

- A) Only the first constant must write a body for `canClose`
- B) Every constant must write its own body for `canClose`
- C) The enum must be declared `abstract`
- D) Nothing, the method is optional for each constant

---

### Question 10
Why should you avoid saving `ordinal()` values in a file or database?

- A) `ordinal()` returns a String, which takes more space
- B) `ordinal()` is only available in Java 17 and later
- C) If the constants are reordered, every saved number changes meaning
- D) `ordinal()` throws an exception for the last constant

---

## ✏️ My Answers

| Question | My Answer |
|----------|-----------|
| 1        | B         |
| 2        | C         |
| 3        | D         |
| 4        | A         |
| 5        | C         |
| 6        | A         |
| 7        | C         |
| 8        | D         |
| 9        | D         |
| 10       | C         |

---

## ✅ Correct Answers
*(Fill this in after receiving feedback from Professor Claude)*

| Question | Correct Answer | Explanation |
|----------|----------------|-------------|
| 1        |       B ✅         |   	A fixed set of named constants          |
| 2        |          C ✅      |      	Positions start at 0, so FRIDAY is 4       |
| 3        |    D ✅            |    	valueOf is case-sensitive; "Monday" matches nothing         |
| 4        |     	A ✅           |       	One object per constant, so == is safe      |
| 5        |    	C ✅            |   	Write the constant without the enum name          |
| 6        |       	B ❌         |   	An enum constructor is always private          |
| 7        |      	A ❌          |    	Enums already extend java.lang.Enum; they can only implement interfaces         |
| 8        |        D ✅        |      	EnumMap keeps declaration order, not insertion order       |
| 9        |     	B ❌           |    	An abstract method forces every constant to write its own body         |
| 10       |     	C ✅           |      	Reordering constants changes every ordinal       |