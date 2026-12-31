# Line Chart in Jetpack Compose

<p>
  <a href="https://kotlinlang.org"><img src="https://img.shields.io/badge/Kotlin-7F52FF?logo=kotlin&amp;logoColor=white" alt="Kotlin"></a>
  <a href="https://developer.android.com/compose"><img src="https://img.shields.io/badge/Jetpack_Compose-4285F4?logo=jetpackcompose&amp;logoColor=white" alt="Jetpack Compose"></a>
  <img src="https://img.shields.io/badge/min_SDK-24-3DDC84?logo=android&amp;logoColor=white" alt="Minimum SDK 24">
  <a href="https://github.com/sponsors/ardakazanci"><img src="https://img.shields.io/badge/Sponsor-EA4AAA?logo=githubsponsors&amp;logoColor=white" alt="Sponsor on GitHub"></a>
  <a href="https://buymeacoffee.com/ardakazanci"><img src="https://img.shields.io/badge/Buy_Me_a_Coffee-Support-FFDD00?logo=buymeacoffee&amp;logoColor=000000" alt="Support on Buy Me a Coffee"></a>
</p>

A smooth line chart drawn on a Compose `Canvas`. Drag across it to select a day.

![Line chart with a marker on the selected day](files/image.png)

[Watch the demo](files/video.webm)

## How it works

- The curve is a smoothed `Path`, colored with `Brush.horizontalGradient`.
- `detectDragGestures` turns the touch position into the nearest day with data.
- The state lives in `ChartRoute`, so [`LineChartCard`](app/src/main/java/com/ardakazanci/chart/feature/chart/ui/components/LineChartCard.kt) only draws what it's given.

## Run it

Clone the repository, open it in Android Studio and run the `app` configuration on a device or emulator with Android 7.0 (API 24) or later.

## Credits

The design is based on [Analytics landscape mode](https://dribbble.com/shots/3188045-Analytics-landscape-mode) on Dribbble.
