# M4 - Gallery photo is sent

| # | Step | Element | Value | If it fails |
|---|---|---|---|---|
| 1 | Public step |  | `Open chat` | Interrupt |
| 2 | Groovy script |  | see script 2 below | Interrupt |
| 3 | Click | `att_plus` |  | Interrupt |
| 4 | Click | `att_gallery` |  | Interrupt |
| 5 | Click | `gal_photo` |  | Interrupt |
| 6 | Force Wait |  | 2000 ms | Interrupt |
| 7 | Click coordinate | `gal_next` |  | Interrupt |
| 8 | Click | `cap_input` |  | Interrupt |
| 9 | Type text |  | `{{msgText}}` | Interrupt |
| 10 | Click | `cap_send` |  | Interrupt |
| 11 | Check element existed | `msg_sent` | Existed | Interrupt |
| 12 | Check element existed | `sent_photo` | Existed | Interrupt |
| 13 | Force Wait |  | 5000 ms | Interrupt |
| 14 | Get element attribute into variable | `msg_sent` | `bounds` -> `timeBounds` | Interrupt |
| 15 | Groovy script |  | see script 15 below | Interrupt |

## Script 2

```groovy
import org.cloud.sonic.agent.bridge.android.AndroidDeviceBridgeTool
def d = androidStepHandler.getiDevice()
  def sh = { c -> AndroidDeviceBridgeTool.executeCommand(d, c) }
  def id = System.currentTimeMillis().toString().tr("0123456789", "abcdefghij")
  def f = "/storage/emulated/0/DCIM/botimqa" + id + ".png"
  def img = new java.awt.image.BufferedImage(600, 600, java.awt.image.BufferedImage.TYPE_INT_RGB)
  def g = img.createGraphics()
  g.setColor(java.awt.Color.ORANGE)
  g.fillRect(0, 0, 600, 600)
  def tmp = File.createTempFile("botimqa", ".png")
  javax.imageio.ImageIO.write(img, "png", tmp)
  sh("rm -f /storage/emulated/0/DCIM/botimqa*.png")
  d.pushFile(tmp.getAbsolutePath(), f)
  tmp.delete()
  sh("content call --uri content://media --method scan_file --arg " + f)
  def rows = sh("content query --uri content://media/external/images/media --projection _display_name --sort \"date_added DESC\"")
  assert rows.readLines()[0].contains(id) : "Test photo is not the newest in the gallery"
  def t = "auto " + id
  androidStepHandler.getGlobalParams().put("msgText", t)
  return t
```

## Script 15

```groovy
import org.cloud.sonic.agent.bridge.android.AndroidDeviceBridgeTool
def n = (androidStepHandler.getGlobalParams().getString("timeBounds") =~ /\d+/).collect { it as int }
def width = AndroidDeviceBridgeTool.getScreenSize(androidStepHandler.getiDevice()).split("x")[0] as int
def gap = width - n[2]
assert gap > width * 0.105 : "No tick, message was not sent. Gap " + gap
return "Tick found. Gap " + gap + " of width " + width
```
