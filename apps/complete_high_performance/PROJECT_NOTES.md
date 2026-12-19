# PROJECT_NOTES.md — BNX AI STUDIO

- App Credit: Built with BNX AI STUDIO
- Architecture: React + Express + Gemini (@google/genai) + GitHub Actions APK Factory
- Voice & TTS: Bengali (bn-BD) and English (en-US)
- Safe Storage: Relative URLs & confirmed user-approved deletions


[User Request]: Build a complete, high-performance, single-file HTML5, CSS3, and Vanilla JavaScript **Pro E-Book & Document Reader Web Application** ("BNX READER PRO") designed specifically to be wrapped into a native Android WebView APK later. Do NOT use external build steps or complex bundlers—deliver everything cleanly in a single self-contained HTML structure (using reliable CDNs like PDF.js and JSZip/EPUB.js if needed, with full offline fallback).

Follow every architectural, UI/UX, and functional requirement in strict detail:

### 1. Aesthetics, Theme & Mobile-First Android WebView Lock
- **Theme & Visuals:** Sleek, modern, eye-friendly dark cyberpunk & minimalist reading interface with deep obsidian/slate backgrounds (`#0B0F19`), neon cyan (`#00F0FF`) and gold (`#FFD700`) accents, crisp custom SVG icons (no generic emojis), and smooth GPU-accelerated transitions.
- **Mobile Viewport & Android APK Readiness:**
  - Include `<meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no">` and `overscroll-behavior-y: none` to prevent accidental pull-to-refresh or layout shifting inside Android WebView.
  - Apply `flex-shrink: 0` on all header buttons, navigation bars, icons, and bottom controls so nothing shrinks or overlaps on mobile screens.
  - Ensure all file pickers (`<input type="file" accept=".pdf,.txt,.md,.html,.epub">`) work seamlessly with Android Storage Access Framework / WebView `onShowFileChooser`.

### 2. Multi-Format File Import & Library Management (LocalStorage / IndexedDB)
- **Home Library Dashboard:**
  - Grid/List toggle view of imported books/documents with auto-generated cover thumbnails, file type badges (`PDF`, `EPUB`, `TXT`, `NOTE`), reading progress bars (`%` completed), and "Continue Reading" hero card at the top.
  - **Import Options:**
    1. **Local Device File Upload:** Support `.pdf`, `.txt`, `.md`, `.epub`, and `.html` files directly from phone storage.
    2. **Paste Text / Quick Article Mode:** A modal where users can paste raw text, stories, or Bangla/English articles with a custom title to save directly into their library.
    3. **Pre-loaded Sample Books:** Include 2 built-in sample chapters (one in Bengali and one in English) so the user can test all reader features immediately on first launch.
  - **IndexedDB Persistence:** Store imported books, reading progress (exact scroll position / page number), bookmarks, and highlights in `IndexedDB` / `localStorage` so data persists permanently across app restarts.
  - **Library Organization:** Search bar, filter tabs (`All`, `Reading`, `Favorites`, `Completed`), sort by recent/title, and delete/rename options.

### 3. Distraction-Free Immersive Reader View
- **Tap-to-Toggle HUD:** Tapping the center of the reading screen smoothly hides/shows the top toolbar (Back button, Book Title, Bookmark toggle, Search in book) and bottom control bar (Page/Chapter slider, Progress percentage, Settings trigger, Audio/TTS trigger) for 100% full-screen reading.
- **Page Turn & Scroll Modes:**
  - Allow switching between **Smooth Vertical Scroll** and **Horizontal Paginated Swipe** (with left/right tap zones and touch swipe gesture support).
  - Real-time chapter/page scrubber slider at the bottom with instant jump-to-page.

### 4. Pro Reading Customization Drawer (Live Preview)
- **4 Eye-Comfort Reading Themes:**
  1. **Midnight Dark (`#0B0F19` bg / `#E2E8F0` text)** — Default OLED dark mode.
  2. **Pure AMOLED Black (`#000000` bg / `#CBD5E1` text)** — Battery-saving night mode.
  3. **Warm Sepia (`#F4ECD8` bg / `#3B2F2F` text)** — Paper-like eye comfort.
  4. **Crisp Daylight (`#FFFFFF` bg / `#1E293B` text)** — High-contrast daytime mode.
- **Typography & Layout Controls:**
  - Font Size slider (`14px` to `32px`).
  - Line Height / Spacing selector (`Compact 1.4`, `Balanced 1.7`, `Relaxed 2.1`).
  - Font Family switcher (`System Sans`, `Classic Serif`, `Monospace`, and optimized **Bangla Typography** with `Noto Sans Bengali` / `Hind Siliguri` fallback).
  - Page Margin / Padding width adjustment and Text Alignment (`Left` vs `Justify`).
  - **Blue-Light Night Filter Slider:** An adjustable warm amber overlay (`0%` to `40%` opacity) for late-night reading without straining eyes.

### 5. Built-In Text-to-Speech (TTS Audiobook Mode)
- Integrate the Web Speech API (`window.speechSynthesis`) with automatic language detection (supports both **Bangla `bn-BD` / `bn-IN`** and **English `en-US`**).
- Floating mini audio player bar with Play/Pause, Stop, Speed control (`0.75x`, `1.0x`, `1.25x`, `1.5x`, `2.0x`), and auto-scroll following the spoken paragraph.

### 6. Bookmarks, Highlights, Dictionary & Auto-Scroll
- **Bookmarks & Notes:** One-tap bookmark icon in the top bar that saves exact page/scroll coordinates with timestamps; accessible via a slide-over **Table of Contents & Bookmarks Drawer**.
- **Text Selection Menu:** When selecting text, show a sleek floating popup to **Copy**, **Highlight** (Yellow, Cyan, Pink), or **Add Personal Note**.
- **Hands-Free Auto-Scroll:** A speed-adjustable auto-scroll toggle (`1x` to `5x` smooth pixel scrolling) for hands-free reading.
- **Reading Stats:** Track total reading time, pages read today, and estimated time left in the current book.

### 7. Android APK & GitHub Actions Readiness
- Ensure zero console errors, zero broken external dependencies, clean modular CSS/JS structure inside the single HTML file, and include a minimal `.github/workflows/build-apk.yml` snippet in a collapsible "Export / APK Info" modal inside settings if the user wants to wrap `index.html` into an Android WebView APK via GitHub Actions.