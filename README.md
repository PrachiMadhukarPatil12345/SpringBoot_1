🧩 What is Dependency Injection (DI)?
💬 Simple definition:

Dependency Injection means giving (injecting) the dependencies that a class needs from outside, instead of the class creating them itself.

🧠 In plain words:

Normally, in Java we might do this:

public class PaymentService {
    private CreditCardPayment payment = new CreditCardPayment(); // ❌ tightly coupled
}


Here, PaymentService creates its own dependency (CreditCardPayment).
If you later want to switch to DebitCardPayment, you’d have to change the code.

With Dependency Injection, we let Spring (or another container) create and inject the dependency:

public class PaymentService {
    private IPayment payment;

    // ✅ Spring will inject a suitable implementation
    public void setPayment(IPayment payment) {
        this.payment = payment;
    }
}


Now PaymentService depends only on the interface IPayment, not the actual implementation — much cleaner, testable, and flexible.





⚙️ Types of Dependency Injection in Spring

There are three main types:

1️⃣ Constructor Injection

Dependencies are passed via constructor parameters.

Example:

Java:

public class PaymentService {
    private IPayment payment;

    public PaymentService(IPayment payment) {
        this.payment = payment;
    }
}


XML:

<bean id="paymentService" class="com.example.PaymentService">
    <constructor-arg ref="creditCardPayment" />
</bean>

<bean id="creditCardPayment" class="com.example.CreditCardPayment" />


🟢 Best for mandatory dependencies — ensures object can’t exist without them.

2️⃣ Setter Injection

Dependencies are passed via setter methods.

Example:

Java:

public class PaymentService {
    private IPayment payment;

    public void setPayment(IPayment payment) {
        this.payment = payment;
    }
}


XML:

<bean id="paymentService" class="com.example.PaymentService">
    <property name="payment" ref="debitCardPayment" />
</bean>

<bean id="debitCardPayment" class="com.example.DebitCardPayment" />


🟡 Best for optional dependencies — allows bean creation first, then injection.

3️⃣ Field Injection (Annotation-based)

Spring injects dependencies directly into fields using annotations like @Autowired.

Example:
@Component
public class PaymentService {
    @Autowired
    private IPayment payment;  // Spring injects automatically
}


🟢 Modern, concise, but not recommended for complex dependencies (harder to test manually).

🧠 How does Spring perform DI?

Spring scans or reads your configuration (XML or annotations).

It creates all the beans.

It checks for dependencies (constructor args, setter methods, or annotated fields).

It injects the appropriate beans before making the object available for use.
