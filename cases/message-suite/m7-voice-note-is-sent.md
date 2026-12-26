# M7 - Voice note is sent

| # | Step | Element | Value | If it fails |
|---|---|---|---|---|
| 1 | Groovy script |  | see script 1 below | Interrupt |
| 2 | Public step |  | `Open chat` | Interrupt |
| 3 | Groovy script |  | see script 3 below | Interrupt |
| 4 | Click | `msg_input` |  | Interrupt |
| 5 | Type text |  | `{{msgText}}` | Interrupt |
| 6 | Click | `msg_send` |  | Interrupt |
| 7 | Check element existed | `msg_sent` | Existed | Interrupt |
| 8 | Check element existed | `btn_mic` | Existed | Interrupt |
| 9 | Force Wait |  | 1000 ms | Interrupt |
| 10 | Groovy script |  | see script 10 below | Interrupt |
| 11 | Check element existed | `btn_mic` | Existed | Interrupt |
| 12 | Force Wait |  | 5000 ms | Interrupt |
| 13 | Get element attribute into variable | `msg_sent` | `bounds` -> `timeBounds` | Interrupt |
| 14 | Groovy script |  | see script 14 below | Interrupt |

## Script 1

```groovy
def tool = org.cloud.sonic.agent.bridge.android.AndroidDeviceBridgeTool
def d = androidStepHandler.getiDevice()
def p = "android.permission.RECORD_AUDIO"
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

## Script 10

```groovy
def tool = org.cloud.sonic.agent.bridge.android.AndroidDeviceBridgeTool
def d = androidStepHandler.getiDevice()
def nums = { s -> (s =~ /\d+/).collect { it as int } }
def box = "//*[contains(@resource-id,'permission_allow_one_time_button') or contains(@resource-id,'permission_allow_button')]"
def mic = "//*[@resource-id='Stream_ComposerRecordAudioButton']"
def n = 0
def holds = 0
def ask = { tool.getCurrentActivity(d).contains("GrantPermissions") }
def allow = { try { androidStepHandler.findEleList("xpath", box)[0].click(); n++ } catch (Exception e) { n = n }; sleep(1500) }
def spot = { def b = nums(androidStepHandler.findEleList("xpath", mic)[0].getAttribute("bounds")); (b[0] + b[2]).intdiv(2) + " " + (b[1] + b[3]).intdiv(2) }
def hold = { def p = spot(); tool.executeCommand(d, "input swipe " + p + " " + p + " 4000"); holds++; sleep(1500) }
hold()
for (i in 1..4) { if (ask()) { allow(); if (!ask()) { hold() } } }
assert !ask() : "Microphone permission box is still open"
return "Mic held for 4 seconds. Holds: " + holds + ", permission boxes: " + n
```

## Script 14

```groovy
def tool = org.cloud.sonic.agent.bridge.android.AndroidDeviceBridgeTool
def nums = { s -> (s =~ /\d+/).collect { it as int } }
def n = nums(androidStepHandler.getGlobalParams().getString("timeBounds"))
def all = androidStepHandler.findEleList("xpath", "//android.widget.TextView[contains(@text,':')]")
def list = all.collect { e -> [pos: nums(e.getAttribute("bounds")), txt: ("" + e.getAttribute("text")).trim()] }.findAll { it.pos[1] >= n[3] }
def len = list.find { it.txt ==~ /\d+:\d\d/ }
assert len != null : "No voice note with a duration below the new text"
def p = len.txt.split(":")
def secs = p[0].toInteger() * 60 + p[1].toInteger()
assert secs >= 2 : "Voice note is too short: " + len.txt
def time = list.findAll { it.txt.endsWith("M") }.max { it.pos[1] }
assert time != null : "No time on the voice note"
def width = tool.getScreenSize(androidStepHandler.getiDevice()).split("x")[0] as int
def gap = width - time.pos[2]
assert gap > width * 0.105 : "No tick, voice note was not sent. Gap " + gap
return "Voice note found, duration " + len.txt + ". Tick found, gap " + gap
```
