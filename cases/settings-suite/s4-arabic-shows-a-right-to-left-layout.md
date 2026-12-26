# S4 - Arabic shows a right-to-left layout

| # | Step | Element | Value | If it fails |
|---|---|---|---|---|
| 1 | Public step |  | `Open Settings` | Interrupt |
| 2 | Click | `set_language` |  | Interrupt |
| 3 | Click | `lang_arabic` |  | Interrupt |
| 4 | Click | `lang_select_btn` |  | Interrupt |
| 5 | Force Wait |  | 2000 ms | Interrupt |
| 6 | Check element existed | `set_title_ar` | Existed | Interrupt |
| 7 | Get element attribute into variable | `set_title_ar` | `bounds` -> `titleBounds` | Interrupt |
| 8 | Groovy script |  | see script 8 below | Interrupt |
| 9 | Click | `set_language_ar` |  | Interrupt |
| 10 | Click | `lang_english` |  | Interrupt |
| 11 | Click | `lang_select_btn` |  | Interrupt |
| 12 | Force Wait |  | 2000 ms | Interrupt |
| 13 | Check element existed | `set_account` | Existed | Interrupt |

## Script 8

```groovy
import org.cloud.sonic.agent.bridge.android.AndroidDeviceBridgeTool

def n = (androidStepHandler.getGlobalParams().getString("titleBounds") =~ /\d+/).collect { it as int }
def width = AndroidDeviceBridgeTool.getScreenSize(androidStepHandler.getiDevice()).split("x")[0] as int
def centre = (n[0] + n[2]) / 2
assert centre > width / 2 : "Title is not on the right side"
return "Title centre " + centre + " of width " + width
```
