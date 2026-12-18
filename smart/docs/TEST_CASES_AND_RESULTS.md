# Test Cases and Results

All tests were executed against the compiled Java application (`javac --release 8 -d bin` and `java -cp bin campus.lostfound.main.CampusLostFoundApp`).

| Test ID | Scenario | Input Provided | Expected Result | Actual Result | Status |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **TC-01** | Register a lost item | Option `1`, Name `Black Leather Wallet`, Category `4` (`Wallet`), Location `Central Library 2nd Floor` | Item created with ID `LST-1001`, status `LOST`, saved to file | Displayed `[SUCCESS]`, assigned `LST-1001`, printed full `LostItem` card | **PASS** |
| **TC-02** | Register a found item | Option `2`, Name `Leather Wallet`, Category `4` (`Wallet`), Location `Central Library`, Deposit `Main Security Desk` | Item created with ID `FND-1001`, status `FOUND`, saved to file | Displayed `[SUCCESS]`, assigned `FND-1001`, printed full `FoundItem` card | **PASS** |
| **TC-03** | View all lost & found items | Option `3`, then Option `4` | Tabular listing of lost (`LST-1001`, `LST-1002`) and found (`FND-1001`, `FND-1002`) items | Printed formatted tables with `Total Displayed: 2` for each | **PASS** |
| **TC-04** | Search for an existing item (Name & Category) | Option `5` with `Wallet`; Option `6` with `2` (`Electronics`) | Matching items returned in table | Name search returned `LST-1001` & `FND-1001`; Category search returned `LST-1002` | **PASS** |
| **TC-05** | Search for a nonexistent item | Option `5` with `DroneCamera` | Graceful message with zero matches, no crash | Printed `[INFO] No items matched the name/keyword: 'DroneCamera'.` | **PASS** |
| **TC-06** | Match similar lost and found records | Option `7` | Background thread (`Campus-Matching-Thread`) compares name, category, description and finds `LST-1001` <-> `FND-1001` | Thread ran & joined; displayed Match #1 (`LST-1001` & `FND-1001`) at `81.5%` confidence | **PASS** |
| **TC-07** | Update item status (invalid then valid) | Option `8`, `FND-1001`, `INVALID_STATUS`; then `FND-1001`, `RETURNED` | First attempt throws `InvalidInputException`; second updates status to `RETURNED` and saves | Printed `[ERROR] Invalid status...`; then `[SUCCESS] Status updated to 'RETURNED' for ID FND-1001.` | **PASS** |
| **TC-08** | View item details by ID | Option `9` with `LST-1001` | Full `LostItem` details card displayed via runtime polymorphism | Displayed formatted `LOST ITEM RECORD` card for `LST-1001` | **PASS** |
| **TC-09** | Display statistics | Option `10` | Counts total, lost, found, pending, resolved, resolution %, and category counts | Printed `Total: 4`, `Lost: 2`, `Found: 2`, `Resolved: 1`, `Resolution Rate: 25.00%` | **PASS** |
| **TC-10** | Enter invalid menu choices | `abc`, `99`, and empty input `""` | Catch `NumberFormatException` / `InvalidInputException`, show error, keep running | Printed clear `[ERROR]` messages and returned to Main Menu without crashing | **PASS** |
| **TC-11** | Enter invalid / nonexistent IDs | Option `9` with `BADID`, then `LST-9999` | `BADID` triggers `InvalidInputException`; `LST-9999` triggers `ItemNotFoundException` | Printed format error for `BADID` and `No record found with Item ID: LST-9999` | **PASS** |
| **TC-12** | Persistence across application restart | Exit with Option `11`, restart `CampusLostFoundApp`, check Options `3`, `4`, `9`, `10`, and add `LST-1003` | Startup loads 4 records; `FND-1001` remains `RETURNED`; next lost ID continues at `LST-1003` | Startup showed `Loaded existing records: 4`; `FND-1001` was `RETURNED`; new lost item got `LST-1003` | **PASS** |
| **TC-13** | Invalid date format on item report | Option `1` with date `2026-99-99` | Reject invalid date via `InvalidInputException` | Printed `[ERROR] Could not register lost item: Invalid date '2026-99-99'...` | **PASS** |
| **TC-14** | Out-of-range category number on search | Option `6` with `9` | Reject out-of-range category index `9` | Printed `[ERROR] Category number must be between 1 and 8.` | **PASS** |

---

## Summary

- **Total Test Cases**: 14
- **Passed**: 14
- **Failed**: 0
- **Compilation**: Clean (`javac -d bin`, Exit Code `0`, zero warnings)
- **Runtime Crashes**: 0
