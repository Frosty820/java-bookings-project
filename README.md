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

## Actual output

Theme:Birthday
GuestCount:15
Final Price:150

Theme:Wedding
GuestCount:100
Final Price:1280

## Files

- main.java
- bookings.java
- Birthday.java
- Wedding.java
