# M1 - Text message is sent

| # | Step | Element | Value | If it fails |
|---|---|---|---|---|
| 1 | Public step |  | `Open chat` | Interrupt |
| 2 | Groovy script |  | see script 2 below | Interrupt |
| 3 | Click | `msg_input` |  | Interrupt |
| 4 | Type text |  | `{{msgText}}` | Interrupt |
| 5 | Click | `msg_send` |  | Interrupt |
| 6 | Check element existed | `msg_sent` | Existed | Interrupt |
| 7 | Force Wait |  | 5000 ms | Interrupt |
| 8 | Get element attribute into variable | `msg_sent` | `bounds` -> `timeBounds` | Interrupt |
| 9 | Groovy script |  | see script 9 below | Interrupt |

## Script 2

```groovy
def id = System.currentTimeMillis().toString().tr("0123456789", "abcdefghij")
def arabic = "\u0645\u0631\u062D\u0628\u0627"
def emoji = "\uD83D\uDE00"
def t = "auto " + id + " Hello " + arabic + " " + emoji
androidStepHandler.getGlobalParams().put("msgText", t)
return t
```

## Script 9

```groovy
import org.cloud.sonic.agent.bridge.android.AndroidDeviceBridgeTool
def n = (androidStepHandler.getGlobalParams().getString("timeBounds") =~ /\d+/).collect { it as int }
def width = AndroidDeviceBridgeTool.getScreenSize(androidStepHandler.getiDevice()).split("x")[0] as int
def gap = width - n[2]
assert gap > width * 0.105 : "No tick, message was not sent. Gap " + gap
return "Tick found. Gap " + gap + " of width " + width
```
