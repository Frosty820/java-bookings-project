# Java bookings project

## My rough plan

so my plan is 4 files main , bookings, birthday party, wedding .

Booking will take in string theme , int guest No , int price . It will be abstract with static polymorphysim abstract Receipt price , one will have nothing in () and return int the other will be public int Receiptprice(int Vat) price + vat , it will have a get theme , get num guests , get price too.

wedding will super those and have its own feilds int catering staff , it will have a get catering staff ,then the receiptPrice will be get price + this.cateringstaffNo * 14 .

Bday will have a feild called age its change to receipt price will be int extra = 0 if this.age &lt; 20 , extra = 100 else extra = 50 return extra , Receipt price(extra) getprice + extra.

main make an arraylist Arraylist&lt;bookings&gt; s = new Arraylist&lt;bookings&gt; , Booking bday = Wedding(x,y,z) same for wedding then .add them to s , then for ( Bookings d : s) system.out.println d.name ,d.guestNo,d.receiptprice.

## My corrections

the staffcharge thing should multiply by 14 as an int .

i was thinking for birthday party is put that if in the fianl receipt overide and return getPrice + extra or just getprice + 100.

the test values i want to print the different bookings so i guess i want the output to be like weddings then print the weddings and its info , then bdays print the bdays and their ingo.

## OOP pillars and concepts I used

### Encapsulation

The fields in `bookings` are private and are accessed through getters. `Birthday` and `Wedding` also keep their own specialised fields private.

### Abstraction

`bookings` is an abstract class and declares the abstract `ReceiptPrice()` method. `Birthday` and `Wedding` provide their own implementations of that calculation.

### Inheritance

`Birthday` and `Wedding` extend `bookings`. Their constructors use `super(...)` to initialise the shared theme, guest count and price fields.

### Interfaces

`Chargeable` defines a contract requiring an integer `ReceiptPrice()` method. `bookings` implements `Chargeable`, while the concrete `Birthday` and `Wedding` classes satisfy the contract through their overridden methods. `Main` also demonstrates an interface-typed reference by assigning the Wedding object to a `Chargeable` reference and calling `ReceiptPrice()` through it. The interface supplies the contract, not the calculation; each concrete class supplies its own implementation.

### Polymorphism

- **Overloading / static polymorphism:** `ReceiptPrice()` and `ReceiptPrice(int Vat)` have the same name but different parameter lists. The loop calls the no-argument version, while the two calls after the loop execute the one-argument overload for the Wedding and Birthday objects. This version returns the base price plus VAT and deliberately excludes the child-specific extra charges.
- **Overriding:** `Birthday` and `Wedding` override the no-argument `ReceiptPrice()` method with different calculations.
- **Upcasting:** the `Birthday` and `Wedding` objects are stored in `bookings`-typed references and in an `ArrayList<bookings>`. The interface demonstration additionally upcasts the Wedding object to `Chargeable`.
- **Dynamic dispatch:** when a no-argument `ReceiptPrice()` call is made through a parent or interface reference, the actual child's overridden method executes. This produces the different Birthday and Wedding final prices.

## Actual output from the booking and overload calls

Theme:Birthday
GuestCount:15
Final Price without Vat:150

Theme:Wedding
GuestCount:100
Final Price without Vat:1280

Final Price with Vat and no extra charges :1020
Final Price with Vat and no extra charges :70

## Files

- main.java
- bookings.java
- Birthday.java
- Wedding.java
- Chargeable.java
