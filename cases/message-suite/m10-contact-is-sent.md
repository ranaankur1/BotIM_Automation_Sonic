# M10 - Contact is sent

| # | Step | Element | Value | If it fails |
|---|---|---|---|---|
| 1 | Public step |  | `Open chat` | Interrupt |
| 2 | Groovy script |  | see script 2 below | Interrupt |
| 3 | Click | `msg_input` |  | Interrupt |
| 4 | Type text |  | `{{msgText}}` | Interrupt |
| 5 | Click | `msg_send` |  | Interrupt |
| 6 | Check element existed | `msg_sent` | Existed | Interrupt |
| 7 | Click | `att_plus` |  | Interrupt |
| 8 | Click | `att_contact` |  | Interrupt |
| 9 | Click | `con_pick` |  | Interrupt |
| 10 | Click | `con_send` |  | Interrupt |
| 11 | Force Wait |  | 5000 ms | Interrupt |
| 12 | Get element attribute into variable | `msg_sent` | `bounds` -> `timeBounds` | Interrupt |
| 13 | Groovy script |  | see script 13 below | Interrupt |

## Script 2

```groovy
def t = "auto " + System.currentTimeMillis().toString().tr("0123456789", "abcdefghij")
androidStepHandler.getGlobalParams().put("msgText", t)
return t
```

## Script 13

```groovy
import org.cloud.sonic.agent.bridge.android.AndroidDeviceBridgeTool
def nums = { s -> (s =~ /\d+/).collect { it as int } }
def boxes = { p -> androidStepHandler.findEleList("xpath", p).collect { e -> nums(e.getAttribute("bounds")) } }
def n = nums(androidStepHandler.getGlobalParams().getString("timeBounds"))
def card = boxes("//android.widget.TextView[starts-with(@text,'Ankur Dibai')]").find { it[1] >= n[3] }
assert card != null : "No contact card below the new text"
def time = boxes("//android.widget.TextView[contains(@text,':')]").find { it[1] >= card[1] }
assert time != null : "No time on the contact card"
def width = AndroidDeviceBridgeTool.getScreenSize(androidStepHandler.getiDevice()).split("x")[0] as int
def gap = width - time[2]
assert gap > width * 0.105 : "No tick, contact was not sent. Gap " + gap
return "Tick found. Gap " + gap + " of width " + width
```
