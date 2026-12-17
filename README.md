# ComponentKit

**Laboratory Activity 3: Code-Along - Reusable, Material 3-Themed Component Set**

ITEW4 – Mobile Programming 2

Developed by Jio Perey

December 17, 2026

This is my small UI kit made with Jetpack Compose. It has my own Material 3 theme, dynamic color for Android 12 and up, four reusable components from the code-along, a few animations, and four extra components that I built on my own. Everything is shown on one showcase screen. I will reuse this kit in the next lab.

**Try it in your browser:** [Live demo on Appetize](https://appetize.io/app/b_ndzs3iz2iloomigbahij75nr3e)
(Free plan, so the demo may be unavailable if the monthly minutes run out. You can always run it from the source or the APK.)

---

## Screenshots

| Light mode | Dark mode |
|:---:|:---:|
| <img src="screenshots/01_light_mode.png" width="260" alt="Showcase screen in light mode with my brand colors"> | <img src="screenshots/02_dark_mode.png" width="260" alt="Showcase screen in dark mode with my brand colors"> |
| My brand colors (dynamic color off) | Same screen in dark mode, no code changes |

| Dynamic color (Android 12+) | Card expanded |
|:---:|:---:|
| <img src="screenshots/03_dynamic_color.png" width="260" alt="Showcase screen with dynamic color from the wallpaper"> | <img src="screenshots/04_card_expanded.png" width="260" alt="Showcase screen with the Lab 2-D card expanded"> |
| Colors taken from my wallpaper | The card details slide and fade in, and the arrow turns |

In the dynamic color screenshot, the whole app turns purple because of my wallpaper, even though my brand color is a terracotta brown. Every component changed color by itself, because none of them use fixed colors.

---

## What the app does

- **Dynamic color switch.** Turns wallpaper colors on or off. It is disabled on phones older than Android 12.
- **Name field.** Shows a red error message when the name is longer than 20 characters.
- **Next status / Reset buttons.** Cycle the status chip through Pending → Active → Done, with a color fade.
- **Expandable card.** Tap it to show or hide the details. The arrow rotates.
- **My components.** A search bar, a star rating, an avatar with an online dot, and a Day/Week/Month toggle.

Rotating the phone keeps everything (name, status, card, rating and so on) because the state uses `rememberSaveable`.

---

## The three rules I followed for every component

1. Every component takes `modifier: Modifier = Modifier` and puts it on its outermost element, so the screen that uses it can control its size and spacing.
2. No hard-coded colors, fonts or corner sizes. Everything comes from `MaterialTheme`. That is why dark mode and dynamic color work without any extra code.
3. The components are stateless. They receive values and report changes through callbacks (like `value` + `onValueChange`). All the state lives in `ComponentShowcaseScreen`, and the dynamic color setting lives in `MainActivity` because the theme needs it.

---

## Components

### From the code-along

| Component | What it does |
|---|---|
| `KitButton` | One function for three Material 3 button styles: Filled, Tonal and Outlined |
| `KitTextField` | Outlined text field with an optional error message. The text is stored by the caller. |
| `StatusChip` | Pill that shows Pending, Active or Done. The color fades with `animateColorAsState`. |
| `KitCard` | Expandable card with a title, subtitle, a trailing slot and a details slot. Uses `AnimatedVisibility` and a rotating arrow. |

### My extension components

| Component | What it does | Animation |
|---|---|---|
| `KitSearchBar` | Search field with a clear (×) button that only shows when there is text. Tapping × just calls `onValueChange("")`, so it does not need an extra callback. | `AnimatedVisibility` with fade + scale on the × button |
| `KitRatingBar` | Row of 5 stars made with a `for` loop. Tapping a star reports its number. | `animateColorAsState` on each star (`tertiary` ↔ `outline`) |
| `KitBadgedAvatar` | Circle with initials and an online/offline dot. The initials come from the name field. | `animateColorAsState` on the dot (`primary` ↔ `outline`) |
| `KitSegmentedToggle` | 2–3 options where the selected one is highlighted. Reports the index that was tapped. | Two `animateColorAsState` per option (background and text) |

Every component has `@ThemePreviews`, which shows a Light and a Dark preview side by side.

---

## Project structure

```
app/src/main/java/com/example/componentkit/
├── MainActivity.kt                 holds useDynamic and shows the showcase screen
└── ui/
    ├── theme/
    │   ├── Color.kt                colors from Material Theme Builder (LightColors, DarkColors)
    │   ├── Type.kt                 AppTypography
    │   ├── Shape.kt                AppShapes
    │   └── Theme.kt                AppTheme with dynamic color and a fallback
    ├── components/
    │   ├── KitButton.kt
    │   ├── KitTextField.kt
    │   ├── StatusChip.kt
    │   ├── KitCard.kt
    │   ├── KitSearchBar.kt
    │   ├── KitRatingBar.kt
    │   ├── KitBadgedAvatar.kt
    │   ├── KitSegmentedToggle.kt
    │   └── ThemePreviews.kt        @ThemePreviews annotation and all previews
    └── showcase/
        └── ComponentShowcaseScreen.kt   the only screen, holds all the UI state
```

---

## How dynamic color works in my theme

```kotlin
val colorScheme = when {
    dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
        val context = LocalContext.current
        if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
    }
    darkTheme -> DarkColors
    else -> LightColors
}
```

Dynamic color only exists on Android 12 (API 31, `VERSION_CODES.S`) and newer. My `minSdk` is 24, so the app can run on older phones too. On those phones the condition is false, so it uses my own brand colors instead and does not crash.

---

## Built with

- Android Studio 2026.1.1
- Kotlin 2.2.10
- Jetpack Compose (BOM 2026.02.01) with Material 3
- `material-icons-extended` for the arrow and star icons
- Min SDK 24, tested on my Android phone and on a Pixel 8 Pro emulator (API 37)

## How to run

1. Clone the repo:
   ```
   git clone https://github.com/JioPerey/ComponentKit.git
   ```
2. Open the folder in Android Studio and wait for Gradle sync to finish.
3. Run the `app` configuration on a phone or emulator. Use Android 12 or newer to see dynamic color.

---

## What I learned

- **State hoisting.** I used to put state inside components. Now I understand that a component is easier to reuse when it only shows what it is given and reports events. The screen decides what to do.
- **Color roles.** Material 3 uses roles like `primary`, `onPrimary` and `primaryContainer` instead of color names. Because my components ask for roles, dark mode and dynamic color work automatically.
- **`remember` vs `rememberSaveable`.** `rememberSaveable` keeps the values when the phone rotates.
- **Choosing the right animation API.** `animateColorAsState` / `animateFloatAsState` for one value, `AnimatedVisibility` for something that appears or disappears, and `animateContentSize` for size changes.
- **Derived values.** The avatar initials are calculated from the name field with a `val` instead of being stored as another state, so they can never be out of sync.

## Problems I ran into

- **Theme Builder's `Type.kt`.** I picked fonts in Material Theme Builder, and its `Type.kt` used Google Fonts, which needs another library and a certificates file. I replaced it with the `AppTypography` from the lab.
- **A typo in `libs.versions.toml`.** I wrote `material-icon-extended` instead of `material-icons-extended`, so Gradle could not find the library.
- **Red errors on correct code.** After the failed sync, Android Studio showed `ComposableFunction0` errors even though the project built fine. Syncing the project with Gradle files again fixed it.
- **`&&` in the terminal.** `git add . && git commit` does not work in Windows PowerShell, so I ran the commands one at a time.

---

## Commit history

Each part of the lab has its own commit, in this order:

1. Project setup
2. Part A: custom M3 theme
3. Part B: dynamic color
4. Part C: reusable components
5. Part D: animations
6. Part E: showcase screen
7. Extension: KitSearchBar with animated clear button
8. Extension: KitRatingBar with animated star colors
9. Extension: KitBadgedAvatar with animated online dot
10. Extension: KitSegmentedToggle with animated selection
