# Inventory App Testing

Artifact One, iOS App, CS499, Oscar Martinez

Per the feedback given for my submission, I created some test documentation.
I tested the iOS app by hand to make sure everything worked correctly.

18 out of 18 tests passed.

## Login

- [x] Log in with the correct username and password.
- [x] Get an error when using the wrong username or password.

## Inventory

- [x] Add an item with a quantity of 10.
- [x] Change the quantity to 3.
- [x] Cancel an edit without saving changes.
- [x] Delete an item.

## User Input

- [x] Get an error when the item name is empty.
- [x] Get an error when the item name only contains spaces.
- [x] Get an error when entering a negative quantity.
- [x] Get an error when entering letters instead of a quantity.
- [x] Add an item with a quantity of 0.
- [x] Remove extra spaces before and after an item name.

## Saving Data

- [x] Items are still there after closing and reopening the app.
- [x] Alert settings are still saved after reopening the app.

## Low Stock Alerts

I set the low stock limit to 5 and tested the following:

- [x] An alert shows when the quantity is 3.
- [x] An alert shows when the quantity is 5.
- [x] No alert shows when the quantity is 6.
- [x] No alert shows when the quantity is 3 and alerts are turned off.

All 18 tests passed. I didn't run into any issues during testing.
