# Product

<!-- impeccable:product-schema 1 -->

## Platform

web

(One single-file web app, `web/index.html`. It runs as the Android home screen inside a thin WebView wrapper on a Redmi 9A, and as a website on iPad and PC via GitHub Pages. The wrapper does not make the design language native.)

## Users

The owner (Aravindh) and his family, each on their own devices: the owner's Redmi 9A as its home screen, and family phones / iPad / PC through the website. Family members also appear inside the data (people in Workouts, e.g. Madhu; meals cooked for the household). Data is shared between devices through encrypted cloud sync with one sync code.

## Product Purpose

A personal household dashboard that replaces the phone's launcher: everything needed today on one screen (today's tasks, next trip, vehicle alerts, today's meals, must-dos), plus small focused lists behind it. Success is that a glance at the home screen answers "what do I need to do / remember today", and adding or ticking something takes one tap and a few words.

## Positioning

It is the user's own tool, not a productivity product: lists shaped exactly around this household (trips to and from Poy, the family's own dish menu, their car and bike paperwork), on a 2 GB phone, with no account, no ads and no permissions beyond internet. AI is optional and uses the user's own key.

## Operating Context

- **Redmi home screen (primary):** opened on every unlock, glanced at, then a quick tick or one-line add. 720 × 1600 screen, slow 2 GB phone, often in light and dark. Back button closes editing first, then goes up.
- **iPad / PC website (planning):** weekly meal plan, trips and packing lists, vehicle paperwork, on a larger screen; the page keeps a single centred column.
- **Reminders** ring on the phone (alarm stream) for tasks and vehicle documents.

## Capabilities and Constraints

- Modules: To-do (dated tasks, repeat, reminders), Poy checklists (To Poy / From Poy with sections), Travel essentials (sections), Trip planner (trips with dates, sections, copy lists in/out, AI packing list), Workouts (per person: walks; strength as duration + muscle groups), Vehicles (car/bike: service by date or km, document expiry, licences), Meals (lunch/dinner dishes grouped Protein / Fiber / Carbs; week plan by shuffle or AI), Must-Do (list + sections), Search, Settings (backup, cloud sync, Home layout, AI provider/key, reminders test), Apps drawer (phone only).
- Interaction rules the user set: inline editing, no pop-up dialogs; first-tap delete with Undo for items; two-tap delete for sections; drag handles to reorder; Home layout is user-orderable.
- Technical: one HTML file, vanilla JS, data in localStorage, no build step, no external fonts or libraries (the phone app works offline). Must stay fast on a 2 GB MediaTek phone.
- Terminology the user uses: "Poy" (a place they travel to and from), "To Poy" / "From Poy", "Must-Do", "Travel essentials".

## Brand Commitments

Name: Aravi's Daybook, also the launcher label (called HomeDash until 27 Dec 2026). No logo beyond the app icon (`web/icons/`: amber dots and bars on a near-black rounded square). The user said no visual element of the current look is fixed; they have liked: compact density, small icons, clean alignment, amber, Material-style controls.

## Evidence on Hand

Real user data lives only on the devices and in encrypted sync; the repository contains no content to showcase. Do not invent sample data in the shipped app.

## Product Principles

1. Today first: the home screen answers "what now" before anything else.
2. One tap, few words: adding, ticking and editing happen in place.
3. Quiet and fast: nothing decorative that costs speed on the Redmi.
4. Family-shared, owner-shaped: lists fit this household, not a generic template.
5. Private by default: data stays on devices unless sync or AI is turned on.

## Accessibility & Inclusion

Large enough touch targets for one-handed use on the phone; readable in bright daylight and at night (light and dark themes); respects reduced-motion.
