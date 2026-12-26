# S3 - Last seen can be changed and restored

| # | Step | Element | Value | If it fails |
|---|---|---|---|---|
| 1 | Public step |  | `Open Settings` | Interrupt |
| 2 | Click | `set_privacy` |  | Interrupt |
| 3 | Check element existed | `priv_ls_value_everyone` | Existed | Interrupt |
| 4 | Click | `priv_last_seen` |  | Interrupt |
| 5 | Click | `ls_nobody` |  | Interrupt |
| 6 | Force Wait |  | 2000 ms | Interrupt |
| 7 | Press system key |  | `BACK` | Interrupt |
| 8 | Check element existed | `priv_groups` | Existed | Interrupt |
| 9 | Check element existed | `priv_ls_value_nobody` | Existed | Interrupt |
| 10 | Click | `priv_last_seen` |  | Interrupt |
| 11 | Click | `ls_everyone` |  | Interrupt |
| 12 | Force Wait |  | 2000 ms | Interrupt |
| 13 | Press system key |  | `BACK` | Interrupt |
| 14 | Check element existed | `priv_groups` | Existed | Interrupt |
| 15 | Check element existed | `priv_ls_value_everyone` | Existed | Interrupt |
