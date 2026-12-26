# S10 - Notification pop-up is allowed

| # | Step | Element | Value | If it fails |
|---|---|---|---|---|
| 1 | Groovy script |  | see script 1 below | Interrupt |
| 2 | Public step |  | `Open Settings` | Interrupt |
| 3 | Click | `set_notifications` |  | Interrupt |
| 4 | Click | `ntf_message_sw` |  | Interrupt |
| 5 | Click | `popup_btn` |  | Interrupt |
| 6 | Check element existed | `ntf_message_sw` | Existed | Interrupt |
| 7 | Groovy script |  | see script 7 below | Interrupt |

## Script 1

```groovy
def tool = org.cloud.sonic.agent.bridge.android.AndroidDeviceBridgeTool
def d = androidStepHandler.getiDevice()
def p = "android.permission.POST_NOTIFICATIONS"
def out = tool.executeCommand(d, "pm revoke im.thebot.messenger " + p)
def now = tool.executeCommand(d, "dumpsys package im.thebot.messenger | grep " + p + ": | grep granted")
assert now.contains("granted=false") : "Permission not removed: " + out + now
return "Permission removed: " + p
```

## Script 7

```groovy
sleep(2000)
def path = "//android.widget.TextView[@text='Message notifications']/following-sibling::android.view.View[1]"
  def n = (androidStepHandler.findEleList("xpath", path)[0].getAttribute("bounds") =~ /\d+/).collect { it as int }
def img = javax.imageio.ImageIO.read(new ByteArrayInputStream(androidStepHandler.getAndroidDriver().screenshot()))
def c = new java.awt.Color(img.getRGB(n[0] + (n[2] - n[0]).intdiv(4), (n[1] + n[3]).intdiv(2)))
assert c.blue > 150 && c.red < 100 : "Message notifications is still OFF after Allow. Colour " + c
return "Pop-up allowed, Message notifications is ON"
```
