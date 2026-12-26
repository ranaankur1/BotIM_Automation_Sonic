# M9 - Location is sent

| # | Step | Element | Value | If it fails |
|---|---|---|---|---|
| 1 | Public step |  | `Open chat` | Interrupt |
| 2 | Groovy script |  | see script 2 below | Interrupt |
| 3 | Click | `msg_input` |  | Interrupt |
| 4 | Type text |  | `{{msgText}}` | Interrupt |
| 5 | Click | `msg_send` |  | Interrupt |
| 6 | Check element existed | `msg_sent` | Existed | Interrupt |
| 7 | Click | `att_plus` |  | Interrupt |
| 8 | Click | `att_location` |  | Interrupt |
| 9 | Groovy script |  | see script 9 below | Interrupt |
| 10 | Force Wait |  | 5000 ms | Interrupt |
| 11 | Get element attribute into variable | `msg_sent` | `bounds` -> `timeBounds` | Interrupt |
| 12 | Groovy script |  | see script 12 below | Interrupt |

## Script 2

```groovy
def t = "auto " + System.currentTimeMillis().toString().tr("0123456789", "abcdefghij")
androidStepHandler.getGlobalParams().put("msgText", t)
return t
```

## Script 9

```groovy
def tool = org.cloud.sonic.agent.bridge.android.AndroidDeviceBridgeTool
def d = androidStepHandler.getiDevice()
def wh = tool.getScreenSize(d).split("x")
def x = (wh[0].toInteger() * 0.5).toInteger()
def y = (wh[1].toInteger() * 0.908).toInteger()
def cmd = "input swipe " + x + " " + y + " " + x + " " + y + " 100"
def box = "//*[contains(@resource-id,'permission_allow_one_time_button') or contains(@resource-id,'permission_allow_button')]"
def n = 0
def taps = 0
def on = { name -> tool.getCurrentActivity(d).contains(name) }
def allow = { try { androidStepHandler.findEleList("xpath", box)[0].click(); n++ } catch (Exception e) { n = n }; sleep(1000) }
def press = { sleep(4000); if (on("MapActivity")) { tool.executeCommand(d, cmd); taps++; sleep(2000) } }
for (i in 1..40) { if (taps > 0 && on("ChatActivity")) { break }; if (on("GrantPermissions")) { allow() } else if (on("MapActivity") && taps < 4) { press() } else { sleep(500) } }
assert taps > 0 && on("ChatActivity") : "Location was not confirmed"
return "Location confirmed. Confirm presses: " + taps + ", permission boxes: " + n
```

## Script 12

```groovy
import org.cloud.sonic.agent.bridge.android.AndroidDeviceBridgeTool
def nums = { s -> (s =~ /\d+/).collect { it as int } }
def boxes = { p -> androidStepHandler.findEleList("xpath", p).collect { e -> nums(e.getAttribute("bounds")) } }
def n = nums(androidStepHandler.getGlobalParams().getString("timeBounds"))
def time = boxes("//android.widget.TextView[contains(@text,':')]").findAll { it[1] >= n[3] }.max { it[1] }
assert time != null : "No location bubble below the new text"
def first = boxes("//android.widget.TextView").findAll { it[1] >= n[3] }.min { it[1] }
def space = first[1] - n[3]
assert space > 150 : "No map picture above the address. Space " + space
def width = AndroidDeviceBridgeTool.getScreenSize(androidStepHandler.getiDevice()).split("x")[0] as int
def gap = width - time[2]
assert gap > width * 0.105 : "No tick, location was not sent. Gap " + gap
return "Map found, space " + space + ". Tick found, gap " + gap
```
