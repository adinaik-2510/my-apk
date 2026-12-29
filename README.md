# KesariBAth — Android app

A fully offline Android shift and leave tracker with a romantic, doctor-inspired theme.

## Features
- Morning (6h), Afternoon (6h), and Night (12h) shift toggles; multiple shifts can be selected on one date.
- Leave types: Casual Leave, Sick Leave, Planned Leave, and LOP. A leave selection clears shifts for that date.
- Uses the device's current date and time; navigate dates or open the date picker to edit past/future entries.
- Daily and monthly worked-hour totals, monthly shift count, and leave counts.
- Editable hourly rate (₹/hour), saved on-device, with estimated monthly earnings and morning/afternoon/night pay breakdowns.
- Configurable daily reminder notification. The reminder is scheduled locally and restored after device reboot.
- A romantic feel-good popup after each shift or leave selection.
- All records are stored in a local SQLite database. No internet permission, account, server, or analytics.

## Build
Open this folder in Android Studio and let Gradle sync, then choose **Build > Build Bundle(s) / APK(s) > Build APK(s)**.

- Package: `com.kesaribath.app`
- Minimum Android: 6.0 (API 23)
- Target SDK: 35

## Notes
- Android 13+ asks for notification permission on first launch.
- Reminder defaults to 8:00 PM and can be changed in the app.
- Shift hours are fixed at 6 + 6 + 12. Night duty is counted as 12 hours against the date on which it is logged; it is not split across two calendar dates.
- Monthly totals follow the month of the selected/logged date.
- Estimated earnings are calculated as logged shift hours × the saved hourly rate. They do not automatically account for overtime multipliers, allowances, deductions, or employer-specific payroll rules. Set the rate to 0 until entered if unknown.
