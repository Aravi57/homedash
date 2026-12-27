---
name: Aravi's Daybook
description: A household home-screen dashboard on Material 3 roles, finished in stone, hairlines and brass.
colors:
  # One palette for the app and the browser (light scheme). Dark values live in the sidecar.
  primary: "#8f6100"
  on-primary: "#ffffff"
  primary-container: "#f4e4c1"
  on-primary-container: "#2a1d00"
  secondary: "#57544e"
  secondary-container: "#e9e7e2"
  on-secondary-container: "#1c1b19"
  tertiary: "#2f7a4a"
  error: "#c4312b"
  on-error: "#ffffff"
  error-container: "#f6dcd8"
  on-error-container: "#410e0b"
  surface: "#f5f4f1"
  surface-container-low: "#fdfcfa"
  surface-container: "#efeee9"
  surface-container-high: "#e9e7e2"
  surface-container-highest: "#dfddd7"
  on-surface: "#1c1b19"
  on-surface-variant: "#57544e"
  muted: "#77736b"
  line: "rgba(28, 27, 25, .08)"
  line-strong: "rgba(28, 27, 25, .14)"
  outline: "#8a857c"
  outline-variant: "rgba(28, 27, 25, .12)"
  inverse-surface: "#2a2926"
  inverse-on-surface: "#f2f0eb"
  inverse-primary: "#e9ae3b"
  kolam-line: "#a06b00"
  kolam-done: "#2f7a4a"
  kolam-dot: "rgba(28, 27, 25, .13)"
typography:
  headline-small:
    fontFamily: "Catamaran, system-ui, -apple-system, \"Segoe UI\", Roboto, sans-serif"
    fontSize: "22px"
    fontWeight: 400
    lineHeight: "28px"
  title-large:
    fontFamily: "Catamaran, system-ui, -apple-system, \"Segoe UI\", Roboto, sans-serif"
    fontSize: "22px"
    fontWeight: 500
    lineHeight: "28px"
  title-card:
    fontFamily: "Catamaran, system-ui, -apple-system, \"Segoe UI\", Roboto, sans-serif"
    fontSize: "17px"
    fontWeight: 600
    lineHeight: "24px"
    letterSpacing: "0"
  title-section:
    fontFamily: "Catamaran, system-ui, -apple-system, \"Segoe UI\", Roboto, sans-serif"
    fontSize: "16px"
    fontWeight: 600
    lineHeight: "22px"
  body-large:
    fontFamily: "Catamaran, system-ui, -apple-system, \"Segoe UI\", Roboto, sans-serif"
    fontSize: "16px"
    fontWeight: 400
    lineHeight: "22px"
  body-medium:
    fontFamily: "Catamaran, system-ui, -apple-system, \"Segoe UI\", Roboto, sans-serif"
    fontSize: "13px"
    fontWeight: 400
    lineHeight: "18px"
  label-large:
    fontFamily: "Catamaran, system-ui, -apple-system, \"Segoe UI\", Roboto, sans-serif"
    fontSize: "15px"
    fontWeight: 500
    lineHeight: "20px"
  label:
    fontFamily: "Catamaran, system-ui, -apple-system, \"Segoe UI\", Roboto, sans-serif"
    fontSize: "14px"
    fontWeight: 500
    lineHeight: "20px"
  label-small:
    fontFamily: "Catamaran, system-ui, -apple-system, \"Segoe UI\", Roboto, sans-serif"
    fontSize: "13px"
    fontWeight: 500
    lineHeight: "18px"
  label-medium:
    fontFamily: "Catamaran, system-ui, -apple-system, \"Segoe UI\", Roboto, sans-serif"
    fontSize: "11px"
    fontWeight: 500
    lineHeight: "16px"
  web-display:
    fontFamily: "Catamaran, system-ui, -apple-system, \"Segoe UI\", Roboto, sans-serif"
    fontSize: "44px"
    fontWeight: 400
    lineHeight: "48px"
    letterSpacing: "-0.02em"
  web-page-title:
    fontFamily: "Catamaran, system-ui, -apple-system, \"Segoe UI\", Roboto, sans-serif"
    fontSize: "30px"
    fontWeight: 500
    lineHeight: "36px"
    letterSpacing: "-0.01em"
  web-today-title:
    fontFamily: "Catamaran, system-ui, -apple-system, \"Segoe UI\", Roboto, sans-serif"
    fontSize: "20px"
    fontWeight: 600
    lineHeight: "26px"
  web-brand:
    fontFamily: "Catamaran, system-ui, -apple-system, \"Segoe UI\", Roboto, sans-serif"
    fontSize: "18px"
    fontWeight: 600
    lineHeight: "24px"
    letterSpacing: "0"
  web-section:
    fontFamily: "Catamaran, system-ui, -apple-system, \"Segoe UI\", Roboto, sans-serif"
    fontSize: "17px"
    fontWeight: 600
    lineHeight: "22px"
  web-body:
    fontFamily: "Catamaran, system-ui, -apple-system, \"Segoe UI\", Roboto, sans-serif"
    fontSize: "15px"
    fontWeight: 400
    lineHeight: "21px"
  budget-balance:
    fontFamily: "Catamaran, system-ui, -apple-system, \"Segoe UI\", Roboto, sans-serif"
    fontSize: "36px"
    fontWeight: 600
    lineHeight: "44px"
    letterSpacing: "-0.5px"
    fontFeature: "\"tnum\""
  budget-figure:
    fontFamily: "Catamaran, system-ui, -apple-system, \"Segoe UI\", Roboto, sans-serif"
    fontSize: "20px"
    fontWeight: 600
    lineHeight: "28px"
    fontFeature: "\"tnum\""
  budget-amount:
    fontFamily: "Catamaran, system-ui, -apple-system, \"Segoe UI\", Roboto, sans-serif"
    fontSize: "15px"
    fontWeight: 500
    lineHeight: "20px"
    fontFeature: "\"tnum\""
rounded:
  extra-small: "4px"
  small: "8px"
  control: "10px"
  medium: "12px"
  fab: "14px"
  large: "16px"
  web-card: "18px"
  full: "9999px"
spacing:
  xs: "4px"
  sm: "8px"
  md: "12px"
  gutter: "16px"
  section: "20px"
  target: "44px"
  row: "48px"
  web-bar-x: "24px"
  web-page-x: "28px"
  web-grid-gap: "22px"
  web-lattice: "17px"
components:
  top-app-bar:
    backgroundColor: "{colors.surface}"
    textColor: "{colors.on-surface}"
    typography: "{typography.title-large}"
    height: "56px"
    padding: "0 8px"
  hero-date:
    textColor: "{colors.on-surface}"
    typography: "{typography.headline-small}"
  card:
    backgroundColor: "{colors.surface-container}"
    rounded: "{rounded.large}"
    padding: "4px 0"
  card-head:
    textColor: "{colors.on-surface}"
    typography: "{typography.title-card}"
  row:
    textColor: "{colors.on-surface}"
    typography: "{typography.body-large}"
    rounded: "{rounded.medium}"
    height: "{spacing.row}"
  row-meta:
    textColor: "{colors.muted}"
    typography: "{typography.body-medium}"
  row-meta-today:
    textColor: "{colors.primary}"
  row-meta-late:
    textColor: "{colors.error}"
  section-header:
    textColor: "{colors.on-surface}"
    typography: "{typography.title-section}"
  icon-button:
    textColor: "{colors.on-surface-variant}"
    rounded: "{rounded.control}"
    size: "{spacing.target}"
  icon-button-add:
    backgroundColor: "{colors.primary}"
    textColor: "{colors.on-primary}"
    rounded: "{rounded.medium}"
    size: "40px"
  button-filled:
    backgroundColor: "{colors.primary}"
    textColor: "{colors.on-primary}"
    typography: "{typography.label-large}"
    rounded: "{rounded.control}"
    height: "40px"
    padding: "0 16px"
  button-tonal:
    backgroundColor: "{colors.surface-container-high}"
    textColor: "{colors.on-surface}"
    typography: "{typography.label-large}"
    rounded: "{rounded.control}"
    height: "40px"
    padding: "0 16px"
  button-text:
    textColor: "{colors.primary}"
    typography: "{typography.label-large}"
    rounded: "{rounded.control}"
    height: "40px"
    padding: "0 12px"
  chip:
    textColor: "{colors.on-surface-variant}"
    typography: "{typography.label-small}"
    rounded: "{rounded.small}"
    height: "32px"
  chip-selected:
    backgroundColor: "{colors.surface-container-high}"
    textColor: "{colors.on-surface}"
  input-outlined:
    textColor: "{colors.on-surface}"
    typography: "{typography.body-large}"
    rounded: "{rounded.control}"
    height: "44px"
    padding: "0 12px"
  fab-extended:
    backgroundColor: "{colors.primary}"
    textColor: "{colors.on-primary}"
    typography: "{typography.label-large}"
    rounded: "{rounded.fab}"
    height: "48px"
    padding: "0 16px 0 12px"
  next-trip:
    backgroundColor: "{colors.surface-container-low}"
    textColor: "{colors.on-surface}"
    rounded: "{rounded.large}"
  next-trip-when:
    textColor: "{colors.primary}"
    typography: "{typography.title-large}"
  tile:
    textColor: "{colors.on-surface-variant}"
    typography: "{typography.label-small}"
    rounded: "{rounded.medium}"
    padding: "10px 2px 8px"
  tile-icon:
    backgroundColor: "{colors.surface-container-low}"
    textColor: "{colors.on-surface-variant}"
    rounded: "{rounded.fab}"
    size: "48px"
  snackbar:
    backgroundColor: "{colors.inverse-surface}"
    textColor: "{colors.inverse-on-surface}"
    typography: "{typography.body-medium}"
    rounded: "{rounded.extra-small}"
    height: "48px"
    padding: "4px 8px 4px 16px"
  # Web view (browser only)
  web-top-bar:
    backgroundColor: "{colors.surface}"
    textColor: "{colors.on-surface}"
    padding: "10px 24px"
  web-brand:
    textColor: "{colors.on-surface}"
    typography: "{typography.web-brand}"
  web-nav-link:
    textColor: "{colors.on-surface-variant}"
    typography: "{typography.label-large}"
    rounded: "{rounded.small}"
    padding: "6px 12px"
  web-nav-link-active:
    backgroundColor: "{colors.surface-container-high}"
    textColor: "{colors.on-surface}"
  web-hero-date:
    textColor: "{colors.on-surface}"
    typography: "{typography.web-display}"
  web-page-title:
    textColor: "{colors.on-surface}"
    typography: "{typography.web-page-title}"
  web-panel:
    backgroundColor: "{colors.surface-container-low}"
    rounded: "{rounded.large}"
    padding: "20px"
  web-home-card:
    backgroundColor: "{colors.surface-container-low}"
    rounded: "{rounded.web-card}"
  web-panel-title:
    textColor: "{colors.on-surface}"
    typography: "{typography.title-card}"
  web-guide:
    textColor: "{colors.muted}"
    typography: "{typography.label-small}"
  web-week-day-today:
    backgroundColor: "{colors.surface-container-low}"
    textColor: "{colors.primary}"
    rounded: "{rounded.medium}"
  web-week-dot:
    rounded: "{rounded.full}"
    size: "12px"
  web-week-dot-done:
    backgroundColor: "{colors.kolam-done}"
  web-header-action:
    backgroundColor: "{colors.primary}"
    textColor: "{colors.on-primary}"
    typography: "{typography.label-large}"
    rounded: "{rounded.control}"
    padding: "0 16px"
  # Budget (app and browser): the Expense Tracker layout
  budget-tab:
    textColor: "{colors.on-surface-variant}"
    typography: "{typography.label-large}"
    rounded: "{rounded.small}"
  budget-hero:
    backgroundColor: "{colors.primary-container}"
    textColor: "{colors.on-primary-container}"
    typography: "{typography.budget-balance}"
    rounded: "24px"
    padding: "20px 20px 16px"
  budget-account-tile:
    backgroundColor: "{colors.surface-container}"
    textColor: "{colors.on-surface}"
    rounded: "18px"
    width: "172px"
    height: "104px"
    padding: "12px 14px"
  budget-card:
    backgroundColor: "{colors.surface-container-low}"
    rounded: "{rounded.large}"
    padding: "14px 16px 16px"
  budget-stat:
    backgroundColor: "{colors.surface-container-low}"
    textColor: "{colors.on-surface}"
    typography: "{typography.budget-figure}"
    rounded: "{rounded.large}"
    padding: "12px 14px"
  budget-meter:
    backgroundColor: "{colors.surface-container-highest}"
    rounded: "4px"
    height: "8px"
  budget-category-icon:
    rounded: "{rounded.medium}"
    size: "40px"
  budget-amount:
    textColor: "{colors.on-surface}"
    typography: "{typography.budget-amount}"
---

# Design System: Aravi's Daybook

> **Scope.** Aravi's Daybook has two scoped parts. Sections 1 to 8 below govern the Android app. The browser view, which switches on only when there is no Android bridge (`html.web`), has its own part in the final section, **Web view (browser): Kolam**. Since the stone-and-hairlines layer, both parts share one palette (light and dark), one typeface (Catamaran) and one control shape; the web part differs in layout, the dot lattice, dotted rules and guide words. Where the two disagree, the web section wins in the browser and the app sections win in the app. The Budget module ships in both and is documented once, under Components.

## Overview

**Creative North Star: "The Finished Checklist"**

Aravi's Daybook keeps Material 3's roles (`--md-sys-color-*`) and its row, card and section anatomy, but finishes them in stone, hairlines and brass: warm-grey stone surfaces, 1px inset hairline rings instead of tinted blocks, and amber used as brass, only for the primary action, today, and the one figure that matters on a screen. The job is still consistency: every module screen reads and behaves like every other.

Density is compact by the user's preference: 48px rows, 44px touch targets, 20px icons, one 16px gutter. Depth is a quiet tonal step plus a hairline ring; only things that float (FAB, snackbar) cast a shadow. Colour carries meaning rather than decoration: amber marks today and the add action, red marks late, overspent and armed, green marks done and income, and everything else stays stone.

Type is Catamaran, self-hosted (the app bundles the same latin and latin-ext woff2 files as the website), at three weights in sentence case with tabular figures throughout. Motion is one curve (`cubic-bezier(0.22, 1, 0.36, 1)`), animating colour and transform only, with a 0.97 press scale; reduced-motion removes it.

**Key Characteristics:**
- Material 3 roles on a warm-grey stone palette, full light and dark schemes, shared by app and browser.
- 1px inset hairline rings define cards, panels and selected controls; no tinted blocks.
- 10px corners on controls, 16px on cards and panels, 14px on the FAB.
- Round checkbox for a dated task, square checkbox for a checklist item.
- Amber means today, the primary action and the lead figure; red means late or over; green means done or income.
- 44px touch targets everywhere, visual icon buttons smaller inside them.
- Catamaran at 400, 500 and 600 (300 only for big numerals), sentence case, tabular figures.

## Colors

Stone neutrals with one brass accent and two state hues. Values above are the light scheme; the dark scheme (in the sidecar) swaps every role and is applied by `prefers-color-scheme` or the `data-theme` override.

### Primary
- **Brass** (primary): the filled FAB and filled buttons, the 40px add button, today's due lines, the next-trip countdown, links, the hover colour of names, focus and selection rings. In dark mode it becomes #e9ae3b.
- **Brass Wash** (primary-container): text selection and the few legacy places that still take a primary container. It no longer fills the FAB.

### Secondary
- **Stone Step** (secondary-container, equal to surface-container-high): selected chips, selected segmented buttons, tonal buttons. It is the "selected" tone, never an alert.

### Tertiary
- **Leaf** (tertiary, equal to kolam-done): done states, the live-sync dot, income and gains.

### Error
- **Kumkum Red** (error): overdue meta lines, late headers, armed deletes, overspend and money owed.
- **Blush Alert** (error-container): the vehicle-alert summary card and armed settings options.

### Neutral
- **Stone** (surface): page background, the app bar and the browser top bar.
- **Rice Paper** (surface-container-low): web panels and Home cards, the next-trip card, tile icon squares, Budget cards and stat tiles.
- **Worn Stone** (surface-container): app cards, including the Today card.
- **Step Stone** (surface-container-high): the current nav link, tonal buttons, selected chips.
- **Deep Stone** (surface-container-highest): meter tracks and selected form options.
- **Ink** (on-surface): primary text. **Weathered Ink** (on-surface-variant): icon buttons at rest, tile labels, secondary text. **Muted** (muted, `--hd-muted`): meta lines, counts, guide words, field labels, empty states.
- **Hairline** (line, `--hd-line`): the 1px inset ring on cards, panels, tonal buttons and tile icons, and the top bar's bottom rule. **Strong Hairline** (line-strong, `--hd-line-strong`): chip strokes, today's week column. **Outline** and **Outline Variant**: input strokes and dotted rules.
- **Dark Stone** (inverse-surface) with **Chalk** text (inverse-on-surface): the snackbar, whose action uses inverse-primary.

### Named Rules
**The Brass Rule.** Amber is the primary action, today, and the one figure that matters on a screen. It is never a background block behind ordinary content.

**The Primary-Means-Today Rule.** Primary on a meta line or header means "due today"; error red means "late". No other row text is coloured.

**The Hairline Rule.** Surfaces separate by a small tonal step plus a 1px inset ring in `--hd-line`. Never a tinted band and never a heavier border.

**The Quiet Delete Rule.** Delete icons sit in on-surface-variant at rest. Red appears only when a delete is armed.

## Typography

**Display Font:** none in the app; the largest text is the Budget balance numeral (36px) and the 22px Home date.
**Body Font:** Catamaran (with system-ui, -apple-system, "Segoe UI", Roboto, sans-serif), self-hosted variable woff2.

**Character:** One Tamil/Latin humanist sans at three working weights: 400 to read, 500 to label, 600 to title. Sentence case everywhere, no added tracking on UI text, tabular figures on the whole body.

### Hierarchy
- **Headline small** (400, 22px/28px): the Home date.
- **Title large** (500, 22px/28px): the app bar title; also the next-trip countdown in primary.
- **Title card** (600, 17px/24px): card heads, panel titles.
- **Title section** (600, 16px/22px): section headers.
- **Body large** (400, 16px/22px): row titles, inputs.
- **Body medium** (400, 13px/18px): the page default, greeting, snackbar.
- **Label large** (500, 15px/20px): buttons, the extended FAB, nav links.
- **Label** (500, 14px/20px): field labels in muted.
- **Label small** (500, 13px/18px; tile labels 13px/16px): guide words, counts on the web, tile labels.
- **Label medium** (500, 11px/16px): counts in the app.

### Named Rules
**The Three Weights Rule.** Text is 400, 500 or 600. Weight 300 is reserved for large date numerals; 700 is not used.

**The Sentence Case Rule.** No uppercase and no letter-spacing on labels, guide words, column heads or counts; tracking is negative only on numerals 30px and larger.

## Layout

A single column on an 8dp grid with a 16px gutter (`max(16px, safe-area inset)`), bottom padding that clears the FAB. At 760px and wider the page becomes one centred 680px column; the FAB and snackbar follow it. The home tile grid is four equal columns on phones and switches at 600px to fixed 96px columns that fill from the left.

Vertical rhythm: 12px between Home blocks, 20px above a section header, rows 48px minimum, the top app bar 56px and sticky.

### Named Rules
**The One Left Edge Rule.** Card heads and section headers share one left edge with row text beneath them; sub-sections indent 8px.

**The 44 Target Rule.** Every tappable icon is a 44px target even when its visual is smaller. Checkboxes are 44px targets around a small box.

## Elevation & Depth

Flat with hairlines. Cards and panels sit one tonal step off the page and carry a 1px inset ring (`box-shadow: inset 0 0 0 1px var(--hd-line)`); that ring is an edge, not a lift. Shadows exist only on elements that float above the page.

### Shadow Vocabulary
- **Hairline ring** (`box-shadow: inset 0 0 0 1px var(--hd-line)`): cards, panels, tonal buttons, the current nav link, tile icons.
- **FAB** (`box-shadow: 0 4px 12px rgba(0,0,0,.16)`): the app's floating add button.
- **Snackbar** (`box-shadow: 0 4px 8px 3px rgba(0,0,0,.12), 0 1px 3px rgba(0,0,0,.20)`): the snackbar at rest.

### Named Rules
**The Only-Floaters-Cast Rule.** A drop shadow means "this sits above the page and moves independently". If it scrolls with the content, it gets at most a hairline ring.

## Shapes

Radius by size. Extra-small (4px) for the snackbar and the square checklist checkbox; small (8px) for chips and web nav links; control (10px) for buttons, icon buttons, inputs and selects; medium (12px) for tiles, the 40px add button and row hover layers; 14px for the FAB and tile icon squares; large (16px) for cards and panels; full for round checkboxes, category icons and dots. Strokes are 1px: hairline rings on surfaces, a line-strong stroke on chips, outline on inputs; 2px marks focus and selection.

### Named Rules
**The Two Checkbox Rule.** A round checkbox is a task (it has a date, repeat or reminder); a square checkbox is a checklist item.

**The Radius By Size Rule.** Small controls take 8 to 10px, cards and panels 16px; nothing in the stone layer is a full pill except dots and round icons.

## Components

### Top app bar
Small and quiet. 56px, sticky, stone background flush to the screen edge, a back icon then the title in title-large (500, 22px), trailing 44px icon buttons with 10px corners.

### Home hero
Icon actions on top, then the date as headline-small, then the greeting (hidden when empty).

### Cards / Containers
- **Corner Style:** large (16px).
- **Background:** surface-container in the app; surface-container-low on the web.
- **Shadow Strategy:** the hairline ring only (see Elevation).
- **Internal Padding:** 4px vertical; the card head holds a title-card title, a count and trailing tools.
- **Today mark:** the Today card's title is preceded by an 8px turmeric dot ringed in a 1px turmeric line (the kolam dot, which marks today and only today).

### Rows
- **Anatomy:** 44px checkbox target, then a body-large title over a muted meta line.
- **Meta colour:** muted by default; primary when due today; error when late.
- **Dividers:** none between rows.

### Section headers
title-section (600, 16px) in on-surface, a count, and trailing tools. On the trip page, section headers are a surface-container-high step with a hairline ring, not a coloured band.

### Buttons
- **Shape:** control (10px), 40px tall, label-large (500, 15px), 16px side padding.
- **Filled:** primary on on-primary. **Tonal:** surface-container-high with a hairline ring. **Text:** primary text.
- **Press:** scales to 0.97 over 120ms on the shared curve.
- **Icon buttons:** 44px targets, 10px corners, 20px glyphs in on-surface-variant; the add variant is a 40px primary square with 12px corners and a 22px icon.

### Chips
- **Style:** 8px corners, 1px line-strong stroke, transparent fill.
- **State:** selected fills surface-container-high and keeps the stroke.

### Inputs / Fields
- **Style:** outlined, 44px, 10px corners, body-large.
- **Labels:** label (500, 14px) in muted above the field.

### Extended FAB
48px, 14px corners, primary fill with on-primary label-large text and a 20px icon, padding 0 16px 0 12px, the FAB shadow.

### Next trip
The countdown is the figure on Home: a surface-container-low card with a hairline ring and 16px corners, a neutral icon, and the "when" set in primary at 500 22px/28px with no pill behind it.

### List tiles
Icon above a short label: a 48px surface-container-low icon square with a hairline ring and 14px corners, on-surface-variant icon, a 500 13px/16px label in on-surface-variant; tiles have 12px corners.

### Snackbar
Inverse-surface with inverse-on-surface body-medium, 4px corners, 48px minimum, the snackbar shadow, an inverse-primary Undo.

### Budget (signature)
The Expense Tracker inside Aravi's Daybook, kept in the Expense Tracker's own layout: tabs across the top, a coloured balance card, account tiles and rounded summary cards. It ships in the app and the browser with the same layout; only the grids widen on larger screens.

- **Tabs:** Overview, Activity, Budgets, Investments, Analysis and Setup sit as a single row of chips under the page bar, scrolling sideways on narrow screens; the open tab is the selected chip.
- **Balance card (Overview):** a primary-container card with 24px corners and 20px 20px 16px padding: "Total balance" in label-large at 80%, the balance at 600 36px/44px tabular, a note line beneath, then a three-column strip (Income, Spent, Net this month) on a translucent surface inset with 16px corners.
- **Account tiles:** a sideways-scrolling row of 172px by 104px tiles in surface-container with 18px corners; each shows the name, a small type badge (secondary-container), the balance at 600 20px/26px and, for cards, the owed and available lines. The tile being edited gets a 1px primary border.
- **Cards:** every other block (Quick add, Credit cards, Spending this month, Recent activity, each budget, each holding, charts) is a surface-container-low card with 16px corners, a title-medium heading and a trailing text link. At 900px and wider the Overview cards sit in two columns; budgets go two-up from 760px; holdings two-up from 760px and three-up from 1200px.
- **Stat tiles:** headline figures (Investments, Analysis) are surface-container-low tiles with 16px corners, a label-medium label over a 600 20px/28px tabular value; two per row, four (six on Analysis) at 900px and wider.
- **Meters:** budget bars are 8px tracks in surface-container-highest with 4px ends; the fill is green, turns primary near the limit and red past it. Category bars on Overview and Analysis are 6px.
- **Category icons:** a 40px rounded square (32px small) tinted with the category's own colour at 15% and the icon in that colour; transfers use indigo.
- **Rows:** transactions use the shared row, a description over a category and account line, the amount right-aligned at 500 15px tabular: on-surface for spending, green for income.
- **Charts:** monthly bars in green (income) and red (spending); savings halves green up and red down; the investment donut uses each type's colour on a surface-container-highest track.
- **Add transaction:** the page bar's 44px add icon button, in the app and the browser.
- **Entry:** the amount field is a 600 40px/52px tabular numeral centred over a 2px underline that turns primary on focus; options and category choices are 48px tiles with 14px corners and an outline-variant border, selected in secondary-container with a primary border.
- **Hover (fine pointers only):** account tiles, templates and options take an outline border.

**The Two Hue Rule (Budget).** Green is income, gains and budgets in hand; red is spending in charts, overspend, owed and negative. Primary marks a budget close to its limit and the selected option. Category colour tints only its own icon.

### State layers and motion
- **Curve:** `--hd-ease: cubic-bezier(0.22, 1, 0.36, 1)` for every transition; colour and transform only.
- **Durations:** 150ms for colour, 120ms for the press transform.
- **Press:** buttons, chips and the FAB scale to 0.97; nothing else.
- **Reduced motion:** every animation and transition is removed.

## Do's and Don'ts

### Do:
- **Do** take every colour from the `--md-sys-*` roles plus `--hd-muted`, `--hd-line` and `--hd-line-strong`, so both schemes come for free.
- **Do** edge cards, panels and selected controls with a 1px inset hairline ring.
- **Do** give controls 10px corners, cards and panels 16px.
- **Do** colour a meta line primary for today and error for late, and nothing else.
- **Do** use a round checkbox for tasks and a square one for checklist items.
- **Do** make every tappable icon a 44px target and keep rows at 48px minimum.
- **Do** set money and counts in tabular figures, right-aligned in rows.
- **Do** keep motion to colour and transform on the one curve, and let reduced-motion remove it.

### Don't:
- **Don't** fill a section header or card with a tinted colour band; use a surface step and a hairline.
- **Don't** put a drop shadow on anything that scrolls with the page; only the FAB and snackbar cast one.
- **Don't** set labels, guide words or column heads in uppercase or with added tracking.
- **Don't** use amber as a background block; it is the action, today and the lead figure.
- **Don't** colour delete red at rest; red is for armed deletes, late items, overspend and the vehicle alert.
- **Don't** give a category its own coloured tile or bar; its colour is an 8px identity dot.

## Web view (browser): Kolam

Applies only under `html.web` (a browser with no Android bridge: laptop, iPad and phone browsers). It uses the same stone palette as the app (the frontmatter colours; dark values in the sidecar) and the three kolam tokens (`--kolam-dot`, `--kolam-line`, `--kolam-done`). Web-only tokens are the `web-*` keys in the frontmatter.

### Overview

**Creative North Star: "The Morning Kolam"**

The household's week laid out like the morning kolam: a lattice of dots where every commitment is a dot, finishing it fills the dot leaf green, and a turmeric line loops through the day's finished dots. It refuses both the stretched phone column and the generic admin card grid: on a laptop the visitor sees today, the week, the meals and what is coming at once, and every module opens as a full-width page.

Material is stone: a warm-grey page with rice-paper panels edged by hairline rings, and dotted rules (the kolam lattice drawn as a line) dividing rows, days and table lines inside them. Colour is state: turmeric marks today and the live action, kumkum red marks what is due or late, leaf green marks done.

Type is Catamaran throughout, self-hosted (latin and latin-ext variable woff2 from `web/fonts/`, `font-display: swap`), with the Home date the one large moment.

**Key Characteristics:**
- The shared stone palette, light and dark.
- The Week ahead as a dot grid on a 17px dot lattice; done dots threaded by a turmeric loop.
- Round dots as the state mark: hollow open, filled leaf-green done, red ring due, dashed turmeric trip.
- The kolam dot (8px turmeric, ringed) marks today, and only today.
- Every panel head carries guide words naming the span in view.
- Dotted 1px rules divide rows, days and table lines; panels are edged by a hairline ring.
- Whole-width pages; header actions replace floating buttons from 900px.

### Colors

The stone palette of the app, with three state hues: turmeric, kumkum and leaf.

- **Turmeric Ink** (primary): turmeric as text: today's day head, trip-bar labels, "soon" meta, links, hover text, the header action fill.
- **Turmeric Stroke** (kolam-line): turmeric as line: the kolam loop, the kolam dot marking today, the trip-bar outline, the dashed trip dot.
- **Leaf Green** (kolam-done): the filled done dot.
- **Kumkum Red** (error): the due ring on vehicle and licence dates, due labels, overdue meta, the "Overdue" divider in Today.
- **Lattice Dot** (kolam-dot): the dot lattice behind the Week ahead.
- **Stone** (surface): page and the sticky top bar. **Rice Paper** (surface-container-low): every Home panel and card, and today's week column. **Muted**: guide words, day and column heads, counts.

**The Turmeric Split Rule.** Turmeric text uses the primary token (darker by day, for contrast); turmeric strokes and small marks use `--kolam-line`. Never set text in `--kolam-line`.

**The Three Hues Rule.** Turmeric is today and the live action, kumkum is due or late, leaf is done. No other hue carries meaning, and none is used for decoration.

### Typography

**Display Font:** Catamaran (with system-ui, -apple-system, "Segoe UI", Roboto, sans-serif)
**Body Font:** Catamaran (same stack)

**Character:** One Tamil/Latin humanist sans across the browser view: a numeral-led date for the day, 600 for titles, 500 for labels and plain 400 for reading.

- **Display** (400, 44px/48px, -0.02em): the Home date; in the customisable Home grid it scales with its card (`clamp(22px, 11cqi, 60px)`, line 1.05).
- **Page title** (500, 30px/36px, -0.01em): module page titles.
- **Today title** (600, 20px/26px): the Today card title. **Panel title** (title-card, 600 17px/24px): every other panel.
- **Brand** (600, 18px/24px): "Aravi's Daybook" in the top bar.
- **Section** (600, 17px/22px): section headers on module pages.
- **Body** (400, 15px/21px): week labels, meals table, empty states.
- **Nav** (label-large, 500 15px/20px): module links.
- **Guide** (label-small, 500 13px/18px, sentence case, muted): guide words, the Today count, day heads, meal column heads; the "Overdue" divider in red.

**The Guide Words Rule.** Every Home panel head pairs its title (left) with guide words (right, baseline-aligned) that name the span or state in view. Guide words state the span or state, never a slogan.

### Layout

Whole-width pages with a 28px side gutter (24px in the top bar), 22px gaps on the Home grid, and safe-area insets honoured.

- **Home at 1200px and wider:** two tracks, a 300–360px left column (date, Today with overdue, Must-Do) and a fluid main column. In the main column, the Week ahead runs full width over a row of Meals (1.5fr) beside Trips and Vehicles (at least 280px).
- **1199px and below:** the week becomes an agenda, one day per row, the trip lane is hidden and trips appear as dashed-dot rows on their days.
- **1100px and below:** Home stacks to one column; module links move to their own horizontally scrolling row in the top bar.
- **900px and wider:** module pages go multi-column, the floating add buttons become header actions, and Budget's cards go two-up.
- **720px and below:** one column, 16px gutters, quick-add drops to its own full-width row, the back button returns.

**The Whole Width Rule.** In the browser no page is a centred phone column; module pages fill the width with columns that avoid breaking a section across them.

### Elevation & Depth

Flat with hairlines. Panels and cards sit one tonal step off the page with a 1px inset hairline ring; nothing on the page casts a drop shadow except the shared snackbar. The sticky top bar is opaque stone with a 1px hairline beneath (`box-shadow: 0 1px 0 var(--hd-line)`). Today's day column is marked by a rice-paper fill and a 1px line-strong inset ring, not a lift.

### Shapes

Panels have 16px corners; Home cards in the web grid (Today, meals, next trip) keep 18px; nav links have 8px corners; controls 10px; the today day column 12px; record icons are 34px circles. Rows lose their corners and divide with 1px dotted rules.

**The Dot Is The State Rule.** A 12px round dot with a 2px stroke carries every week item's state: hollow is open, filled leaf green is done, a kumkum ring is a due date, a dashed turmeric ring is a trip day.

### Components

#### Top bar
Sticky, opaque stone, a hairline bottom rule: brand, the module links (quiet 8px-corner links in on-surface-variant; the current page, `aria-current`, takes a surface-container-high step with a hairline ring), the quick-add field (44px, hidden when AI is not set up), then search and settings icon buttons.

#### Panels
Rice paper, 16px corners, a hairline ring, 20px padding, a head of panel title plus guide words. A title that leads to a module is a button that turns turmeric on hover. Empty states are one plain sentence that opens the module.

#### Week ahead (signature)
Seven day columns separated by dotted vertical rules over the dot lattice; today carries the rice-paper fill, the line-strong ring and a turmeric head led by the kolam dot. Each task is a dot button (role checkbox) beside a two-line label; ticking fills the dot. After render, each day's finished dots are looped and threaded by a turmeric stroke drawn from the rendered row positions. Reduced-motion removes the draw.

**The Week-as-Kolam Rule.** The Week ahead is a dot grid, never a calendar of cards: hollow open, filled leaf-green done, kumkum ring due, dashed turmeric trip, and a turmeric loop threading the finished dots of each day.

**The Length Is Duration Rule.** A trip is one bar spanning exactly the days it covers in the trip lane above the grid. Where the lane is hidden (below 1200px), the trip repeats as a dashed dot on each of its days.

#### Meals table
Fixed layout, a day column, Lunch and Dinner columns, dotted row rules, sentence-case muted column heads; today's row is washed in turmeric with its day in turmeric ink.

#### Record rows (Trips, Vehicles, Must-Do)
**The Same Furniture Rule.** Every Home panel lists records the same way: a full-width button row, dotted rule between rows, a 34px circle icon, a 600 name over muted meta lines (turmeric when soon, kumkum when due or expired). Must-Do reuses the week's dot rows so it ticks in place.

#### Header actions
**The Header Actions Rule.** At 900px and wider, a page's floating add button is replaced by a button in the page bar: a primary-filled 10px-corner button with its label (Budget keeps its 44px add icon button). Below 900px the FAB or icon button returns.

#### Interaction floor
**The Fine Pointer Rule.** Hover styles apply only under `(hover: hover) and (pointer: fine)`. The browser also gets the mobile-native floor: no tap highlight, no text-size adjust, `touch-action: manipulation` and no text selection on buttons, 16px inputs so phones do not zoom. Pages switch instantly (no fade).

### Do's and Don'ts

#### Do:
- **Do** scope every web-only rule under `html.web` and restyle through the shared roles plus the kolam tokens, so the app is untouched.
- **Do** mark state with the dot: hollow open, leaf-green done, kumkum ring due, dashed turmeric trip.
- **Do** mark today with the kolam dot, and nothing else with it.
- **Do** give every Home panel a title and guide words naming the span or state in view.
- **Do** set turmeric text in the primary token and turmeric strokes in `--kolam-line`.
- **Do** reuse the record-row furniture (34px circle icon, 600 name, meta lines, dotted rule) for any new Home panel.
- **Do** gate hover styles behind a fine pointer and give reduced-motion a still week.

#### Don't:
- **Don't** render the web view as a centred phone column or as a grid of generic admin cards.
- **Don't** put drop shadows on panels; edge them with a hairline ring and divide inside them with dotted rules.
- **Don't** set text in `--kolam-line`; it is a stroke colour.
- **Don't** use a colour outside turmeric, kumkum and leaf to mean state.
- **Don't** float add buttons over a page at 900px and wider; put the action in the page bar.

### Nature colours and glass cards (27 Dec 2026, web only, last wins)

- **Background:** a still inline picture of green and blue curves (`--lv-wash`), a step darker than the cards. The user asked for no movement and almost no white. The curves have crisp edges on purpose: seen through the frost they make the cards read as glass.
- **Cards:** paler frosted sheets (`--frost`) with a sheen from the top left, a lit rim and a deep shadow, in leaf green (`--glass-green`), sky blue (`--glass-blue`) or aqua (`--glass-aqua`). The list "which card is which colour" in the CSS sets who gets what. The top bar and the note page use `--glass-pale`; tiles inside a card use `--glass-strong`.
- **Greeting card:** the one deep card, green into blue with white text (`--hero`).
- **Accent:** deep leaf green replaces black for buttons and the current tab (pale green in dark). Red stays for overdue and important.
- **Frost traps `position: fixed`.** Anything fixed inside a frosted card is placed against the card, not the screen. That is why the phone Notes list has `--frost: none`.
- **Dragged rows stay solid** (`--glass-solid`). Budget old keeps its own Expense Tracker theme.

#### Depth (27 Dec 2026)
Light comes from above, and three levels carry the 3D look, all as variables in the same block:
- `--glass-shadow` with `--slab`: cards are thick slabs, with a lit top edge, a shaded bottom, a solid 5px lower edge and layered shadows.
- `--raise`: small buttons, the chosen tab, note rows, board cards and tiles stand up from the surface.
- `--sink`: input boxes, the tab strip, progress tracks and today's column are pressed in.

Main buttons are keys (`--key-edge`) that go down 3px when pressed. The background curves are layered sheets with their own shadows, drawn inside the still SVG. Hovering a Home card deepens its shadow; the card itself never moves. `.wboard` and `.work-right` scroll, which cuts shadows off, so they have padding taken back by a negative margin.
