const path = require("path");
const PptxGenJS = require("pptxgenjs");

const root = path.resolve(__dirname, "..");
const docs = path.join(root, "docs");

function addTitle(slide, title, subtitle) {
  slide.addText(title, {
    x: 0.55,
    y: 0.35,
    w: 8.8,
    h: 0.6,
    fontFace: "Aptos Display",
    fontSize: 30,
    bold: true,
    color: "182F4C",
    margin: 0,
  });
  if (subtitle) {
    slide.addText(subtitle, {
      x: 0.6,
      y: 1.02,
      w: 8.6,
      h: 0.35,
      fontFace: "Aptos",
      fontSize: 13,
      color: "4A5666",
      margin: 0,
    });
  }
}

function addBullets(slide, bullets, top = 1.55) {
  const rich = bullets.map((text) => ({
    text,
    options: { bullet: { type: "bullet" }, breakLine: true },
  }));
  slide.addText(rich, {
    x: 0.75,
    y: top,
    w: 8.4,
    h: 4.85,
    fontFace: "Aptos",
    fontSize: 18,
    color: "263342",
    breakLine: false,
    fit: "shrink",
    paraSpaceAfterPt: 10,
  });
}

function decorate(slide) {
  slide.background = { color: "F7F9FC" };
  slide.addShape("rect", { x: 0, y: 0, w: 0.18, h: 7.5, fill: { color: "245B8E" }, line: { color: "245B8E" } });
  slide.addShape("rect", { x: 0.18, y: 0, w: 0.05, h: 7.5, fill: { color: "248C7D" }, line: { color: "248C7D" } });
  slide.addText("PixelCart Online Game Store | Java Swing, Arrays, File I/O", {
    x: 0.55,
    y: 6.88,
    w: 8.9,
    h: 0.25,
    fontFace: "Aptos",
    fontSize: 9,
    color: "737F8E",
    align: "right",
    margin: 0,
  });
}

async function createDeck(fileName, slides) {
  const pptx = new PptxGenJS();
  pptx.defineLayout({ name: "CUSTOM", width: 10, height: 7.5 });
  pptx.layout = "CUSTOM";
  pptx.author = "PixelCart Team";
  pptx.company = "Course Final Project";
  pptx.subject = "Java video game online store project";
  pptx.title = fileName.replace(".pptx", "");
  pptx.lang = "en-US";

  for (const [title, subtitle, bullets] of slides) {
    const slide = pptx.addSlide();
    decorate(slide);
    addTitle(slide, title, subtitle);
    addBullets(slide, bullets);
  }
  await pptx.writeFile({ fileName: path.join(docs, fileName) });
}

const conceptSlides = [
  [
    "PixelCart Concept Note",
    "A Java GUI system for a video game online store",
    [
      "Purpose: manage games, orders, cancellations, and saved records.",
      "Theme: video game online store, adapted from the airline booking example.",
      "Users: store clerk, class demonstrator, or small game shop manager.",
      "Core value: one desktop app for catalog and order management.",
    ],
  ],
  [
    "Required Operations",
    "Mapped directly to project rubric requirements",
    [
      "Add, remove, and display available games.",
      "Buy a game, view order details, and cancel an order.",
      "List all orders booked for a specific game.",
      "Store games and orders through encoded file records.",
    ],
  ],
  [
    "Design Overview",
    "Classes, arrays, GUI, and file storage",
    [
      "Game and Order classes model the system records.",
      "GameStoreService contains the main custom methods and validation.",
      "FileStorage loads and saves data from the data folder.",
      "GameStoreApp presents a tab-based Swing menu interface.",
    ],
  ],
  [
    "Woah Factor",
    "Extra polish for demonstration",
    [
      "Auto-generated order IDs for each purchase.",
      "Stock decreases on purchase and restores on cancellation.",
      "Encoded file storage avoids plain readable customer records.",
      "Starter game catalog appears automatically on first launch.",
    ],
  ],
];

const finalSlides = [
  [
    "PixelCart Online Game Store",
    "Final Project Presentation",
    [
      "Java Swing desktop application.",
      "Manages a video game catalog and customer purchases.",
      "Demonstrates arrays, File I/O, classes, objects, and custom methods.",
    ],
  ],
  [
    "System Features",
    "What the program can do",
    [
      "Add, remove, and display games.",
      "Buy games and create order records.",
      "View and cancel orders.",
      "List all orders for a selected game ID.",
    ],
  ],
  [
    "Programming Concepts",
    "Course concepts included in the build",
    [
      "Arrays: Game[] and Order[] store active records.",
      "Classes and objects: Game, Order, service, storage, GUI.",
      "Custom methods: addGame, bookGame, cancelOrder, listOrdersByGame, and more.",
      "File I/O: data persists in games.dat and orders.dat.",
    ],
  ],
  [
    "GUI Navigation",
    "Menu-driven system with tabs",
    [
      "Games tab handles catalog actions.",
      "Orders tab handles purchases, viewing, and cancellations.",
      "Search tab lists orders by game and saves data.",
      "Output panel shows catalog, receipts, results, and errors.",
    ],
  ],
  [
    "Validation And Error Handling",
    "Keeping the system dependable",
    [
      "Prevents duplicate game IDs and missing fields.",
      "Checks price, stock, quantity, and email input.",
      "Stops purchases when stock is unavailable.",
      "Blocks removal of games with active orders.",
    ],
  ],
  [
    "Live Demo Plan",
    "Suggested demonstration sequence",
    [
      "Display the starter catalog.",
      "Add a new game and show it in the list.",
      "Buy the game and copy the generated order ID.",
      "View details, list orders by game, then cancel the order.",
    ],
  ],
  [
    "Team Contributions",
    "Edit names before presenting",
    [
      "Member 1: GUI design, navigation, and demo walkthrough.",
      "Member 2: classes, arrays, methods, and validation.",
      "Member 3: File I/O, reports, slides, and GitHub organization.",
    ],
  ],
  [
    "Conclusion",
    "Project outcome",
    [
      "PixelCart satisfies the required system functionality.",
      "The app is interactive, persistent, and easy to demonstrate.",
      "The project is ready for GitHub submission and presentation practice.",
    ],
  ],
];

Promise.all([
  createDeck("Project_Concept_Note.pptx", conceptSlides),
  createDeck("Final_Project_Presentation.pptx", finalSlides),
]).then(() => {
  console.log("Created presentation files in docs/");
});
