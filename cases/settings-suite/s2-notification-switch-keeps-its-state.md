# S2 - Notification switch keeps its state

| # | Step | Element | Value | If it fails |
|---|---|---|---|---|
| 1 | Public step |  | `Open Settings` | Interrupt |
| 2 | Click | `set_notifications` |  | Interrupt |
| 3 | Scroll to element | `ntf_contact` | down, up to 5 times | Interrupt |
| 4 | Public step |  | `Read switch state` | Interrupt |
| 5 | Groovy script |  | see script 5 below | Interrupt |
| 6 | Click | `ntf_contact_sw` |  | Interrupt |
| 7 | Public step |  | `Read switch state` | Interrupt |
| 8 | Assert equal |  | `{{switchState}}` against `{{otherState}}` | Interrupt |
| 9 | Press system key |  | `BACK` | Interrupt |
| 10 | Check element existed | `set_account` | Existed | Interrupt |
| 11 | Click | `set_notifications` |  | Interrupt |
| 12 | Scroll to element | `ntf_contact` | down, up to 5 times | Interrupt |
| 13 | Public step |  | `Read switch state` | Interrupt |
| 14 | Assert equal |  | `{{switchState}}` against `{{otherState}}` | Interrupt |
| 15 | Click | `ntf_contact_sw` |  | Interrupt |
| 16 | Public step |  | `Read switch state` | Interrupt |
| 17 | Assert equal |  | `{{switchState}}` against `{{startState}}` | Interrupt |

## Script 5

```groovy
def p = androidStepHandler.getGlobalParams()
def start = p.getString("switchState")
def other = [ON: "OFF", OFF: "ON"][start]
if (other == null) throw new Exception("Bad state: " + start)
p.put("startState", start)
p.put("otherState", other)
return "Start " + start + ", after tap " + other
```
