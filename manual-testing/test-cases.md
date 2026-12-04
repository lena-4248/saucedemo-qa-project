# Test Cases: Sauce Demo

| TC ID | Test Scenario | Steps to Reproduce | Expected Result | Status |
| :--- | :--- | :--- | :--- | :--- |
| TC-01 | Valid Login | 1. Go to saucedemo.com<br>2. Enter `standard_user`<br>3. Enter `secret_sauce`<br>4. Click Login | User is redirected to the Inventory page ("Products" title is visible). | **Passed** (Automated) |
| TC-02 | Add Item to Cart | 1. Log in with standard user.<br>2. Click "Add to cart" on Sauce Labs Backpack. | The cart icon badge updates to show the number "1". | **Passed** (Automated) |
| TC-03 | Locked Out User | 1. Go to saucedemo.com<br>2. Enter `locked_out_user`<br>3. Enter `secret_sauce`<br>4. Click Login | Error message displays: "Epic sadface: Sorry, this user has been locked out." | **Passed** (Automated) |
| TC-04 | Invalid Credentials | 1. Enter `fake_user`<br>2. Enter `wrong_password`<br>3. Click Login | Error message displays: "Epic sadface: Username and password do not match any user in this service". | **Passed** (Automated) |