# 25DCE074_SET1
Charotar University of Science and Technology (CHARUSAT)
Object Oriented Programming with Java (CEUE203) · Practical Examination

Problem Definition 1

Instructions: (1) Read the whole problem before you start coding. (2) Use the package, class and
message names exactly as given. (3) Compile and run your program before you call the examiner. (4)
You will be asked two short questions about your design. (5) Marks are given for design, use of
concepts, program flow, code quality and viva, not only for the output.
Fitness Club Membership Desk (20 marks)
Concepts tested: abstract class and inheritance, interface, packages and access modifiers,
constructors with this(), static, super, custom checked and unchecked exceptions.
The situation
A gym called FitZone sells two kinds of membership.
 Basic: Rs. 1000 per month.
 Premium: Rs. 2500 per month. If a Premium member buys 6 months or more, they get 10% off
the total. Premium members can also freeze (pause) their membership for some days, for
example while travelling, up to 30 days in total.
Basic members cannot freeze. You will write the desk software that creates memberships, prints
receipts, handles freeze requests and shows the totals.
What you will write: 7 files in 2 packages
File Package Kind
Membership club.model abstract class (the parent of both

memberships)

BasicMembership club.model class, extends Membership
PremiumMembership club.model class, extends Membership, implements

Freezable
Freezable club.model interface
InvalidDurationException club.model unchecked exception (extends
RuntimeException)

FreezeLimitException club.model checked exception (extends Exception)
Main club.app class with the main method

Part A: the Membership class
1. Data: each membership has an ID, the member&#39;s name, and the number of months.
2. IDs are given automatically in the order memberships are created: FC001, FC002, FC003 and so
on. Use one counter shared by all memberships. Increase it only after the months value has
been checked, so a membership that fails to be created does not use up an ID.
3. Months must be from 1 to 24. For any other value, throw InvalidDurationException with
the message Invalid duration: &lt;months&gt; (allowed 1 to 24). Example: Invalid
duration: 0 (allowed 1 to 24).

4. Two constructors: one takes a name and months; the other takes only a name and means 1
month. The name-only constructor must call the other one with this(name, 1) instead of
repeating the code.
5. Protection: the name and the ID can never change after creation. Other packages can read them
through getter methods but cannot change them.
6. Methods every membership has:
Method What it does
type() abstract; returns &quot;BASIC&quot; or &quot;PREMIUM&quot;
monthlyFee() abstract; returns the fee for one month. Only Membership and its subclasses

may call it, so not public
totalFee() returns monthly fee x months
receipt() returns a line such as FC001 Asha BASIC 3 month(s) Rs. 3000.00
(money with 2 decimals; String.format(&quot;%.2f&quot;, amount) gives this)

getCreated() static; returns how many memberships have been created so far

Part B: the two memberships and the interface
Class / interface Rules
BasicMembership Monthly fee 1000. Type BASIC. Provide both constructors.
PremiumMembersh
ip

Monthly fee 2500. Type PREMIUM. Overrides totalFee(): take the
normal total from the parent with super.totalFee(), then subtract
10% if months is 6 or more. Example: 6 months: 6 x 2500 = 15000, minus
10% = 13500.

Freezable Has a constant MAX_FREEZE_DAYS = 30 and two methods: freeze(int

days) and getFrozenDays(). freeze declares throws
FreezeLimitException.

Freezing rule (in
Premium)

A request is allowed if days already frozen + days asked is 30 or less.
Otherwise throw FreezeLimitException with the message Freeze
limit exceeded: only &lt;days left&gt; day(s) left, where days
left = 30 minus days already frozen, and do not change the frozen days.
Example: a member already frozen 20 days asks for 15: refused, message
says only 10 day(s) left, still 20 days frozen.

Part C: the Main class (package club.app)
All data is given below; do not read from the keyboard. Keep the memberships in an array of type
Membership (not a collection).
Step What main must do What it prints
1 Create, in this order: Basic &quot;Asha&quot; 3 months; Basic
&quot;Ravi&quot; (name only); Premium &quot;Meera&quot; 6 months;
Premium &quot;Karan&quot; 12 months. Store all four in the
array.

Created: + receipt, for each of the
four

2 Try to create Basic &quot;Tina&quot; for 0 months, and catch
the exception.

Rejected: + the exception
message

3 Handle 4 freeze requests in this order: Meera 20
days, Meera 15 days, Karan 30 days, Asha 10 days.

If frozen: &lt;name&gt;: frozen &lt;days&gt;
day(s). If the limit is crossed:

Take each member from the array as a
Membership, then check with instanceof
Freezable whether it can be frozen.

&lt;name&gt;: + exception message. If it
cannot be frozen: &lt;name&gt;:
freezing not available for
&lt;type&gt;

4 Show the summary. Use getCreated() for the
count, and add up totalFee() of everyone in the
array for the total.

Memberships created: &lt;count&gt;
and Total fees: Rs. &lt;total&gt;

Expected output (must match exactly)
Created: FC001 Asha BASIC 3 month(s) Rs. 3000.00
Created: FC002 Ravi BASIC 1 month(s) Rs. 1000.00
Created: FC003 Meera PREMIUM 6 month(s) Rs. 13500.00
Created: FC004 Karan PREMIUM 12 month(s) Rs. 27000.00
Rejected: Invalid duration: 0 (allowed 1 to 24)
Meera: frozen 20 day(s)
Meera: Freeze limit exceeded: only 10 day(s) left
Karan: frozen 30 day(s)
Asha: freezing not available for BASIC
Memberships created: 4
Total fees: Rs. 44500.00
Rules: use the package and class names exactly as given. Do not use Scanner or collections. Use
static only for the counter, getCreated() and the constant. Do not write the same code in two
classes. Do not put a freeze method in Membership or BasicMembership.
