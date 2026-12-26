# Public step: Open chat

| # | Step | Element | Value | If it fails |
|---|---|---|---|---|
| 1 | Terminate App |  | im.thebot.messenger | Interrupt |
| 2 | Open App |  | im.thebot.messenger | Interrupt |
| 3 | Force Wait |  | 3000 ms | Interrupt |
| 4 | Set Search Control strategy |  | 2 tries, 1000 ms apart | Interrupt |
| 5 | Click | `popup_btn` |  | Ignore |
| 6 | Set Search Control strategy |  | 5 tries, 3000 ms apart | Interrupt |
| 7 | Click | `tab_chats` |  | Interrupt |
| 8 | Click | `new_chat_btn` |  | Interrupt |
| 9 | Click | `new_chat_search` |  | Interrupt |
| 10 | Type text |  | `Ankur Dibai` | Interrupt |
| 11 | Click | `new_chat_name` |  | Interrupt |
| 12 | Check element existed | `msg_input` | Existed | Interrupt |
