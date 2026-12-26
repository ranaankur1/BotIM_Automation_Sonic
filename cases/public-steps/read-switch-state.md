# Public step: Read switch state

| # | Step | Element | Value | If it fails |
|---|---|---|---|---|
| 1 | Force Wait |  | 2000 ms | Interrupt |
| 2 | Get element attribute into variable | `ntf_contact_sw` | `bounds` -> `swBounds` | Interrupt |
| 3 | Groovy script |  | see script 3 below | Interrupt |

## Script 3

```groovy
import javax.imageio.ImageIO

def n = (androidStepHandler.getGlobalParams().getString("swBounds") =~ /\d+/).collect { it as int }
def img = ImageIO.read(new ByteArrayInputStream(androidStepHandler.getAndroidDriver().screenshot()))
def x = n[0] + (n[2] - n[0]).intdiv(4)
def y = (n[1] + n[3]).intdiv(2)
def c = new java.awt.Color(img.getRGB(x, y))
def state = (c.blue > 150 && c.red < 100) ? "ON" : "OFF"
androidStepHandler.getGlobalParams().put("switchState", state)
return state
```
