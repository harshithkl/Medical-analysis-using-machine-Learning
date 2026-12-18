# System Flowchart — Smart Campus Lost & Found Management System

A high-resolution visual flowchart diagram is available at [flowchart.png](flowchart.png).

## Mermaid Flowchart

```mermaid
flowchart TD
    A([START]) --> B["Initialize LostFoundService<br/>Load saved records from data/lost_found_records.dat"]
    B --> C["Display Main Menu (Options 1 - 11)<br/>Read & validate choice via InputValidator"]
    C --> D{"Valid choice<br/>(1 - 11)?"}
    D -- No --> E["Throw & catch InvalidInputException<br/>Display error message"]
    E --> C
    D -- Yes --> F["Dispatch selected operation (switch-case)"]

    F --> G["Options 1 & 2:<br/>Report Lost / Found Item<br/>Validate inputs, generate ID,<br/>add to ArrayList & save file"]
    F --> H["Options 3, 4, 5, 6, 9:<br/>View & Search Records<br/>Use Searchable interface &<br/>polymorphic displayDetails()"]
    F --> I["Option 7:<br/>Find Matching Items<br/>Start Thread(MatchingService)<br/>Compare name, category, description"]
    F --> J["Options 8 & 10:<br/>Update Status / Statistics<br/>Validate status, persist update,<br/>compute resolution rate"]

    G --> K{"Option 11<br/>(Exit)?"}
    H --> K
    I --> K
    J --> K

    K -- No --> C
    K -- Yes --> L["Save records via ObjectOutputStream<br/>Close Scanner & print exit banner"]
    L --> M([STOP])
```

## ASCII Flowchart

```text
                    +-------------------+
                    |       START       |
                    +---------+---------+
                              |
                              v
          +---------------------------------------+
          | Initialize LostFoundService &         |
          | Load data/lost_found_records.dat      |
          +-------------------+-------------------+
                              |
                              v
      +-->+---------------------------------------+
      |   | Display Main Menu (Options 1 - 11)    |
      |   | Validate choice with InputValidator   |
      |   +-------------------+-------------------+
      |                       |
      |                       v
      |               /---------------\
      |      No      /  Valid Choice?  \
      |   +---------<     (1 - 11)      >
      |   |          \                 /
      |   v           \---------------/
      | +----------------------+      | Yes
      | | Catch InvalidInput   |      v
      | | Print Error Message  |  +-------------------------------+
      | +----------------------+  | Switch on Menu Choice (1..11) |
      |   |                       +---+-------+-------+-------+---+
      +---+                           |       |       |       |
      ^            +------------------+   +---+   +---+   +---+--------------+
      |            v                      v       v       v                  v
      |   +----------------+    +-----------+ +-------+ +------------+ +-----------+
      |   | 1,2: Report    |    | 3-6,9:    | | 7:    | | 8,10:      | | 11:       |
      |   | Lost / Found   |    | View &    | | Spawn | | Update     | | Save Data |
      |   | Save to File   |    | Search    | | Match | | Status /   | | & Exit    |
      |   +-------+--------+    +-----+-----+ | Thread| | Statistics | +-----+-----+
      |           |                   |       +---+---+ +-----+------+       |
      |           +-------------------+-----------+-----------+              |
      |                                   |                                  v
      +-------------(Continue)------------+                              +-------+
                                                                         | STOP  |
                                                                         +-------+
```
