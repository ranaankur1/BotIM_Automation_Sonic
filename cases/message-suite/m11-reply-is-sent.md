# M11 - Reply is sent

| # | Step | Element | Value | If it fails |
|---|---|---|---|---|
| 1 | Public step |  | `Open chat` | Interrupt |
| 2 | Groovy script |  | see script 2 below | Interrupt |
| 3 | Click | `msg_input` |  | Interrupt |
| 4 | Type text |  | `{{msgText}}` | Interrupt |
| 5 | Click | `msg_send` |  | Interrupt |
| 6 | Check element existed | `msg_sent` | Existed | Interrupt |
| 7 | Long press | `msg_text` | 1500 ms | Interrupt |
| 8 | Click | `menu_reply` |  | Interrupt |
| 9 | Click | `msg_input` |  | Interrupt |
| 10 | Type text |  | `reply-{{msgText}}` | Interrupt |
| 11 | Click | `msg_send` |  | Interrupt |
| 12 | Check element existed | `reply_text` | Existed | Interrupt |
| 13 | Groovy script |  | see script 13 below | Interrupt |

## Script 2

```groovy
def t = "auto " + System.currentTimeMillis().toString().tr("0123456789", "abcdefghij")
androidStepHandler.getGlobalParams().put("msgText", t)
return t
```

## Script 13

```groovy
def tool = org.cloud.sonic.agent.bridge.android.AndroidDeviceBridgeTool
def nums = { s -> (s =~ /\d+/).collect { it as int } }
sleep(5000)
def msg = androidStepHandler.getGlobalParams().getString("msgText")
def all = androidStepHandler.findEleList("xpath", "//android.widget.TextView")
def list = all.collect { e -> [pos: nums(e.getAttribute("bounds")), txt: ("" + e.getAttribute("text")).trim()] }
def rep = list.findAll { it.txt.startsWith("reply-" + msg) }.max { it.pos[1] }
assert rep != null : "Reply message not found"
def quote = list.find { it != rep && it.txt.contains(msg) && it.pos[1] < rep.pos[1] && rep.pos[1] - it.pos[3] < 60 }
assert quote != null : "No quoted message inside the reply, so it is a normal text"
def time = list.findAll { it.txt ==~ /\d+:\d\d.*M/ && it.pos[3] >= rep.pos[1] }.max { it.pos[1] }
assert time != null : "No time on the reply"
def width = tool.getScreenSize(androidStepHandler.getiDevice()).split("x")[0] as int
def gap = width - time.pos[2]
assert gap > width * 0.105 : "No tick, reply was not sent. Gap " + gap
return "Reply found with the quoted message above it. Tick found, gap " + gap
```
