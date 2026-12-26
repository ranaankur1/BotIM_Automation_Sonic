# Public step: Open Settings

| # | Step | Element | Value | If it fails |
|---|---|---|---|---|
| 1 | Terminate App |  | im.thebot.messenger | Interrupt |
| 2 | Open App |  | im.thebot.messenger | Interrupt |
| 3 | Force Wait |  | 3000 ms | Interrupt |
| 4 | Set Search Control strategy |  | 2 tries, 1000 ms apart | Interrupt |
| 5 | Click | `popup_btn` |  | Ignore |
| 6 | Set Search Control strategy |  | 5 tries, 3000 ms apart | Interrupt |
| 7 | Click | `home_profile_btn` |  | Interrupt |
| 8 | Force Wait |  | 1000 ms | Interrupt |
| 9 | Set Search Control strategy |  | 2 tries, 1000 ms apart | Interrupt |
| 10 | Click | `set_language_ar` |  | Ignore |
| 11 | Click | `lang_english_fix` |  | Ignore |
| 12 | Click | `lang_select_btn` |  | Ignore |
| 13 | Force Wait |  | 2000 ms | Interrupt |
| 14 | Set Search Control strategy |  | 5 tries, 3000 ms apart | Interrupt |
