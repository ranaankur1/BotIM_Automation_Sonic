# S7 - About shows the installed version

| # | Step | Element | Value | If it fails |
|---|---|---|---|---|
| 1 | Public step |  | `Open Settings` | Interrupt |
| 2 | Scroll to element | `sup_version` | down, up to 5 times | Interrupt |
| 3 | Get text into variable | `sup_version` | `shownVersion` | Interrupt |
| 4 | Groovy script |  | see script 4 below | Interrupt |
| 5 | Assert contain |  | `{{shownVersion}}` against `{{appVersion}}` | Interrupt |

## Script 4

```groovy
import org.cloud.sonic.agent.bridge.android.AndroidDeviceBridgeTool

def out = AndroidDeviceBridgeTool.executeCommand(androidStepHandler.getiDevice(), "dumpsys package im.thebot.messenger | grep versionName")
def m = (out =~ /versionName=(\S+)/)
assert m.find() : "versionName not found"
androidStepHandler.getGlobalParams().put("appVersion", m.group(1))
return m.group(1)
```
