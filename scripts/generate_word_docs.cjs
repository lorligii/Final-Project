const fs = require("fs");
const path = require("path");
const {
  AlignmentType,
  Document,
  HeadingLevel,
  Packer,
  Paragraph,
  TextRun,
} = require("docx");

const root = path.resolve(__dirname, "..");
const docs = path.join(root, "docs");
fs.mkdirSync(docs, { recursive: true });

function heading(text, level = HeadingLevel.HEADING_1) {
  return new Paragraph({
    text,
    heading: level,
    spacing: { before: 240, after: 120 },
  });
}

function paragraph(text) {
  return new Paragraph({
    children: [new TextRun({ text, size: 24 })],
    spacing: { after: 120 },
  });
}

function bullet(text) {
  return new Paragraph({
    children: [new TextRun({ text, size: 24 })],
    bullet: { level: 0 },
    spacing: { after: 80 },
  });
}

function codeLine(text) {
  return new Paragraph({
    children: [new TextRun({ text, font: "Consolas", size: 21 })],
    shading: { fill: "EEF3F8" },
    spacing: { after: 80 },
  });
}

const children = [
  new Paragraph({
    alignment: AlignmentType.CENTER,
    children: [
      new TextRun({
        text: "PixelCart Online Game Store",
        bold: true,
        size: 40,
        color: "182A46",
      }),
    ],
    spacing: { after: 160 },
  }),
  new Paragraph({
    alignment: AlignmentType.CENTER,
    children: [
      new TextRun({
        text: "Combined Project Documentation",
        bold: true,
        size: 28,
        color: "2563EB",
      }),
    ],
    spacing: { after: 360 },
  }),

  heading("README / Project Overview"),
  paragraph("PixelCart is a Java Swing desktop application for managing an online video game store. It lets users add games, remove games, display the catalog, add games to a shopping cart, checkout purchases, view order details, cancel orders, and list all orders connected to one game."),
  paragraph("The interface uses a colorful store-style header, tabbed action menus, catalog/order/cart tables, selection-based auto-fill, a shopping cart checkout flow, a receipt/details panel, and a status bar so the demo is easier to follow."),
  heading("Concepts Covered", HeadingLevel.HEADING_2),
  bullet("Menu-driven navigation using GUI tabs and buttons"),
  bullet("Arrays for catalog, order, and cart management"),
  bullet("File I/O with encoded .dat files"),
  bullet("Classes and objects"),
  bullet("Custom user-defined methods"),
  bullet("Error handling and validation"),
  bullet("Graphical user interface with Java Swing"),
  bullet("Shopping cart workflow for a more realistic online store experience"),
  heading("Run The Program", HeadingLevel.HEADING_2),
  codeLine("javac -d build src\\*.java"),
  codeLine("java -cp build GameStoreApp"),

  heading("Project Concept Note"),
  paragraph("PixelCart Online Game Store is a Java desktop application designed to manage a small digital game shop. The system replaces the airline example with a video game store: games act like flights, and customer purchases act like tickets or bookings."),
  heading("Main Objectives", HeadingLevel.HEADING_2),
  bullet("Add new video games to the store catalog."),
  bullet("Remove games when they have no active orders."),
  bullet("Display all available games."),
  bullet("Process customer purchases with a shopping cart."),
  bullet("View order details."),
  bullet("Cancel customer orders and return stock."),
  bullet("List all orders for a selected game."),
  bullet("Store catalog and order records using File I/O."),

  heading("Design Report"),
  heading("System Modules", HeadingLevel.HEADING_2),
  bullet("Game Catalog Module: Adds, removes, and displays games."),
  bullet("Shopping Cart Module: Temporarily stores selected games before checkout."),
  bullet("Order Module: Creates, views, cancels, and searches game purchases."),
  bullet("File Storage Module: Saves and loads catalog/order data from files."),
  bullet("GUI Module: Provides tab-based menu navigation, tables, auto-filled IDs, receipt details, shopping cart checkout, and status feedback using Java Swing."),
  heading("Classes And Objects", HeadingLevel.HEADING_2),
  bullet("Game: Stores game ID, title, genre, platform, price, and stock."),
  bullet("Order: Stores order ID, game details, customer details, quantity, total, date, and status."),
  bullet("CartItem: Stores items temporarily before checkout."),
  bullet("GameStoreService: Contains the main business logic and user-defined methods."),
  bullet("FileStorage: Handles file reading and writing."),
  bullet("SafeFileCodec: Encodes and decodes saved text fields."),
  bullet("GameStoreApp: Builds and controls the GUI."),
  heading("Array Usage", HeadingLevel.HEADING_2),
  paragraph("The program uses fixed-size arrays such as Game[], Order[], and CartItem[]. Counters track active records and prevent invalid access."),
  heading("File I/O", HeadingLevel.HEADING_2),
  paragraph("The system writes records to data/games.dat and data/orders.dat. Text fields are encoded before storage and decoded when loaded. This keeps data structured and avoids plain readable storage for customer details."),
  heading("Error Handling", HeadingLevel.HEADING_2),
  bullet("Empty fields"),
  bullet("Duplicate game IDs"),
  bullet("Invalid price, stock, and quantity values"),
  bullet("Invalid email format"),
  bullet("Orders for unavailable games"),
  bullet("Cancellation of missing or already cancelled orders"),
  bullet("Removal of games with active orders"),
  heading("Custom Methods Used", HeadingLevel.HEADING_2),
  bullet("addGame, removeGame, bookGame, cancelOrder"),
  bullet("getAllGames, getAllOrders, listOrdersByGame"),
  bullet("findOrderById, findGameById, buildGameListText, buildOrderListText"),
  bullet("saveAllData, loadGames, loadOrders, saveGames, saveOrders"),
  bullet("encode, decode, addCartItem, refreshCartTable, handleCheckoutCart"),
  heading("Woah Factor", HeadingLevel.HEADING_2),
  paragraph("The program includes a polished colorful GUI, drawn shopping cart icon, cart checkout flow, sample starter inventory, automatic order IDs, encoded file storage, stock restoration after cancellations, selected-row auto-fill, and live search of orders by game."),

  heading("Final Project Report"),
  heading("Introduction", HeadingLevel.HEADING_2),
  paragraph("PixelCart Online Game Store is a Java Swing application that manages an online video game catalog and customer orders. The project demonstrates menu navigation, arrays, File I/O, classes and objects, custom methods, validation, shopping cart logic, and GUI programming."),
  heading("Problem Statement", HeadingLevel.HEADING_2),
  paragraph("Small game shops need a simple way to manage available games, process customer purchases, view order details, cancel orders, and find purchases by game. This project solves that problem with a desktop application."),
  heading("Implementation Summary", HeadingLevel.HEADING_2),
  paragraph("The program uses Java classes to separate responsibilities. Game and Order model system data. CartItem stores temporary shopping cart selections. GameStoreService manages the arrays and business logic. FileStorage handles reading and writing files. GameStoreApp creates the graphical interface."),
  heading("Testing Plan", HeadingLevel.HEADING_2),
  bullet("Add a valid game and confirm it appears in the catalog."),
  bullet("Try adding a duplicate game ID and confirm an error appears."),
  bullet("Add a selected game to the shopping cart."),
  bullet("Checkout the cart and confirm stock decreases."),
  bullet("View an order by ID and confirm all details are shown."),
  bullet("Cancel an order and confirm stock is restored."),
  bullet("Search orders by game ID."),
  bullet("Close and reopen the application to confirm File I/O persistence."),
  heading("Team Contributions", HeadingLevel.HEADING_2),
  bullet("Member 1: GUI design, menu layout, and demo walkthrough."),
  bullet("Member 2: Java classes, arrays, validation, and custom methods."),
  bullet("Member 3: File I/O, reports, presentation slides, and GitHub organization."),

  heading("Presentation Outline"),
  bullet("Slide 1: Title - PixelCart Online Game Store"),
  bullet("Slide 2: Project Idea - Java game store management system"),
  bullet("Slide 3: Objectives - Add, remove, display, buy, view, cancel, search, and save"),
  bullet("Slide 4: System Design - GUI, catalog, orders, cart, and file storage"),
  bullet("Slide 5: Java Concepts - Arrays, classes, custom methods, File I/O, GUI"),
  bullet("Slide 6: Flowchart - Start, load files, select operation, validate, save"),
  bullet("Slide 7: Demo Script - Show catalog, add game, cart, checkout, receipt, cancel"),
  bullet("Slide 8: Team Contributions - State each member's tasks"),
  bullet("Slide 9: Woah Factor - Cart, colors, encoded storage, auto-fill, stock updates"),
  bullet("Slide 10: Conclusion - Complete Java GUI management system"),

  heading("Final Project Demo Script"),
  bullet("Start the program."),
  bullet("Show the available games table."),
  bullet("Select a game from the table."),
  bullet("Enter customer name, email, and quantity."),
  bullet("Add the game to the shopping cart."),
  bullet("Show the shopping cart table and total."),
  bullet("Checkout the cart."),
  bullet("View the order receipt."),
  bullet("Cancel the order."),
  bullet("Show that the stock updates after the order is canceled."),

  heading("Speaker Notes"),
  heading("Opening", HeadingLevel.HEADING_2),
  paragraph("Good morning/afternoon everyone. My project is called PixelCart Online Game Store. It is a Java program that manages a video game store where users can add games, remove games, buy games, use a shopping cart, view orders, cancel orders, and save records using files."),
  heading("Parts I Personally Coded Or Worked On", HeadingLevel.HEADING_2),
  bullet("I worked on the project idea and changed the example from an airline ticketing system to a video game online store."),
  bullet("I organized the required features, such as adding games, removing games, displaying games, buying games, viewing orders, canceling orders, and listing orders by game."),
  bullet("I reviewed and practiced how the main Java classes work together."),
  bullet("I tested the program by compiling it and running the main class."),
  bullet("I practiced the demo steps so I can explain the program during the presentation."),
  bullet("I customized the interface by requesting improvements such as more colors, darker fonts, readable tabs, and a shopping cart feature."),
  paragraph("Optional line to personalize: I personally focused most on: ______________________________."),
  heading("Parts AI Helped Me With", HeadingLevel.HEADING_2),
  paragraph("I used AI as a coding assistant to help speed up development and improve the quality of the project."),
  bullet("Creating the first Java project structure."),
  bullet("Writing and improving the Swing graphical user interface."),
  bullet("Organizing the program into classes such as Game, Order, CartItem, FileStorage, and GameStoreService."),
  bullet("Adding File I/O code for saving and loading records."),
  bullet("Adding validation and error handling."),
  bullet("Improving GUI colors, tables, shopping cart, readability, and tab visibility."),
  bullet("Creating the report, design notes, presentation outline, demo script, and speaker notes."),
  paragraph("Even though AI helped generate and improve parts of the code, I reviewed the project, tested it, asked for changes, and learned how the system works so I can explain it."),
  heading("Q&A Notes", HeadingLevel.HEADING_2),
  paragraph("Question: Why did you use arrays? Answer: Arrays were required for the project, so I used Game[], Order[], and CartItem[] to store records."),
  paragraph("Question: How is data saved? Answer: The program uses File I/O through the FileStorage class. It saves games and orders into .dat files inside the data folder."),
  paragraph("Question: What happens when an order is canceled? Answer: The order status changes to Cancelled, and the quantity is added back to the game stock."),
  paragraph("Question: What did AI help with? Answer: AI helped with code structure, GUI improvements, File I/O, validation, and written deliverables. I reviewed the work, requested changes, tested the program, and learned how to explain the system."),
];

const doc = new Document({
  creator: "PixelCart Team",
  title: "PixelCart Combined Project Documentation",
  description: "Combined Word document for Java final project deliverables.",
  sections: [{ children }],
});

Packer.toBuffer(doc).then((buffer) => {
  const output = path.join(docs, "PixelCart_Combined_Project_Documentation.docx");
  fs.writeFileSync(output, buffer);
  console.log(output);
});
