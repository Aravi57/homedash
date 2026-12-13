---
version: 1
slug: "web-index-html"
primary_target: "web/index.html"
related_targets: []
---

Scope: the whole HomeDash app (web/index.html): Home and every module screen, Settings, Search. Visitor mode: Operate.

Audience and job: the owner and family glance at today and tick or add things in one tap, on a Redmi 9A home screen; planning on iPad/PC.

Craft bar named by the user: Google Keep / Google Tasks and Todoist / TickTick.

## Direction contract

THESIS: The category standard, Material 3 executed at the finish of Google Tasks and Todoist: today's work as clean task rows, nothing ornamental. It refuses the current patchwork of mixed sizes, borders and one-off styles.

OWN-WORLD: Material 3 tonal palette from the amber seed, light and dark. Roboto system type on one scale. Flat tonal surfaces, no borders or shadows on rows; cards only where content groups. Circular checkboxes for tasks, square for checklist items; small tonal icon buttons; extended FABs; chips for dates in editors; repeat and reminder shown as compact inline meta on rows (user preference: compact density); red for overdue, primary for today.

STORY: The visitor reads today at a glance, ticks or adds in place, and reaches any list from one consistent grid; every module screen looks and behaves the same way.

FIRST VIEWPORT: Home on a 360-390 px phone: top row of small icon actions, greeting and date (title, not display-huge), the quick-add field (shown only when AI is set up; PRODUCT.md: AI optional), then the Today card with circular-checkbox task rows and a coloured due line; secondary cards (next trip, vehicle alert, meals, must-do) as compact tonal cards; list tiles in a four-column icon grid below (icon above a short label, so all eight module names fit; the user asked for small icon tiles earlier). Primary action: the + in the Today card header.

FORM: canon (the user took the category standard). seed:2cca4c4908b7e54e

FINISH: unreviewed and undocumented is unfinished; this build ends with the finish review, the verdict, DESIGN.md, and every shipping raster carrying its provenance

## Web view (browser only): direction contract

Scope: HomeDash when it runs in a browser (website on laptop, iPad and phone browsers). The Android app keeps the Material 3 contract above; the web layer only switches on when there is no Android bridge. Mode: Operate. User answers: dashboard home plus full module pages; show Today with overdue, week ahead, meals week table, trips, vehicles and must-do at once; avoid empty space, busy-ness, a stretched phone look, and slowness.

THESIS: The household's week laid out like the morning kolam: a grid of dots where every commitment is a dot and finishing it draws the line through. It refuses the stretched phone column and the generic admin card grid.

OWN-WORLD: Rice-flour white on slate at night (light variant: lime-washed courtyard grey with slate ink); turmeric marks today and the live action, kumkum red marks what is due or late, leaf green marks done. Catamaran (Tamil/Latin, self-hosted) for all type, light weight for the large date. Flat panels, dotted rules from the kolam lattice, round dots as the state mark: hollow open, filled done, red ring late.

STORY: On a laptop or iPad the visitor sees today, the week, the meals and what is coming without scrolling, ticks a dot in place, and opens any module as a full page that uses the whole width.

FIRST VIEWPORT: Laptop 1440: a top bar (HomeDash, module links, quick add when AI is set up, search, settings); three columns below: left the large date numeral and Today with overdue; middle the 7-day Week ahead dot grid (tasks, trip bars spanning their days, vehicle due dates); right the meals week table; under the middle and right columns, Next trip, Vehicles and Must-Do panels. iPad: two columns (Today | Week), meals and the panels below. Phone browser: one column, module links as a scrolling strip. Primary action: tick a dot; add with + in Today. Signature move: the Week ahead dot grid, where a done item's dot fills and a turmeric kolam stroke loops through the day's finished dots; a trip is one bar across its days.

Raises kept from declined challengers: state by line form (solid done, dashed pending); guide words naming the span in view on every panel; length is duration (trip bars); the same record furniture everywhere.

FORM: assigned grounded direction, candidate 3 of 7 (kolam dot grid). seed:8e9131cdd37ab385

FINISH: unreviewed and undocumented is unfinished; this build ends with the finish review, the verdict, DESIGN.md, and every shipping raster carrying its provenance

## Budget: direction contract

Scope: the Budget module (renderBudget and its six tabs: Overview, Activity, Budgets, Investments, Analysis, Setup). Mode: Operate. User answers: layout "Side index"; main use is all three equally (add an expense, check what is left, review where it went). Every existing feature and behaviour stays; only the look changes.

THESIS: Budget as a bound account book with a thumb index: a fixed left column holds the money that is true right now (total balance, every account) and the section index; the chosen section fills the page to its right. It refuses the generic finance dashboard of hero card, stat tiles and same-size coloured cards.

OWN-WORLD: the Kolam world unchanged: lime-wash page, rice-flour panels, slate ink, Catamaran, dotted rules, record-row furniture, guide words. Three hues only: turmeric for this month's pace and the live action, kumkum for overspend and money owed, leaf for income and gains. Category colour shrinks to an 8px identity dot; charts are slate tones with turmeric for the lead series. Amounts right-aligned in tabular figures.

STORY: One look at the left column says how much money there is and where; the index moves between sections without losing it; every section reads as ruled lines, not tiles.

FIRST VIEWPORT: PC 1440: left column (balance numeral, accounts as ruled rows, index); right: this month's spent / left / income line with one pace meter, quick-add templates, credit cards, spending by category, recent activity. Phone: balance, then the index as a scrolling strip, then the section. Primary action: the add button in the page bar.

FORM: assigned grounded direction, dealt candidate 5 of 7 (side index), chosen by the user over the dealt lead. seed:68b3dc1bd44ce10e

FINISH: unreviewed and undocumented is unfinished; ends with the finish review, the verdict and DESIGN.md.
