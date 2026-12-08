# Debug an application you have never seen: the visit date in Spring Petclinic

This scenario uses a different application: the copy of Spring Petclinic in the repository
**spring-petclinic-agentic-debugging-by-claude**. Open that project in IntelliJ IDEA, not the ShopFlow demos.

## What you see

1. Start Petclinic (run `PetClinicApplication`, or `mvnw.cmd spring-boot:run`) and open localhost:8081 in your browser.
2. **Find Owners** → **Find Owner** (leave the name empty) → open **George Franklin**.
3. Under his pet **Leo**, click **Add Visit**. The form proposes tomorrow's date. Enter a description, for example
   "Annual check-up", and click **Add Visit**.
4. "Your visit has been booked" appears, but the new visit is listed with **today's** date, one day earlier than
   the date you booked.

Petclinic only accepts visits in the future, so the stored date is not even a date you were allowed to book.

## Prompt for Claude Code

```
This is the Spring Petclinic application, which I don't know well. When I book a visit for a pet (owner
George Franklin, pet Leo, Add Visit) for tomorrow, the booking succeeds, but the owner page then lists the
visit one day earlier, with today's date.

Reproduce it yourself: start PetClinicApplication in debug mode (it runs on port 8081), then book a visit with
POST http://localhost:8081/owners/1/pets/1/visits/new using the form fields date=<tomorrow as yyyy-MM-dd> and
description=Annual check-up, and check the visits on GET http://localhost:8081/owners/1.

Debug it with the IntelliJ IDEA debugger: follow the visit date from the form to the database and back, and
find out where it changes. Don't modify the code. Stop the application when you are done.
```

## Prompt in your own words

The same problem, described the way a developer would. The prompt is also in `prompts/exercises/petclinic-visit-date-debug.txt`;
`prompts/exercises/petclinic-visit-date-fix.txt` is the same prompt with one sentence changed, so the agent also fixes it and
shows that it works.

```
This is the Spring Petclinic application, which I don't know well. When I book a visit for George Franklin's pet Leo for tomorrow, the booking succeeds, but the owner page then lists the visit with today's date, one day earlier. Can you debug this with the IntelliJ IDEA debugger and show me where the date changes? Don't change any code.
```
