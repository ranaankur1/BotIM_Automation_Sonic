# M8 - Document is sent

| # | Step | Element | Value | If it fails |
|---|---|---|---|---|
| 1 | Public step |  | `Open chat` | Interrupt |
| 2 | Groovy script |  | see script 2 below | Interrupt |
| 3 | Click | `att_plus` |  | Interrupt |
| 4 | Click | `att_file` |  | Interrupt |
| 5 | Click | `doc_file` |  | Interrupt |
| 6 | Check element existed | `msg_sent` | Existed | Interrupt |
| 7 | Force Wait |  | 5000 ms | Interrupt |
| 8 | Get element attribute into variable | `msg_sent` | `bounds` -> `timeBounds` | Interrupt |
| 9 | Groovy script |  | see script 9 below | Interrupt |

## Script 2

```groovy
import org.cloud.sonic.agent.bridge.android.AndroidDeviceBridgeTool
def d = androidStepHandler.getiDevice()
  def t = "botimqa" + System.currentTimeMillis().toString().tr("0123456789", "abcdefghij")
  def f = "/storage/emulated/0/Download/" + t + ".txt"
  AndroidDeviceBridgeTool.executeCommand(d, "rm -f /storage/emulated/0/Download/botimqa*.txt")
  AndroidDeviceBridgeTool.executeCommand(d, "echo test > " + f)
  AndroidDeviceBridgeTool.executeCommand(d, "content call --uri content://media --method scan_file --arg " + f)
  androidStepHandler.getGlobalParams().put("msgText", t)
  return AndroidDeviceBridgeTool.executeCommand(d, "ls " + f)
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
