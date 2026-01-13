# Contact Management Automation Project

This is a professional Selenium-based automation framework designed for testing the Contact Management System. It uses the Page Object Model (POM) and TestNG.

## Prerequisites
- Java JDK 11 or higher
- Apache Maven 3.6+
- Google Chrome Browser
- Eclipse IDE (or IntelliJ)

## Setup Instructions
1.  **Extract** the project folder.
2.  **Open Eclipse**.
3.  Go to `File > Import...`
4.  Select `Maven > Existing Maven Projects` and click `Next`.
5.  Browse to the extracted folder and select it.
6.  Click `Finish` and wait for Maven to download dependencies.

## Running Tests
### Option 1: Using TestNG (Eclipse)
1.  Navigate to `src/test/resources`.
2.  Right-click on `testng.xml`.
3.  Select `Run As > TestNG Suite`.

### Option 2: Using Maven Command Line
Run the following command in the project root:
    mvn clean test

## Scenarios Covered (29 Total)
1.  Successful Login
2.  Login with Invalid Credentials
3.  Login with Empty Fields
4.  Successful Logout
5.  Successful Signup
6.  Signup with Duplicate Email
7.  Signup with Missing Fields
8.  Signup Cancel Navigation
9.  Add Contact (Success)
10. Add Contact (Invalid Birthdate format)
11. Add Contact (Invalid Phone format)
12. View Contact Details
13. Delete Contact (Confirm)
14. Delete Contact (Cancel)
15. Edit Contact (Success)
16. Add Contact (Missing Mandatory Fields)
17. Contact List Initial State (New User)
18. Add Contact with Special Characters
19. Add Contact with Long Names
20. Navigation Back from Add Contact
21. Cancel Edit Contact
22. Add Contact (Invalid Email format)
23. Multiple Contacts Addition
24. Page Title Validation
25. Unauthorized Access Redirection
26. Session Persistence on Refresh
27. Login Page Elements Presence
28. Cookie Clearance Logout Simulation
29. Signup Field Validation Logic

## Notes
- **Base URL**: https://thinking-tester-contact-list.herokuapp.com/
- **Credentials**: The tests use a pre-existing user `testuser_auto@example.com` / `Password123`. If this user is deleted from the public demo site, the signup tests will create new ones.
- **Reports**: After running tests, check the `test-output/index.html` file for the execution report.
