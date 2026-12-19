# Test Cases: Sauce Demo

| TC ID | Test Scenario | Steps to Reproduce | Expected Result | Status |
| :--- | :--- | :--- | :--- | :--- |
| TC-01 | Valid Login | 1. Go to saucedemo.com<br>2. Enter `standard_user`<br>3. Enter `secret_sauce`<br>4. Click Login | User is redirected to the Inventory page ("Products" title is visible). | **Passed** (Automated) |
| TC-02 | Add Item to Cart | 1. Log in with standard user.<br>2. Click "Add to cart" on Sauce Labs Backpack. | The cart icon badge updates to show the number "1". | **Passed** (Automated) |
| TC-03 | Locked Out User | 1. Go to saucedemo.com<br>2. Enter `locked_out_user`<br>3. Enter `secret_sauce`<br>4. Click Login | Error message displays: "Epic sadface: Sorry, this user has been locked out." | **Passed** (Automated) |
| TC-04 | Invalid Credentials | 1. Enter `fake_user`<br>2. Enter `wrong_password`<br>3. Click Login | Error message displays: "Epic sadface: Username and password do not match any user in this service". | **Passed** (Automated) |
| TC-05 | Empty Username | 1. Go to saucedemo.com<br>2. Leave Username blank<br>3. Enter `secret_sauce`<br>4. Click Login | Error message displays: "Epic sadface: Username is required". | **Passed** (Automated) |
| TC-06 | Empty Password | 1. Go to saucedemo.com<br>2. Enter `standard_user`<br>3. Leave Password blank<br>4. Click Login | Error message displays: "Epic sadface: Password is required". | **Passed** (Automated) |
| TC-07 | Remove Item from Cart | 1. Log in with standard user.<br>2. Add Sauce Labs Backpack to cart.<br>3. Verify badge shows "1".<br>4. Click "Remove" on the item. | The cart badge disappears (is no longer displayed). | **Passed** (Automated) |
| TC-08 | Sort Products by Price (Low to High) | 1. Log in with standard user.<br>2. Select "Price (low to high)" from the sort dropdown. | The first item's price is under $10.00 (cheapest item shown first). | **Passed** (Automated) |
| TC-09 | Navigate to Cart Page | 1. Log in with standard user.<br>2. Click the cart icon. | User is navigated to the cart page (`cart.html` in URL). | **Passed** (Automated) |
| TC-10 | Logout Functionality | 1. Log in with standard user.<br>2. Open the burger menu.<br>3. Click "Logout". | User is returned to the login page (login button is visible). | **Passed** (Automated) |
| TC-11 | Problem User Login (Known UI Bug) | 1. Go to saucedemo.com<br>2. Enter `problem_user`<br>3. Enter `secret_sauce`<br>4. Click Login | User is logged in and lands on the inventory page (documented UI bugs for this user, e.g. broken images). | **Passed** (Automated) |
| TC-12 | Cart Persists After Navigating Away | 1. Log in with standard user.<br>2. Add Sauce Labs Backpack to cart.<br>3. Navigate to cart page.<br>4. Verify badge still shows "1". | The cart retains the added item after navigation; badge shows "1". | **Passed** (Automated) |
| TC-13 | Complete Checkout Process | 1. Log in with standard user.<br>2. Add Sauce Labs Backpack to cart.<br>3. Go to cart.<br>4. Click Checkout.<br>5. Fill First Name `John`, Last Name `Doe`, Zip `1233`.<br>6. Click Continue.<br>7. Click Finish. | Confirmation page displays: "Thank you for your order!". | **Passed** (Automated) |