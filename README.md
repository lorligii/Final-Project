PixelArt Online Game Store
Combined Project Documentation
Project Overview
PixelCart is a Java Swing desktop application for managing an online video game store. It lets users add games, remove games, display the catalog, add games to a shopping cart, checkout purchases, view order details, cancel orders, and list all orders connected to one game.
The interface uses a colorful store-style header, tabbed action menus, catalog/order/cart tables, selection-based auto-fill, a shopping cart checkout flow, a receipt/details panel, and a status bar so the demo is easier to follow.
Concepts Covered
●	Menu-driven navigation using GUI tabs and buttons
●	Arrays for catalog, order, and cart management
●	File I/O with encoded .dat files
●	Classes and objects
●	Custom user-defined methods
●	Error handling and validation
●	Graphical user interface with Java Swing
●	Shopping cart workflow for a more realistic online store experience
Project Concept Note
PixelCart Online Game Store is a Java desktop application designed to manage a small digital game shop. The system replaces the airline example with a video game store: games act like flights, and customer purchases act like tickets or bookings.
Main Objectives
●	Add new video games to the store catalog.
●	Remove games when they have no active orders.
●	Display all available games.
●	Process customer purchases with a shopping cart.
●	View order details.
●	Cancel customer orders and return stock.
●	List all orders for a selected game.
●	Store catalog and order records using File I/O.
Design Report
System Modules
●	Game Catalog Module: Adds, removes, and displays games.
●	Shopping Cart Module: Temporarily stores selected games before checkout.
●	Order Module: Creates, views, cancels, and searches game purchases.
●	File Storage Module: Saves and loads catalog/order data from files.
●	GUI Module: Provides tab-based menu navigation, tables, auto-filled IDs, receipt details, shopping cart checkout, and status feedback using Java Swing.
Classes And Objects
●	Game: Stores game ID, title, genre, platform, price, and stock.
●	Order: Stores order ID, game details, customer details, quantity, total, date, and status.
●	CartItem: Stores items temporarily before checkout.
●	GameStoreService: Contains the main business logic and user-defined methods.
●	FileStorage: Handles file reading and writing.
●	SafeFileCodec: Encodes and decodes saved text fields.
●	GameStoreApp: Builds and controls the GUI.
Array Usage
The program uses fixed-size arrays such as Game[], Order[], and CartItem[]. Counters track active records and prevent invalid access.
File I/O
The system writes records to data/games.dat and data/orders.dat. Text fields are encoded before storage and decoded when loaded. This keeps data structured and avoids plain readable storage for customer details.
Error Handling
●	Empty fields
●	Duplicate game IDs
●	Invalid price, stock, and quantity values
●	Invalid email format
●	Orders for unavailable games
●	Cancellation of missing or already cancelled orders
●	Removal of games with active orders
Custom Methods Used
●	addGame, removeGame, bookGame, cancelOrder
●	getAllGames, getAllOrders, listOrdersByGame
●	findOrderById, findGameById, buildGameListText, buildOrderListText
●	saveAllData, loadGames, loadOrders, saveGames, saveOrders
●	encode, decode, addCartItem, refreshCartTable, handleCheckoutCart

The program includes a polished colorful GUI, drawn shopping cart icon, cart checkout flow, sample starter inventory, automatic order IDs, encoded file storage, stock restoration after cancellations, selected-row auto-fill, and live search of orders by game.
Final Project Report
Introduction
PixelCart Online Game Store is a Java Swing application that manages an online video game catalog and customer orders. The project demonstrates menu navigation, arrays, File I/O, classes and objects, custom methods, validation, shopping cart logic, and GUI programming.
Problem Statement
Small game shops need a simple way to manage available games, process customer purchases, view order details, cancel orders, and find purchases by game. This project solves that problem with a desktop application.
Implementation Summary
The program uses Java classes to separate responsibilities. Game and Order model system data. CartItem stores temporary shopping cart selections. GameStoreService manages the arrays and business logic. FileStorage handles reading and writing files. GameStoreApp creates the graphical interface.
Testing Plan
●	Add a valid game and confirm it appears in the catalog.
●	Try adding a duplicate game ID and confirm an error appears.
●	Add a selected game to the shopping cart.
●	Checkout the cart and confirm stock decreases.
●	View an order by ID and confirm all details are shown.
●	Cancel an order and confirm stock is restored.
●	Search orders by game ID.
●	Close and reopen the application to confirm File I/O persistence.
Team Contributions
●	Khaligi: GUI design, menu layout, and demo walkthrough.
●	Andrell: Java classes, arrays, validation, and custom methods.
●	Dorian: File I/O, reports, presentation slides, and GitHub organization.
Final Project Demo Script
●	Start the program.
●	Show the available games table.
●	Select a game from the table.
●	Enter customer name, email, and quantity.
●	Add the game to the shopping cart.
●	Show the shopping cart table and total.
●	Checkout the cart.
●	View the order receipt.
●	Cancel the order.
●	Show that the stock updates after the order is canceled.

