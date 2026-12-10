# G3 Family Plan

A standalone Android/Kotlin spatial app for families to agree on a screen-time budget together. Choose 30, 60, or 90 minutes and allocate five-minute blocks to Learn, Play, and Create. The board shows the time left and prevents overspending. A separate PICO summary window lets the family review the allocation beside the editable board. All values are entered locally. The module runs independently of the existing parent and child Android apps.

## Build and try it

Use JDK 17, Android SDK Platform 35 and Build Tools 35.0.0. The module uses PICO Spatial SDK 6.3.4. From the repository root:

```sh
cd pico
./gradlew :app:testDebugUnitTest :app:assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
adb shell am start -n tech.g3spy.familyplan/.PlanActivity
```

Use an official PICO OS 6 emulator or compatible device for runtime testing. Choose a 30-minute plan, allocate 10 minutes to each activity, and open **Review our plan**. Check that the summary reports zero unallocated minutes. Close it, move five minutes from Play to Create, and review the revised allocation. The unit tests cover adding and returning time, budget changes, full budgets and invalid restored values.
