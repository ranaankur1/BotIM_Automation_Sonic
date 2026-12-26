# Element library

Elements used by the two suites, exported from Sonic.

| Name | Type | Locator |
|---|---|---|
| `att_camera` | xpath | `//android.view.View[@content-desc='Camera']` |
| `att_contact` | xpath | `//android.view.View[@content-desc='Contact']` |
| `att_file` | xpath | `//android.view.View[@content-desc='File']` |
| `att_gallery` | xpath | `//android.view.View[@content-desc='Gallery']` |
| `att_location` | xpath | `//android.view.View[@content-desc='Location']` |
| `att_plus` | xpath | `//android.view.View[@content-desc='Add']` |
| `btn_emoji` | xpath | `//android.view.View[@content-desc='emoji']` |
| `btn_mic` | xpath | `//*[@resource-id='Stream_ComposerRecordAudioButton']` |
| `cap_input` | xpath | `//android.widget.EditText` |
| `cap_send` | xpath | `//android.widget.EditText/following-sibling::android.view.View[last()]` |
| `cc_auto_download` | xpath | `//android.widget.TextView[@text='Auto-download media']` |
| `cc_second_call` | xpath | `//android.widget.TextView[@text='Allow second call']` |
| `cc_smart_switch` | xpath | `//android.widget.TextView[@text='Smart network switch']` |
| `con_pick` | xpath | `//android.widget.TextView[starts-with(@text,'Contact')]/following-sibling::android.view.View/android.view.View/android.widget.TextView[starts-with(@text,'Ankur Dibai')]` |
| `con_send` | xpath | `//android.widget.TextView[@text='Send']` |
| `doc_file` | xpath | `//android.widget.TextView[starts-with(@text,'{{msgText}}')]` |
| `fwd_search` | xpath | `//android.widget.TextView[@text='Search']` |
| `gal_next` | point | `0.9,0.911` |
| `gal_photo` | xpath | `(//android.widget.TextView[starts-with(@text,'Recents')]/following-sibling::android.view.View[last()]/android.view.View[not(*)])[1]` |
| `gal_video` | xpath | `(//android.widget.TextView[starts-with(@text,'Recents')]/following-sibling::android.view.View[last()]/android.view.View[*])[1]` |
| `gif_search` | xpath | `//*[starts-with(@text,'Search KLIPY')]` |
| `gif_tab` | xpath | `//android.widget.TextView[@text='GIF']` |
| `home_profile_btn` | xpath | `(//android.view.View[@content-desc='Avatar for user'])[last()]` |
| `lang_arabic` | xpath | `//android.widget.TextView[@text='العربية']` |
| `lang_english` | xpath | `//android.widget.TextView[@text='English']` |
| `lang_english_fix` | xpath | `//android.widget.TextView[@text='English'][//*[@text='اختيار لغة' or @text='لغة التطبيق']]` |
| `lang_select_btn` | xpath | `//android.widget.TextView[@text='Select language' or @text='اختيار لغة']` |
| `ls_everyone` | xpath | `//android.widget.TextView[@text='Everyone'][not(//android.widget.TextView[@text='Groups'])]` |
| `ls_nobody` | xpath | `//android.widget.TextView[@text='Nobody'][not(//android.widget.TextView[@text='Groups'])]` |
| `menu_forward` | xpath | `//android.widget.TextView[@text='Forward']` |
| `menu_reply` | xpath | `//android.widget.TextView[@text='Reply']` |
| `msg_input` | xpath | `//*[starts-with(@text,'Message.') or starts-with(@text,'Message…')]` |
| `msg_send` | xpath | `//android.view.View[@content-desc='Send']` |
| `msg_sent` | xpath | `//android.widget.TextView[starts-with(@text,'{{msgText}}')]/following-sibling::android.widget.TextView[contains(@text,':')]` |
| `msg_text` | xpath | `//android.widget.TextView[starts-with(@text,'{{msgText}}')]` |
| `new_chat_btn` | xpath | `//android.view.View[@resource-id='float_btn']` |
| `new_chat_name` | xpath | `//android.widget.TextView[starts-with(@text,'Contacts on botim')]/following-sibling::android.view.View/android.widget.TextView[starts-with(@text,'Ankur Dibai')]` |
| `new_chat_search` | xpath | `//android.widget.TextView[starts-with(@text,'Search contacts')]` |
| `ntf_contact` | xpath | `//android.widget.TextView[@text='New contact on botim']` |
| `ntf_contact_sw` | xpath | `//android.widget.TextView[@text='New contact on botim']/following-sibling::android.view.View[1]` |
| `ntf_message_sw` | xpath | `//android.widget.TextView[@text='Message notifications']/following-sibling::android.view.View[1]` |
| `popup_btn` | xpath | `//*[@text='Allow' or @text='While using the app' or @text='Not now' or @text='Maybe later']` |
| `priv_groups` | xpath | `//android.widget.TextView[@text='Groups']` |
| `priv_last_seen` | xpath | `//android.widget.TextView[starts-with(@text,'Last seen')]` |
| `priv_ls_value_everyone` | xpath | `//android.widget.TextView[starts-with(@text,'Last seen')]/following-sibling::android.widget.TextView[1][@text='Everyone']` |
| `priv_ls_value_nobody` | xpath | `//android.widget.TextView[starts-with(@text,'Last seen')]/following-sibling::android.widget.TextView[1][@text='Nobody']` |
| `reply_text` | xpath | `//android.widget.TextView[starts-with(@text,'reply-{{msgText}}')]` |
| `sent_photo` | xpath | `//android.widget.TextView[starts-with(@text,'{{msgText}}')][not(preceding-sibling::android.widget.TextView)]/preceding-sibling::android.view.View[1]` |
| `sent_video` | xpath | `//android.widget.TextView[starts-with(@text,'{{msgText}}')]/preceding-sibling::android.widget.TextView[contains(@text,':')]` |
| `set_account` | xpath | `//android.widget.TextView[@text='Account settings']` |
| `set_calls_chats` | xpath | `//android.widget.TextView[@text='Calls & chats']` |
| `set_language` | xpath | `//android.widget.TextView[@text='App language']` |
| `set_language_ar` | xpath | `//android.widget.TextView[@text='لغة التطبيق']` |
| `set_notifications` | xpath | `//android.widget.TextView[@text='Notifications']` |
| `set_privacy` | xpath | `//android.widget.TextView[@text='Privacy']` |
| `set_title_ar` | xpath | `//android.widget.TextView[@text='الإعدادات']` |
| `sup_about` | xpath | `//android.widget.TextView[@text='About']` |
| `sup_help` | xpath | `//android.widget.TextView[@text='Help center']` |
| `sup_version` | xpath | `//android.widget.TextView[starts-with(@text,'Version')]` |
| `tab_chats` | xpath | `(//android.widget.TextView[@text='Chats'])[last()]` |
