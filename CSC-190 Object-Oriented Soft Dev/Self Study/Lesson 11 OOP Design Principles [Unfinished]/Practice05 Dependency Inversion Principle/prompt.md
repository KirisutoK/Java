# Lesson 11: Practice 5: 'Dependency Inversion Principle'

---

## Quick Introduction

**Dependency Inversion Principle (DIP)**
- High-level classes (the ones making decisions) should **not depend on low-level classes** (the ones doing the details)
- **Both** should depend on an **abstraction** (an interface)

**What gets "inverted"?**

Without DIP, the arrow points from the big class down to a specific detail:
```
CheckoutService  ───►  Gateways.PayPalGateway
```

With DIP, the big class points to an interface, and the detail points to the same interface:
```
CheckoutService  ───►  Interfaces.PaymentGateway  ◄───  Gateways.PayPalGateway
```

**The warning signs:**
- A class creates its own helper with `new SpecificClass()` inside itself
- A class has `import` lines or fields naming a concrete helper class
- You can't change the helper (or test with a fake one) without editing the class that uses it

**The fix:** hand the dependency in from the outside, usually through the **constructor**. This is called **constructor injection**.

---

## The Situation

`CheckoutService` is locked to PayPal. It creates the gateway itself, so it can never use anything else.

```java
public class Gateways.PayPalGateway {
    public boolean charge(double amount) {
        System.out.println("PayPal charged: $" + amount);
        return true;
    }
}
```

```java
import Gateways.PayPalGateway;

public class CheckoutService {
    private PayPalGateway gateway = new PayPalGateway();   // locked in

    public void checkout(double amount) {
        if (gateway.charge(amount)) {
            System.out.println("Order complete");
        } else {
            System.out.println("Payment failed");
        }
    }
}
```

---

## Your Task

**Part A: Invert the dependency**

- Create an **interface** for a payment gateway with a `charge` method
- Make `Gateways.PayPalGateway` implement it
- Change `CheckoutService` so it depends on the **interface only** and **receives** its gateway through the **constructor**

**Rules for `CheckoutService`:**
- It must not contain `new` for a gateway
- It must not mention `Gateways.PayPalGateway`, `CreditCardGateway`, or `FailingGateway` anywhere in the file

**Part B: Swap without touching it**

Add two more gateways, using **new files only**:

- **`CreditCardGateway`:** prints `Credit card charged: $<amount>` and returns `true`
- **`FailingGateway`:** prints `Declined: $<amount>` and returns `false` (a stand-in for testing the failure path)

`CheckoutService` and your interface must stay **untouched** during Part B. If you need to edit them, go back to Part A.

---

## In Your `main`

- Create a `CheckoutService` with a PayPal gateway and check out `49.99`
- Create a `CheckoutService` with a credit card gateway and check out `120.0`
- Create a `CheckoutService` with the failing gateway and check out `15.5`
- **Print** the output of every checkout

**Expected output:**
```
PayPal charged: $49.99
Order complete
Credit card charged: $120.0
Order complete
Declined: $15.5
Payment failed
```

---

## Pass Criteria

- The code compiles and runs with the output above
- `CheckoutService` depends only on the interface and gets its gateway through the constructor
- `CheckoutService` was not edited when the two new gateways were added

---

## My Notes

*(Write anything you want to remember about this practice here. Try to describe in one sentence what was "inverted" in your own words.)*