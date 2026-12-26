# M3 - GIF is sent

| # | Step | Element | Value | If it fails |
|---|---|---|---|---|
| 1 | Public step |  | `Open chat` | Interrupt |
| 2 | Groovy script |  | see script 2 below | Interrupt |
| 3 | Click | `msg_input` |  | Interrupt |
| 4 | Type text |  | `{{msgText}}` | Interrupt |
| 5 | Click | `msg_send` |  | Interrupt |
| 6 | Check element existed | `msg_sent` | Existed | Interrupt |
| 7 | Click | `btn_emoji` |  | Interrupt |
| 8 | Click | `gif_tab` |  | Interrupt |
| 9 | Check element existed | `gif_search` | Existed | Interrupt |
| 10 | Groovy script |  | see script 10 below | Interrupt |
| 11 | Force Wait |  | 5000 ms | Interrupt |
| 12 | Get element attribute into variable | `msg_sent` | `bounds` -> `timeBounds` | Interrupt |
| 13 | Groovy script |  | see script 13 below | Interrupt |

## Script 2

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
def wh = tool.getScreenSize(d).split("x")
sleep(5000)
def b = nums(androidStepHandler.findEleList("xpath", "//*[starts-with(@text,'Search KLIPY')]")[0].getAttribute("bounds"))
def x = (wh[0].toInteger() * 0.26).toInteger()
def y = (b[3] + wh[1].toInteger() * 0.05).toInteger()
tool.executeCommand(d, "input tap " + x + " " + y)
sleep(3000)
androidStepHandler.findEleList("xpath", "//*[starts-with(@text,'Message.') or starts-with(@text,'Message\u2026')]")[0].click()
return "First GIF tapped at " + x + "," + y
```

## Script 13

```groovy
def tool = org.cloud.sonic.agent.bridge.android.AndroidDeviceBridgeTool
def d = androidStepHandler.getiDevice()
def nums = { s -> (s =~ /\d+/).collect { it as int } }
def boxes = { p -> androidStepHandler.findEleList("xpath", p).collect { e -> nums(e.getAttribute("bounds")) } }
def n = nums(androidStepHandler.getGlobalParams().getString("timeBounds"))
def time = boxes("//android.widget.TextView[contains(@text,':')]").findAll { it[1] >= n[3] }.max { it[1] }
assert time != null : "No GIF below the new text"
def first = boxes("//android.widget.TextView").findAll { it[1] >= n[3] }.min { it[1] }
def space = first[1] - n[3]
assert space > 150 : "No picture found. Space " + space
def width = tool.getScreenSize(d).split("x")[0] as int
def gap = width - time[2]
assert gap > width * 0.105 : "No tick, GIF was not sent. Gap " + gap
def at = { r, c -> [(width * (0.4 + 0.02 * c)).toInteger(), (n[3] + space * (0.15 + 0.035 * r)).toInteger()] }
def dots = (0..19).collectMany { r -> (0..19).collect { c -> at(r, c) } }
def shot = { def s = d.getScreenshot(); dots.collect { p -> s.getARGB((p[1] * s.width + p[0]) * s.bpp.intdiv(8)) } }
def base = shot()
def moved = (1..5).collect { sleep(500); def now = shot(); (0..399).count { now[it] != base[it] } }.max()
assert moved >= 4 : "The picture does not move, so it is not a GIF"
return "GIF found, space " + space + ". It moves, changed points " + moved + " of 400. Tick found, gap " + gap
```
