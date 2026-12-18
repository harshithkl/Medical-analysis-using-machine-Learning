# Sample Input and Output Documentation

Below are actual observed console transcripts from executing `campus.lostfound.main.CampusLostFoundApp`.

---

## 1. Application Startup & Reporting a Lost Item (Option 1)

```text
================================================================
         SMART CAMPUS LOST & FOUND MANAGEMENT SYSTEM            
              College Campus Belongings Portal                  
================================================================
  Loaded existing records: 0

========================= MAIN MENU ============================
  1. Report Lost Item
  2. Report Found Item
  3. View All Lost Items
  4. View All Found Items
  5. Search Items by Name
  6. Search Items by Category
  7. Find Matching Lost and Found Items
  8. Update Item Status
  9. View Item Details by ID
 10. Display Statistics
 11. Exit
================================================================
Enter your choice (1-11): 1

-------------------- REPORT LOST ITEM --------------------------
Item Name (e.g., College ID Card, Black Wallet): Black Leather Wallet
  Available Categories:
    1. College ID Card
    2. Electronics
    3. Books & Stationery
    4. Wallet
    5. Keys
    6. Water Bottle
    7. Bag
    8. Other
Select Category (1-8): 4
Description (color, brand, distinguishing marks): Black bifold leather wallet with student ID card inside
Last Seen Location (e.g., Central Library, Block B): Central Library 2nd Floor
Date Lost (YYYY-MM-DD, press Enter for today): 2026-12-01
Your Name: Aarav Sharma
Campus Contact (e.g., Roll No / Dept / Campus Email): aarav.sharma@campus.edu

[SUCCESS] Lost item reported successfully!
+--------------------------------------------------------------+
|                    LOST ITEM RECORD                          |
+--------------------------------------------------------------+
  Item ID       : LST-1001
  Record Type   : LOST
  Item Name     : Black Leather Wallet
  Category      : Wallet
  Description   : Black bifold leather wallet with student ID card inside
  Location      : Central Library 2nd Floor
  Status        : LOST
  Reported Date : 2026-12-02
  Date Lost     : 2026-12-01
  Reported By   : Aarav Sharma
  Campus Contact: aarav.sharma@campus.edu
+--------------------------------------------------------------+
```

---

## 2. Reporting a Found Item (Option 2)

```text
Enter your choice (1-11): 2

-------------------- REPORT FOUND ITEM -------------------------
Item Name (e.g., Water Bottle, Mobile Phone): Leather Wallet
  Available Categories:
    1. College ID Card
    2. Electronics
    3. Books & Stationery
    4. Wallet
    5. Keys
    6. Water Bottle
    7. Bag
    8. Other
Select Category (1-8): 4
Description (color, brand, distinguishing marks): Black leather wallet containing college ID card found near reading tables
Location Found (e.g., Canteen, Auditorium): Central Library
Date Found (YYYY-MM-DD, press Enter for today): 2026-12-02
Finder Name: Priya Nair
Campus Contact (e.g., Roll No / Dept / Campus Email): priya.nair@campus.edu
Deposited / Available At (e.g., Main Security Desk): Main Security Desk

[SUCCESS] Found item reported successfully!
+--------------------------------------------------------------+
|                    FOUND ITEM RECORD                         |
+--------------------------------------------------------------+
  Item ID       : FND-1001
  Record Type   : FOUND
  Item Name     : Leather Wallet
  Category      : Wallet
  Description   : Black leather wallet containing college ID card found near reading tables
  Location      : Central Library
  Status        : FOUND
  Reported Date : 2026-12-02
  Date Found    : 2026-12-02
  Found By      : Priya Nair
  Campus Contact: priya.nair@campus.edu
  Deposited At  : Main Security Desk
+--------------------------------------------------------------+
```

---

## 3. Viewing All Lost & Found Items (Options 3 & 4)

```text
Enter your choice (1-11): 3

---------------------- ALL LOST ITEMS --------------------------
----------------------------------------------------------------------------------
Item ID    | Type   | Item Name            | Category         | Location           | Status    
----------------------------------------------------------------------------------
LST-1001   | LOST   | Black Leather Wallet | Wallet           | Central Library... | LOST      
LST-1002   | LOST   | Casio Scientific ... | Electronics      | Lecture Hall 3     | LOST      
----------------------------------------------------------------------------------
Total Displayed: 2

Enter your choice (1-11): 4

--------------------- ALL FOUND ITEMS --------------------------
----------------------------------------------------------------------------------
Item ID    | Type   | Item Name            | Category         | Location           | Status    
----------------------------------------------------------------------------------
FND-1001   | FOUND  | Leather Wallet       | Wallet           | Central Library    | FOUND     
FND-1002   | FOUND  | Milton Water Bottle  | Water Bottle     | Campus Canteen     | FOUND     
----------------------------------------------------------------------------------
Total Displayed: 2
```

---

## 4. Searching by Name & Category (Options 5 & 6)

```text
Enter your choice (1-11): 5

-------------------- SEARCH ITEMS BY NAME ----------------------
Enter item name or keyword: Wallet
----------------------------------------------------------------------------------
Item ID    | Type   | Item Name            | Category         | Location           | Status    
----------------------------------------------------------------------------------
LST-1001   | LOST   | Black Leather Wallet | Wallet           | Central Library... | LOST      
FND-1001   | FOUND  | Leather Wallet       | Wallet           | Central Library    | FOUND     
----------------------------------------------------------------------------------
Total Displayed: 2

Enter your choice (1-11): 5

-------------------- SEARCH ITEMS BY NAME ----------------------
Enter item name or keyword: DroneCamera
[INFO] No items matched the name/keyword: 'DroneCamera'.

Enter your choice (1-11): 6

------------------ SEARCH ITEMS BY CATEGORY --------------------
Enter category number (1-8) or category keyword: 2
----------------------------------------------------------------------------------
Item ID    | Type   | Item Name            | Category         | Location           | Status    
----------------------------------------------------------------------------------
LST-1002   | LOST   | Casio Scientific ... | Electronics      | Lecture Hall 3     | LOST      
----------------------------------------------------------------------------------
Total Displayed: 1
```

---

## 5. Multithreaded Lost & Found Matching (Option 7)

```text
Enter your choice (1-11): 7

-------------- FIND MATCHING LOST & FOUND ITEMS ----------------
[INFO] Starting background thread (Campus-Matching-Thread)...
[SUCCESS] Found 1 possible match(es):
----------------------------------------------------------------
Match #1 | Confidence: 81.5%
  Lost  [LST-1001]: Black Leather Wallet | Category: Wallet | Location: Central Library 2nd Floor | Status: LOST
  Found [FND-1001]: Leather Wallet | Category: Wallet | Location: Central Library | Status: FOUND
  Reason: Same category (Wallet); Partial item name match; Matching description/location keywords
----------------------------------------------------------------
Tip: Use Option 8 (Update Item Status) to mark confirmed items as MATCHED or RETURNED.
```

---

## 6. Updating Item Status, Viewing by ID, & Error Handling (Options 8, 9, 10)

```text
Enter your choice (1-11): 9

-------------------- VIEW ITEM DETAILS BY ID -------------------
Enter Item ID (e.g., LST-1001 or FND-1001): BADID
[ERROR] Invalid Item ID format 'BADID'. Expected format: LST-1001 or FND-1001.

Enter your choice (1-11): 9

-------------------- VIEW ITEM DETAILS BY ID -------------------
Enter Item ID (e.g., LST-1001 or FND-1001): LST-9999
[ERROR] No record found with Item ID: LST-9999

Enter your choice (1-11): 8

--------------------- UPDATE ITEM STATUS -----------------------
Enter Item ID (e.g., LST-1001 or FND-1001): FND-1001
...
Select new status (1-6 or status name): RETURNED
[SUCCESS] Status updated to 'RETURNED' for ID FND-1001.

Enter your choice (1-11): 10

================================================================
                   CAMPUS LOST & FOUND STATISTICS               
================================================================
  Total Records Registered : 4
  Total Lost Items         : 2
  Total Found Items        : 2
  Active / Pending Items   : 3
  Resolved Items           : 1
  Resolution Rate          : 25.00%
----------------------------------------------------------------
  Breakdown by Category:
    College ID Card        : 0
    Electronics            : 1
    Books & Stationery     : 0
    Wallet                 : 2
    Keys                   : 0
    Water Bottle           : 1
    Bag                    : 0
    Other                  : 0
================================================================

Enter your choice (1-11): abc
[ERROR] Invalid numeric input 'abc'. Please enter a valid integer between 1 and 11.

Enter your choice (1-11): 99
[ERROR] Invalid menu choice: 99. Please enter a number between 1 and 11.

Enter your choice (1-11): 
[ERROR] Menu choice cannot be empty. Please provide a valid value.
```

---

## 7. Persistence After Application Restart

```text
================================================================
         SMART CAMPUS LOST & FOUND MANAGEMENT SYSTEM            
              College Campus Belongings Portal                  
================================================================
  Loaded existing records: 4
```

Viewing `FND-1001` after restart confirms `Status : RETURNED` was preserved, and registering a new lost item continues the sequence cleanly as `LST-1003`.
