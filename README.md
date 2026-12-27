# BOTIM automation with Sonic, and bubble sort

Two tasks in one repo:

- **Task 1:** two Sonic test suites for the BOTIM Android app, run on a real phone, without Docker
- **Task 2:** bubble sort in Java with unit tests

| Folder | What is inside |
|---|---|
| `cases/` | Every case in the two suites, plus the public steps and elements, exported as text |
| `screenshots/` | Reports, suites and case screens from Sonic |
| `scripts/` | The Windows scripts that start Sonic |
| `bubble-sort/` | Task 2: the code and its unit tests |

## Task 1: BOTIM suites

### Setup

| Part | Version |
|---|---|
| Sonic | 2.7.2 |
| Phone | Moto G24, Android 14, connected by USB |
| BOTIM | 4.23.1 |
| Laptop | Windows, JDK 17, Node 18, MySQL 8.0 |

Sonic runs without Docker. Everything is in `C:\sonic`.

**1. Download**

The source code comes from the official SonicCloudOrg repositories, at release tag `v2.7.2`:

```
cd C:\sonic
git clone --branch v2.7.2 https://github.com/SonicCloudOrg/sonic-server.git
git clone --branch v2.7.2 https://github.com/SonicCloudOrg/sonic-client-web.git
git clone --branch v2.7.2 https://github.com/SonicCloudOrg/sonic-agent.git
```

The Windows agent (`sonic-agent-windows-x86_64.jar`, with its `plugins` and `config` folders) comes from the [sonic-agent releases page](https://github.com/SonicCloudOrg/sonic-agent/releases). I put it in the `sonic-agent` folder.

**2. Database**

I use my own MySQL with an empty database called `sonic` (`CREATE DATABASE sonic;`). The server creates the tables when it first starts.

**3. Server**

I built the server from source with Maven and JDK 17:

```
cd C:\sonic\sonic-server
mvn clean package -DskipTests
```

This makes four jar files. They start in this order: Eureka, Controller, Folder, Gateway.

**4. Web page**

`scripts/start-web.bat` installs the packages with `npm ci` and starts the page from source with Node 18.

**5. Agent**

After signing in to the Sonic web page, I added an agent in Device Center and copied its key to `C:\sonic\agent-key.txt`. That file is not in this repo. The agent talks to the phone through ADB and UIAutomator2.

**6. Phone**

I turned on USB debugging on the Moto G24, connected it by USB and accepted the laptop on the phone.

**7. Start everything**

Copy both files from `scripts/` to `C:\sonic` and run `start-all.bat`. It asks for the MySQL password and opens six windows: four for the server, one for the web page and one for the agent. Then open `http://localhost:3002`.

### Setup problems and fixes

| Problem | Fix |
|---|---|
| The server release package only had Docker files | Built the four services from source |
| The web page fails on Node 22 | Used Node 18 |
| The connection to the npm registry failed, so the web packages were incomplete and the page could not start | `start-web.bat` checks the connection first, retries the download, and stops with a clear message if packages are missing |
| Changing Wi-Fi changed the laptop's IP address and the agent lost the server | Used `127.0.0.1` everywhere |

### How to run the suites

1. Install BOTIM on the phone and sign in. Save the test contact in the phone's contacts. To use a different contact, change the name in the `Open chat` public step.
2. Unlock the phone, and close any Sonic tab that has the phone open.
3. In the Sonic web page, open the project, go to the test suites and press Run on one suite.
4. Wait for it to finish before starting the other one, because both use the same phone.
5. Open the run in the results list to see each step, its log and its screenshots.

### Results

Each suite passed 3 times in a row on 26 December 2026.

| Suite | Cases | Runs | Result | Time per run |
|---|---|---|---|---|
| Settings Suite | 9 | 9, 10, 11 | All passed | About 4 min 50 sec |
| Message Suite | 11 | 12, 13, 14 | All passed | About 7 min 35 sec |

Earlier runs are in the results list too. Run 2 failed because the phone was busy and the case timed out waiting for it. Sonic also marks run 6 as failed, although the agent log shows all 9 of its cases passed. I had started three runs within 30 seconds, but I have not confirmed the cause.

### Settings Suite

| Case | What it checks |
|---|---|
| S1 | Settings shows its main sections |
| S2 | A notification switch keeps its new state after leaving the page, then goes back |
| S3 | "Last seen" can be changed to Nobody, then back to Everyone |
| S4 | Arabic shows a right-to-left layout, then English is restored |
| S5 | Calls & chats shows its main items |
| S7 | The version on screen matches the version installed on the phone |
| S8 | Back from Privacy returns to Settings |
| S9 | The Support section is shown |
| S10 | The notification pop-up is allowed and the switch turns on |

S6 (Privacy shows main items) exists in the project but is not in the suite, to keep the run under 5 minutes.

### Message Suite

Every message goes to one test contact, found by searching the name.

| Case | Message type | How the type is checked |
|---|---|---|
| M1 | Text with English, Arabic and emoji | The unique text is in the chat |
| M3 | GIF | There is a picture and it moves |
| M4 | Gallery photo | A picture sits above the caption |
| M5 | Gallery video | A length label such as `0:03` is shown |
| M6 | Camera photo | A picture sits above the caption |
| M7 | Voice note | A length of at least 2 seconds is shown |
| M8 | Document | The unique file name is in the chat |
| M9 | Location | There is a map picture |
| M10 | Contact card | The contact name is on the card |
| M11 | Reply | The quoted message is above the reply |
| M12 | Forward | The original and the forwarded copy are both there |

Each case also checks that the sent tick is there.

**Skipped: Sticker (M2).** BOTIM 4.23.1 on this phone has only Emoji and GIF tabs, and the attachment menu has no stickers.

### Design choices

- **Any order:** each case starts by closing and opening BOTIM through a public step (`Open Settings` or `Open chat`). If an earlier case failed and left BOTIM in Arabic, `Open Settings` changes it back to English.
- **Clean-up:** S2, S3 and S4 change a setting, check it, then change it back and check that too. S10 ends with message notifications on. Sent messages stay in the test chat.
- **Unique messages:** a script makes a new text for each case and stores it, so a check can't match an old message.
- **Test files:** scripts create the photo, video and document on the phone before sending them.
- **Pop-ups:** S10, M6 and M7 remove a permission first, so the pop-up really appears on every run. Location is handled if it appears. The contacts pop-up is covered by the shared `popup_btn` step, but it did not appear in these runs.
- **Locators:** BOTIM's screens have almost no resource ids, so most locators are short XPaths based on visible text or content description. No long absolute paths are used.

### Known issues

- BOTIM does not give the on/off value of its switches, so S2 and S10 read the switch colour. A new theme or colour would break them.
- The clean-up in S2 and S3 is part of the steps. If one of them fails halfway, the setting stays changed. S3 would then fail on the next run until "Last seen" is set back to Everyone by hand.
- The sent tick has no name in the element tree, so it is checked by the space it takes next to the time.
- A few taps in the gallery, camera, map, GIF and forward screens use a position relative to the screen size, because those buttons have no usable locator.
- `Open Settings` checks for pop-ups while the BOTIM start screen may still be showing, so a late pop-up could be missed.

### What happens after pressing Run

1. The web page sends the request to the server through the Gateway.
2. The Controller loads the suite from MySQL and sends it to the agent over a WebSocket. The message holds the cases, their steps, the elements each step uses and the project's global parameters.
3. In the agent, `TransportClient` receives the `suite` message and starts TestNG with one test per case.
4. `AndroidTests` starts `AndroidTestTaskBootThread`, which starts `AndroidRunStepThread`. That thread goes through the steps one by one.
5. `StepHandlers` handles conditions such as `if`, then `AndroidStepHandler.runStep` reads the step's type, elements and values, and picks the action. Names such as `{{switchState}}` are replaced with their real value here.
6. The action goes to the UIAutomator2 server on the phone, which finds the element and taps it or reads it. On an iPhone, Sonic uses WebDriverAgent for this. I tested on Android only.
7. `AndroidStepHandler.switchType` decides what to do with an error: ignore, warn, or stop the case and take a screenshot.
8. `LogUtil` sends each step result back over the WebSocket. Screenshots go separately: the agent uploads the picture to the server over HTTP and puts its link in the step log. The server saves the results and the report shows them.

### A real failure I found and fixed

**What happened:** on 24 December, S1 failed. The step that taps the profile picture was green, but the next check could not find "Account settings".

**How I found it:** the failure screenshot showed a chat instead of Settings. In the element tree, the profile picture and the pictures of contacts all have the same description, `Avatar for user`. The locator took the first match, which was a contact.

**Was it the case, the phone or the app?** The case. The phone was connected and BOTIM did exactly what the tap asked for.

**Fix:** take the last match, which is my own profile picture:

```
(//android.view.View[@content-desc='Avatar for user'])[last()]
```

S1 passed on the next run. The lesson: a green tap only proves that something was tapped, so the next step must check the screen.

### How I tell the problem type

| Sign | Likely cause |
|---|---|
| Element not found, but it is on the screenshot | Case problem: locator or waiting time |
| `device not found`, connection refused, phone offline | Device problem: cable, USB or driver |
| The right action was done and the app shows the wrong result by hand too | App bug |

## Task 2: Bubble sort

A bubble sort in plain Java. It does not call any built-in sort.

| File | What it is |
|---|---|
| `bubble-sort/src/Testing/SimpleBubbleSort.java` | The sort and a small demo |
| `bubble-sort/test/Testing/SimpleBubbleSortTest.java` | 21 unit tests |

### How to run

You only need a JDK, version 8 or newer. Open a terminal in the `bubble-sort` folder:

```
mkdir out
javac -d out src/Testing/SimpleBubbleSort.java test/Testing/SimpleBubbleSortTest.java
java -cp out Testing.SimpleBubbleSort
java -cp out Testing.SimpleBubbleSortTest
```

The third command runs the demo. The last one runs the tests and ends with `All 21 unit tests passed.` A failing test stops the run with an error. The tests do not need JUnit or Maven.

### How it works

- **Two versions:** one sorts an `int[]`, the other sorts a `List` of objects by any field, using a `Comparator`. The demo sorts test cases by duration.
- **Direction:** the `ascending` parameter chooses smallest first or largest first.
- **Early stop:** if a full pass makes no swaps, the data is sorted and the loop ends.
- **Stable:** equal items are never swapped, because the check is `>` or `<`, not `>=` or `<=`. Login and Logout both take 5 seconds, so Login stays before Logout in both directions.
- **Small inputs:** null, empty and one-item inputs return safely with 0 comparisons and 0 swaps.
- **Counts:** each run prints the number of comparisons and swaps.

### Complexity

| Case | Time | Why |
|---|---|---|
| Best | O(n) | Already sorted: one pass, n-1 comparisons, no swaps |
| Average | O(n²) | Several passes over the unsorted part |
| Worst | O(n²) | Reverse order: n(n-1)/2 comparisons and the same number of swaps |

Extra memory is O(1), because the sort works in place.

### Limits

- The list must allow changes. `Arrays.asList(...)` works, but `List.of(...)` throws an error.
- The list version reads items by index, so it is slow on a `LinkedList`.
- The tests check the counts by reading the printed text, so changing that message would break them.

## Use of AI

- **Task 1:** I used an AI assistant (Claude) for help with setup, some of the Groovy scripts and steps, and this README. All results come from real runs on my phone.
- **Task 2:** the code is a mix of my own work and AI help.
