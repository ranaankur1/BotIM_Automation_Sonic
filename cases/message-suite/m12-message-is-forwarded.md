# M12 - Message is forwarded

| # | Step | Element | Value | If it fails |
|---|---|---|---|---|
| 1 | Public step |  | `Open chat` | Interrupt |
| 2 | Groovy script |  | see script 2 below | Interrupt |
| 3 | Click | `msg_input` |  | Interrupt |
| 4 | Type text |  | `{{msgText}}` | Interrupt |
| 5 | Click | `msg_send` |  | Interrupt |
| 6 | Check element existed | `msg_sent` | Existed | Interrupt |
| 7 | Long press | `msg_text` | 1500 ms | Interrupt |
| 8 | Click | `menu_forward` |  | Interrupt |
| 9 | Groovy script |  | see script 9 below | Interrupt |
| 10 | Click | `fwd_search` |  | Interrupt |
| 11 | Type text |  | `Ankur Dibai` | Interrupt |
| 12 | Force Wait |  | 3000 ms | Interrupt |
| 13 | Groovy script |  | see script 13 below | Interrupt |
| 14 | Groovy script |  | see script 14 below | Interrupt |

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
def nums = { s -> (s =~ /\d+/).collect { it as int } }
def width = tool.getScreenSize(d).split("x")[0] as int
sleep(1500)
def bar = androidStepHandler.findEleList("xpath", "//android.widget.TextView[contains(@text,'selected')]")[0]
assert bar.getAttribute("text").trim().startsWith("1 ") : "More than one message is selected"
def b = nums(bar.getAttribute("bounds"))
def x = (width * 0.9).toInteger()
def y = (b[1] + b[3]).intdiv(2) - 10
tool.executeCommand(d, "input tap " + x + " " + y)
sleep(2500)
assert tool.getCurrentActivity(d).contains("ForwardActivity") : "Forward screen did not open"
return "Forward screen opened, tapped at " + x + "," + y
```

## Script 13

```groovy
def tool = org.cloud.sonic.agent.bridge.android.AndroidDeviceBridgeTool
def d = androidStepHandler.getiDevice()
def nums = { s -> (s =~ /\d+/).collect { it as int } }
def wh = nums(tool.getScreenSize(d))
def clean = { s -> ("" + s).replaceAll("\\p{Cf}", "").replaceAll("\\p{Z}+", " ").trim() }
def texts = { androidStepHandler.findEleList("xpath", "//android.widget.TextView").collect { e -> [pos: nums(e.getAttribute("bounds")), txt: clean(e.getAttribute("text")), raw: "" + e.getAttribute("text")] } }
def isHim = { it.txt.toLowerCase().startsWith("ankur dibai") }
def row = { texts().findAll { isHim(it) && it.pos[1] > wh[1] * 0.3 && it.pos[1] < wh[1] * 0.85 } }
def chosen = { texts().findAll { it.pos[1] > wh[1] * 0.85 && it.txt } }
def press = { x, y -> tool.executeCommand(d, "input swipe " + x + " " + y + " " + x + " " + y + " 120") }
def used = "nothing"
def seen = 0
for (i in 1..4) { if (chosen()) { break }; def r = row(); seen = r.size(); if (seen == 1) { def b = r[0].pos; def onName = i % 2 == 1; used = onName ? "name" : "circle"; press(onName ? (b[0] + b[2]).intdiv(2) : (wh[0] * 0.92).toInteger(), (b[1] + b[3]).intdiv(2)) }; sleep(2000) }
def picked = chosen()
def info = texts().findAll { it.pos[1] > wh[1] * 0.2 }.take(6).collect { it.raw + " at " + it.pos + " codes " + it.raw.toList().collect { c -> c.codePointAt(0) } }
assert picked.size() == 1 && isHim(picked[0]) : "Contact not selected. Selected: " + picked.collect { it.txt } + ", rows found: " + seen + ", last tapped: " + used + ", screen: " + info
press((wh[0] * 0.9).toInteger(), (picked[0].pos[1] + picked[0].pos[3]).intdiv(2) - 20)
sleep(3000)
assert tool.getCurrentActivity(d).contains("ChatActivity") : "Forward was not sent"
return "Only Ankur Dibai was selected, tapped: " + used + ". Forward sent"
```

## Script 14

```groovy
def tool = org.cloud.sonic.agent.bridge.android.AndroidDeviceBridgeTool
def nums = { s -> (s =~ /\d+/).collect { it as int } }
sleep(5000)
def msg = androidStepHandler.getGlobalParams().getString("msgText")
def all = androidStepHandler.findEleList("xpath", "//android.widget.TextView")
def list = all.collect { e -> [pos: nums(e.getAttribute("bounds")), txt: ("" + e.getAttribute("text")).trim()] }
def same = list.findAll { it.txt == msg.trim() }.sort { it.pos[1] }
assert same.size() == 2 : "Expected the original and the forwarded copy, found " + same.size()
def time = list.findAll { it.txt ==~ /\d+:\d\d.*M/ && it.pos[3] >= same[1].pos[1] }.max { it.pos[1] }
assert time != null : "No time on the forwarded message"
def width = tool.getScreenSize(androidStepHandler.getiDevice()).split("x")[0] as int
def gap = width - time.pos[2]
assert gap > width * 0.105 : "No tick, forward was not sent. Gap " + gap
return "Original and forwarded copy found. Tick found, gap " + gap
```
