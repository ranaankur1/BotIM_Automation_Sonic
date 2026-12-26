# M6 - Camera photo is sent

| # | Step | Element | Value | If it fails |
|---|---|---|---|---|
| 1 | Groovy script |  | see script 1 below | Interrupt |
| 2 | Public step |  | `Open chat` | Interrupt |
| 3 | Groovy script |  | see script 3 below | Interrupt |
| 4 | Click | `att_plus` |  | Interrupt |
| 5 | Click | `att_camera` |  | Interrupt |
| 6 | Groovy script |  | see script 6 below | Interrupt |
| 7 | Click | `cap_input` |  | Interrupt |
| 8 | Type text |  | `{{msgText}}` | Interrupt |
| 9 | Click | `cap_send` |  | Interrupt |
| 10 | Check element existed | `msg_sent` | Existed | Interrupt |
| 11 | Check element existed | `sent_photo` | Existed | Interrupt |
| 12 | Force Wait |  | 5000 ms | Interrupt |
| 13 | Get element attribute into variable | `msg_sent` | `bounds` -> `timeBounds` | Interrupt |
| 14 | Groovy script |  | see script 14 below | Interrupt |

## Script 1

```groovy
def tool = org.cloud.sonic.agent.bridge.android.AndroidDeviceBridgeTool
def d = androidStepHandler.getiDevice()
def p = "android.permission.CAMERA"
def out = tool.executeCommand(d, "pm revoke im.thebot.messenger " + p)
def now = tool.executeCommand(d, "dumpsys package im.thebot.messenger | grep " + p + ": | grep granted")
assert now.contains("granted=false") : "Permission not removed: " + out + now
return "Permission removed: " + p
```

## Script 3

```groovy
def t = "auto " + System.currentTimeMillis().toString().tr("0123456789", "abcdefghij")
androidStepHandler.getGlobalParams().put("msgText", t)
return t
```

## Script 6

```groovy
def tool = org.cloud.sonic.agent.bridge.android.AndroidDeviceBridgeTool
def d = androidStepHandler.getiDevice()
def wh = tool.getScreenSize(d).split("x")
def x = (wh[0].toInteger() * 0.5).toInteger()
def y = (wh[1].toInteger() * 0.833).toInteger()
def cmd = "input swipe " + x + " " + y + " " + x + " " + y + " 100"
def box = "//*[contains(@resource-id,'permission_allow_one_time_button') or contains(@resource-id,'permission_allow_button')]"
def n = 0
def taps = 0
def on = { name -> tool.getCurrentActivity(d).contains(name) }
def allow = { try { androidStepHandler.findEleList("xpath", box)[0].click(); n++ } catch (Exception e) { n = n }; sleep(1000) }
def press = { sleep(2000); if (on("CameraActivity")) { tool.executeCommand(d, cmd); taps++; sleep(3000) } }
for (i in 1..40) { if (on("PreviewActivity")) { break }; if (on("GrantPermissions")) { allow() } else if (on("CameraActivity") && taps < 4) { press() } else { sleep(500) } }
assert on("PreviewActivity") : "Photo was not taken"
return "Photo taken. Capture presses: " + taps + ", permission boxes: " + n
```

## Script 14

```groovy
import org.cloud.sonic.agent.bridge.android.AndroidDeviceBridgeTool
def n = (androidStepHandler.getGlobalParams().getString("timeBounds") =~ /\d+/).collect { it as int }
def width = AndroidDeviceBridgeTool.getScreenSize(androidStepHandler.getiDevice()).split("x")[0] as int
def gap = width - n[2]
assert gap > width * 0.105 : "No tick, message was not sent. Gap " + gap
return "Tick found. Gap " + gap + " of width " + width
```
