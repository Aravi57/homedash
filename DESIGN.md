---
name: HomeDash
description: A household home-screen dashboard in Material 3, finished to the standard of Google Tasks and Keep.
colors:
  primary: "#7c5800"
  on-primary: "#ffffff"
  primary-container: "#ffdea8"
  on-primary-container: "#271900"
  secondary-container: "#f7dfbb"
  on-secondary-container: "#261904"
  error: "#ba1a1a"
  on-error: "#ffffff"
  error-container: "#ffdad6"
  on-error-container: "#410002"
  surface: "#fff8f2"
  surface-container-low: "#faf2e7"
  surface-container: "#f4ece1"
  surface-container-high: "#eee6db"
  surface-container-highest: "#e9e1d6"
  on-surface: "#1f1b13"
  on-surface-variant: "#4e4639"
  outline: "#807667"
  outline-variant: "#d1c5b4"
  inverse-surface: "#353027"
  inverse-on-surface: "#f8efe3"
  inverse-primary: "#f3bf5b"
typography:
  headline-small:
    fontFamily: "Roboto, \"Google Sans\", system-ui, -apple-system, \"Segoe UI\", sans-serif"
    fontSize: "24px"
    fontWeight: 400
    lineHeight: "32px"
    letterSpacing: "0"
  title-large:
    fontFamily: "Roboto, \"Google Sans\", system-ui, -apple-system, \"Segoe UI\", sans-serif"
    fontSize: "22px"
    fontWeight: 400
    lineHeight: "28px"
    letterSpacing: "0"
  title-emph:
    fontFamily: "Roboto, \"Google Sans\", system-ui, -apple-system, \"Segoe UI\", sans-serif"
    fontSize: "18px"
    fontWeight: 500
    lineHeight: "24px"
  title-section:
    fontFamily: "Roboto, \"Google Sans\", system-ui, -apple-system, \"Segoe UI\", sans-serif"
    fontSize: "16px"
    fontWeight: 500
    lineHeight: "22px"
  title-medium:
    fontFamily: "Roboto, \"Google Sans\", system-ui, -apple-system, \"Segoe UI\", sans-serif"
    fontSize: "16px"
    fontWeight: 500
    lineHeight: "24px"
  body-large:
    fontFamily: "Roboto, \"Google Sans\", system-ui, -apple-system, \"Segoe UI\", sans-serif"
    fontSize: "16px"
    fontWeight: 400
    lineHeight: "24px"
  body-medium:
    fontFamily: "Roboto, \"Google Sans\", system-ui, -apple-system, \"Segoe UI\", sans-serif"
    fontSize: "14px"
    fontWeight: 400
    lineHeight: "20px"
  label-large:
    fontFamily: "Roboto, \"Google Sans\", system-ui, -apple-system, \"Segoe UI\", sans-serif"
    fontSize: "14px"
    fontWeight: 500
    lineHeight: "20px"
  label-medium:
    fontFamily: "Roboto, \"Google Sans\", system-ui, -apple-system, \"Segoe UI\", sans-serif"
    fontSize: "12px"
    fontWeight: 500
    lineHeight: "16px"
rounded:
  extra-small: "4px"
  small: "8px"
  medium: "12px"
  large: "16px"
  full: "9999px"
spacing:
  xs: "4px"
  sm: "8px"
  md: "12px"
  gutter: "16px"
  section: "20px"
  target: "44px"
  row: "48px"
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
  hero-greeting:
    textColor: "{colors.on-surface-variant}"
    typography: "{typography.body-medium}"
  quick-add:
    backgroundColor: "{colors.surface-container-high}"
    textColor: "{colors.on-surface}"
    typography: "{typography.body-large}"
    rounded: "{rounded.full}"
    height: "52px"
    padding: "0 4px 0 16px"
  card:
    backgroundColor: "{colors.surface-container-low}"
    rounded: "{rounded.large}"
    padding: "4px 0"
  card-today:
    backgroundColor: "{colors.surface-container}"
    rounded: "{rounded.large}"
    padding: "4px 0"
  card-head:
    textColor: "{colors.on-surface}"
    typography: "{typography.title-emph}"
    height: "52px"
    padding: "6px 8px 0 16px"
  row:
    textColor: "{colors.on-surface}"
    typography: "{typography.body-large}"
    rounded: "{rounded.medium}"
    height: "{spacing.row}"
    padding: "0 8px 0 4px"
  row-meta:
    textColor: "{colors.on-surface-variant}"
    typography: "{typography.body-medium}"
  row-meta-today:
    textColor: "{colors.primary}"
  row-meta-late:
    textColor: "{colors.error}"
  row-done:
    textColor: "{colors.on-surface-variant}"
  checkbox-checklist:
    rounded: "{rounded.extra-small}"
    size: "20px"
  checkbox-task:
    rounded: "{rounded.full}"
    size: "20px"
  checkbox-checked:
    backgroundColor: "{colors.primary}"
    textColor: "{colors.on-primary}"
  section-header:
    textColor: "{colors.on-surface}"
    typography: "{typography.title-section}"
    height: "40px"
    padding: "0 0 0 16px"
  section-header-group:
    textColor: "{colors.primary}"
    typography: "{typography.title-emph}"
  icon-button:
    textColor: "{colors.on-surface-variant}"
    rounded: "{rounded.full}"
    size: "{spacing.target}"
  icon-button-add:
    backgroundColor: "{colors.primary}"
    textColor: "{colors.on-primary}"
    rounded: "{rounded.full}"
    size: "{spacing.target}"
  button-filled:
    backgroundColor: "{colors.primary}"
    textColor: "{colors.on-primary}"
    typography: "{typography.label-large}"
    rounded: "{rounded.full}"
    height: "40px"
    padding: "0 20px"
  button-tonal:
    backgroundColor: "{colors.secondary-container}"
    textColor: "{colors.on-secondary-container}"
    typography: "{typography.label-large}"
    rounded: "{rounded.full}"
    height: "40px"
    padding: "0 20px"
  button-text:
    textColor: "{colors.primary}"
    typography: "{typography.label-large}"
    rounded: "{rounded.full}"
    height: "40px"
    padding: "0 12px"
  button-danger:
    backgroundColor: "{colors.error}"
    textColor: "{colors.on-error}"
    typography: "{typography.label-large}"
    rounded: "{rounded.full}"
    height: "40px"
    padding: "0 20px"
  chip:
    textColor: "{colors.on-surface-variant}"
    typography: "{typography.label-large}"
    rounded: "{rounded.small}"
    height: "32px"
    padding: "0 12px 0 8px"
  chip-selected:
    backgroundColor: "{colors.secondary-container}"
    textColor: "{colors.on-secondary-container}"
  input-outlined:
    textColor: "{colors.on-surface}"
    typography: "{typography.body-large}"
    rounded: "{rounded.small}"
    height: "44px"
    padding: "0 12px"
  panel:
    backgroundColor: "{colors.surface-container}"
    rounded: "{rounded.large}"
    padding: "8px 0 4px"
  segmented-button:
    textColor: "{colors.on-surface}"
    typography: "{typography.label-large}"
    rounded: "{rounded.full}"
    height: "40px"
  segmented-button-selected:
    backgroundColor: "{colors.secondary-container}"
    textColor: "{colors.on-secondary-container}"
  fab-extended:
    backgroundColor: "{colors.primary-container}"
    textColor: "{colors.on-primary-container}"
    typography: "{typography.label-large}"
    rounded: "{rounded.large}"
    height: "56px"
    padding: "0 20px 0 16px"
  summary-card:
    backgroundColor: "{colors.surface-container-low}"
    textColor: "{colors.on-surface}"
    rounded: "{rounded.large}"
    padding: "14px 16px"
  summary-card-when:
    backgroundColor: "{colors.primary-container}"
    textColor: "{colors.on-primary-container}"
    typography: "{typography.label-large}"
    rounded: "{rounded.large}"
    padding: "6px 12px"
  summary-card-alert:
    backgroundColor: "{colors.error-container}"
    textColor: "{colors.on-error-container}"
    rounded: "{rounded.large}"
    padding: "14px 16px"
  tile:
    textColor: "{colors.on-surface}"
    typography: "{typography.label-medium}"
    rounded: "{rounded.medium}"
    padding: "10px 2px 8px"
  tile-icon:
    backgroundColor: "{colors.secondary-container}"
    textColor: "{colors.on-secondary-container}"
    rounded: "{rounded.large}"
    size: "48px"
    padding: "12px"
  snackbar:
    backgroundColor: "{colors.inverse-surface}"
    textColor: "{colors.inverse-on-surface}"
    typography: "{typography.body-medium}"
    rounded: "{rounded.extra-small}"
    height: "48px"
    padding: "4px 8px 4px 16px"
---

# Design System: HomeDash

## Overview

**Creative North Star: "The Finished Checklist"**

HomeDash is Material 3 done properly, at the finish of Google Tasks, Keep and Todoist: today's work as clean, flat task rows on warm tonal surfaces, with nothing ornamental. Every colour, type style, corner and curve comes from one token set (`--md-sys-*`, generated from the amber seed #F2B84B) that follows the device's light or dark setting. The system replaced an earlier patchwork of mixed sizes, borders and one-off styles; its job is consistency, so every module screen reads and behaves like every other.

Density is compact by the user's preference: 48px rows, 44px touch targets on 36px-looking icon buttons, small icons, one 16px gutter. Depth comes from tone, not lines or shadows; a row is text on a surface, a card is a slightly darker surface, and only things that float (FAB, snackbar) cast a shadow. Colour carries meaning rather than decoration: amber primary marks today and the add action, red marks overdue and armed deletes, and everything else stays in the warm neutral ramp.

Type is Roboto from the system stack, never a web font (the phone app works offline on a 2 GB device), on one Material scale with two local title steps. Motion is restrained to a single authored moment, the checkbox tick, plus the M3 page-enter and snackbar slide; reduced-motion removes all of it.

**Key Characteristics:**
- Material 3 tonal palette from an amber seed, full light and dark schemes.
- Flat 48px rows with no dividers; tonal cards only where content groups.
- Round checkbox for a dated task, square checkbox for a checklist item.
- Primary means today; error means late or armed.
- 44px touch targets everywhere, visual icon buttons smaller inside them.
- One left edge: headers and row text align on the 16px gutter.
- Roboto system type on one scale; no display-size text in the app.

## Colors

A warm amber Material 3 scheme: one primary accent on cream-to-umber neutrals, with error red reserved for lateness and danger. Values above are the light scheme; the dark scheme (in the sidecar) swaps every role and is applied by `prefers-color-scheme` or the `data-theme` override.

### Primary
- **Harvest Amber** (primary): checked checkboxes, the filled `+` add button in card and section headers, today's due lines and today's section headers, group headings, links, focus rings, the caret and native accent colour. In dark mode it becomes the light amber #f3bf5b.
- **Pale Marigold** (primary-container): the extended FAB, the next-trip "when" pill, text selection. Its on-colour (on-primary-container) is the deep brown text on it.

### Secondary
- **Wheat Cream** (secondary-container): selected chips, selected segmented buttons, the pressed keep-awake toggle, list-tile icon squares, tonal buttons. It is the "selected / navigational" tone, never an alert.

### Error
- **Signal Red** (error): overdue meta lines and late section headers, armed delete buttons, the danger button.
- **Blush Alert** (error-container): the vehicle-alert summary card and armed settings options.

### Neutral
- **Warm Paper** (surface): page background and the sticky top app bar.
- **Parchment** (surface-container-low): cards, summary cards, stats, the tile hover state.
- **Linen** (surface-container): the Today card, panels (inline forms, settings groups) and sub-cards; one step darker than ordinary cards.
- **Sandstone** (surface-container-high): the quick-add field and the search field.
- **Umber Ink** (on-surface): primary text. **Bark** (on-surface-variant): meta lines, counts, unchecked checkbox strokes, icon buttons at rest, placeholders.
- **Driftwood** (outline): outlined input and segmented-button strokes, the strike-through colour on done rows. **Dune** (outline-variant): chip strokes, card-foot and table dividers, scrollbar thumb.
- **Dark Roast** (inverse-surface) with **Cream** text (inverse-on-surface): the snackbar, whose action uses inverse-primary.

### Named Rules
**The Primary-Means-Today Rule.** Primary amber on a meta line or section header means "due today"; error red means "late". No other row text is coloured.

**The Tonal Step Rule.** Surfaces separate by tone alone: surface, then surface-container-low for cards, surface-container for the Today card and panels, surface-container-high for fields. Never add a border to tell two surfaces apart.

**The Quiet Delete Rule.** Delete icons sit in on-surface-variant at rest. Red appears only when a delete is armed (the first tap of a two-tap section delete).

## Typography

**Display Font:** none; the app has no display-size text.
**Body Font:** Roboto (with "Google Sans", system-ui, -apple-system, "Segoe UI", sans-serif)

**Character:** One humanist sans at Material sizes, regular for reading and medium for anything that labels or titles. It reads as the phone's own UI because it is the phone's own face.

### Hierarchy
- **Headline small** (400, 24px/32px): the Home date, the largest text in the app.
- **Title large** (400, 22px/28px): the top app bar title on module screens.
- **Title emph** (500, 18px/24px): card titles (Today), the first heading of a group, the next-trip destination.
- **Title section** (500, 16px/22px): section headers, panel headings, summary-card headings (vehicle alert, meals).
- **Title medium** (500, 16px/24px): sub-section titles.
- **Body large** (400, 16px/24px; 22px line in rows): row text, inputs, quick-add and search.
- **Body medium** (400, 14px/20px): the page default, row meta lines, greeting, empty states, panel copy, snackbar.
- **Label large** (500, 14px/20px): buttons, chips, segmented buttons, FAB, the "Lists" label above the tiles.
- **Label medium** (500, 12px/16px): counts, field labels, tile labels, the keep-awake note.

Numbers that change (counts, meta dates, stats, countdowns, the trip "when") use tabular figures.

### Named Rules
**The One Scale Rule.** Every text style is one of the nine steps above; no ad-hoc sizes, no added letter-spacing on UI text, no uppercase. (The sync code, a machine string, is the one monospace exception.)

**The Title, Not Display Rule.** Nothing on any screen exceeds headline-small (24px). The Home date is a title for the day, not a poster.

## Layout

A single column on an 8dp grid with a 16px gutter (`max(16px, safe-area inset)`), bottom padding of 96px plus the safe area so the FAB never covers the last row. At 760px and wider the page becomes one centred 680px column; the FAB and snackbar follow that column. The home tile grid is four equal columns (gap 8px vertical, 6px horizontal) on phones and switches at 600px to fixed 96px columns that fill from the left, so tiles keep their size on iPad and PC.

Vertical rhythm: 12px between Home blocks (quick-add, summary cards), 20px above a section header and 6px below it, 20px above the "Lists" label. Rows are 48px minimum; the top app bar is 56px and sticky.

### Named Rules
**The One Left Edge Rule.** Card heads and section headers start at 16px; rows inside cards indent 4px so the 44px checkbox target puts row text on a shared line beneath them. Sub-sections indent 8px.

**The 44 Target Rule.** Every tappable icon is a 44px target even when its visual is 36px (section and card tools) or 40px (app bar, hero). Checkboxes are 44px targets around a 20px box.

## Elevation & Depth

Flat and tonal. Rows, cards, panels and tiles have no shadow and no border; depth is the tonal step between surface roles. Shadows exist only on elements that float above the page, plus the filled button's hover lift.

### Shadow Vocabulary
- **Level 2** (`box-shadow: 0 1px 2px rgba(0,0,0,.18), 0 2px 6px 2px rgba(0,0,0,.10)`): filled button on hover only.
- **Level 3** (`box-shadow: 0 4px 8px 3px rgba(0,0,0,.12), 0 1px 3px rgba(0,0,0,.20)`): the extended FAB and the snackbar at rest.

### Named Rules
**The Only-Floaters-Cast Rule.** A shadow means "this sits above the page and moves independently". If it scrolls with the content, it is flat.

## Shapes

Material corners by role. Extra-small (4px) for the square checklist checkbox and the snackbar; small (8px) for chips, outlined inputs and the focus ring; medium (12px) for rows (their hover layer), tiles and settings options; large (16px) for cards, panels, summary cards, the FAB and tile icon squares; full for buttons, icon buttons, segmented buttons, the quick-add and search fields, and the round task checkbox. Strokes are 1px and live only on controls (chips, outlined inputs, segmented buttons) and the card-foot divider; a 2px stroke marks focus on inputs and the unchecked checkbox box.

### Named Rules
**The Two Checkbox Rule.** A round checkbox is a task (it has a date, repeat or reminder); a square checkbox is a checklist item. The shape tells you which kind of list you are in.

## Components

### Top app bar
Small and quiet. 56px, sticky, surface background flush to the screen edge, a back icon then the title in title-large, trailing 44px icon buttons. The search screen puts a full-pill search field (44px, surface-container-high, body-large) in the bar.

### Home hero
Three icon actions on top (search, settings, keep-awake toggle), then the date as headline-small, then the greeting in body-medium on-surface-variant beneath it. The keep-awake toggle is a plain icon button that fills with secondary-container when pressed; a label-medium primary note confirms "Screen stays on".

### Quick-add field
An M3 search-style field: 52px full pill on surface-container-high, a 22px leading icon, body-large input with on-surface-variant placeholder, a 44px trailing icon button. While AI parses, the leading icon pulses.

### Cards / Containers
- **Corner Style:** large (16px).
- **Background:** surface-container-low; the Today card one step darker (surface-container); sub-cards surface-container.
- **Shadow Strategy:** none (see Elevation).
- **Border:** none; an optional card-foot is separated by a 1px outline-variant line.
- **Internal Padding:** 4px vertical; the 52px card head pads 16px left, holding a title-emph title, a label-medium count and trailing tools (the filled `+` is the primary action).

### Rows
- **Anatomy:** 44px checkbox target, then text: body-large title (22px line), body-medium meta line below with inline 14px icons for repeat and reminder, gap 2px by 10px.
- **Meta colour:** on-surface-variant by default; primary when due today; error when late.
- **Done:** title turns on-surface-variant with an outline-coloured strike-through.
- **Hover:** a 4% on-surface layer on a 12px corner. No dividers between rows. Drag handles sit at 55% opacity (on Home's Today list they appear only on hover or focus).
- **Checkbox:** 20px box, 2px on-surface-variant stroke; square (4px) for checklist items, round for tasks. Checked fills primary with an on-primary check.

### Section headers
title-section in on-surface (primary for a group's first heading at title-emph, primary for "today" headers, error for late, on-surface-variant for plain ones), a label-medium count, and trailing tools: 44px targets with a 36px visual and 20px icons. Disabled tools are removed, so an empty section shows only `+`.

### Buttons
- **Shape:** full pill, 40px tall, label-large.
- **Filled:** primary on on-primary, 20px side padding; hovers to shadow level 2.
- **Tonal:** secondary-container. **Text:** primary text, 12px padding. **Danger:** error fill.
- **Icon buttons:** on-surface-variant glyphs (24px, 20px in tools); the add variant fills primary. Hover is an 8% on-surface tint in the button's inner shape.
- **Disabled:** 38% opacity.

### Chips
- **Style:** 32px, small (8px) corners, 1px outline-variant stroke, transparent fill, label-large in on-surface-variant, an 18px primary leading icon. Used for dates, people, documents and muscle groups in editors.
- **State:** selected (`.on` or `aria-pressed`) fills secondary-container and drops the stroke.

### Inputs / Fields
- **Style:** outlined, 44px (40px inside an editing row), 1px outline stroke, small (8px) corners, transparent fill, body-large, 12px padding.
- **Focus:** stroke becomes 2px primary (padding drops 1px so text does not move); no outer glow.
- **Labels:** label-medium on-surface-variant above the field.

### Panels
Inline forms and settings groups: surface-container, large corners, title-section heading, body-medium on-surface-variant copy, 12px gap between fields, actions row 8px gap. Options are 48px rows; an armed option turns error-container.

### Segmented buttons
Full-pill outlined group (1px outline), 40px segments in label-large divided by 1px outline; the selected segment fills secondary-container.

### Extended FAB
56px, large (16px) corners, primary-container with on-primary-container label-large text and a 24px icon, padding 0 20px 0 16px, shadow level 3. Fixed bottom-right; it rises 64px when a snackbar shows.

### Home summary cards
Next trip, vehicle alert, meals and must-do share one anatomy: large corners, 14px by 16px padding, 14px gap, a 24px leading icon, title then body-medium lines. Next trip and meals sit on surface-container-low with a primary icon; the trip's "when" is a primary-container pill. The vehicle alert alone uses error-container, because it is a warning. None outranks the Today card.

### List tiles
Four-column grid, icon above a short label. Each tile: transparent at rest, medium (12px) corners, hover or focus to surface-container-low; a 48px secondary-container icon square with large corners around a 24px icon; label-medium label in on-surface, centred, one line. A primary badge (18px pill, label-medium) shows counts.

### Snackbar
Inverse-surface with inverse-on-surface body-medium, extra-small (4px) corners, 48px minimum, shadow level 3, an inverse-primary text action (Undo). Slides up from below the screen.

### State layers and motion
- **State layers:** a currentColor layer at 8% on hover (hover-capable devices only) and 10% on press, fading over 200ms.
- **Easing:** M3 standard `cubic-bezier(0.2, 0, 0, 1)` for state changes; emphasized-decelerate `cubic-bezier(0.05, 0.7, 0.1, 1)` for things arriving (page enter, snackbar, check mark).
- **Page enter:** 300ms fade with an 8px rise.
- **Reduced motion:** every animation and transition is removed.

**The One Tick Moment Rule.** The checkbox is the only authored motion: the box presses to 86% scale, fills primary over 200ms, and the check scales in from 40% over 300ms. Nothing else on a row animates.

## Do's and Don'ts

### Do:
- **Do** take every colour, type style and corner from the `--md-sys-*` tokens, and give every new screen both the light and dark scheme for free by using roles, never raw hex.
- **Do** colour a meta line primary for today and error for late, and nothing else.
- **Do** use a round checkbox for tasks and a square one for checklist items.
- **Do** make every tappable icon a 44px target and keep rows at 48px minimum.
- **Do** separate surfaces by tonal step (surface, container-low, container, container-high).
- **Do** start new screens with the shared parts: small top app bar, section headers with tools, flat rows, panels for inline forms, an extended FAB for the screen's primary add.
- **Do** keep motion to the tick moment, state layers and arrivals, and let reduced-motion remove it all.

### Don't:
- **Don't** put dividers between rows or borders around cards; strokes belong to chips, outlined inputs and segmented buttons.
- **Don't** put a shadow on anything that scrolls with the page; only the FAB, snackbar and a hovered filled button cast one.
- **Don't** set text larger than headline-small (24px) or outside the nine-step scale.
- **Don't** load web fonts or icon fonts; Roboto comes from the system and icons are inline Material SVG paths.
- **Don't** colour delete red at rest; red is for armed deletes, late items and the vehicle alert.
- **Don't** let a summary card outrank the Today card with a stronger fill; only the vehicle alert uses a container colour, because it is a warning.
