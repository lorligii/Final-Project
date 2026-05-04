# PixelCart Online Game Store

PixelCart is a Java Swing desktop application for managing an online video game store. It lets users add games, remove games, display the catalog, buy games, view order details, cancel orders, and list all orders connected to one game.

The interface uses a colorful store-style header, tabbed action menus, catalog/order/cart tables, selection-based auto-fill, a shopping cart checkout flow, a receipt/details panel, and a status bar so the demo is easier to follow.

## Concepts Covered

- Menu-driven navigation using GUI tabs and buttons
- Arrays for catalog and order management
- File I/O with encoded `.dat` files
- Classes and objects
- Custom user-defined methods
- Error handling and validation
- Graphical user interface with Java Swing
- Shopping cart workflow for a more realistic online store experience

## Run The Program

```powershell
javac -d build src/*.java
java -cp build GameStoreApp
```

## Deliverables Included

- `docs/Design_Report.md`
- `docs/Final_Project_Report.md`
- `docs/Presentation_Outline.md`
- `docs/Project_Concept_Note.pptx`
- `docs/Final_Project_Presentation.pptx`
- `docs/Demo_Script.md`

## Data Files

The application stores data in:

- `data/games.dat`
- `data/orders.dat`

Text fields are Base64 encoded before saving so customer/order data is not stored as plain readable text.

## Suggested Team Roles

- Member 1: GUI design, menu navigation, final demo
- Member 2: Java classes, arrays, custom methods, validation
- Member 3: File I/O, reports, presentation slides, GitHub organization
