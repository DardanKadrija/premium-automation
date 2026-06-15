# Premium Renting — UI + API + Health Automation

A test-automation framework for **premium-renting.com** (a car-rental fleet
management SaaS): **Selenide/JUnit UI tests**, **REST Assured API & health
checks**, and **CI/CD integration** (GitHub Actions + Jenkins).

> All tests are **read-only**: they browse pages, follow navigation, and check
> HTTP responses. No logins, bookings, payments, or form submissions are made.

---

## The problem it solves

Every release risks silently breaking the site — a dead navigation link, a page
that fails to render, a slow or erroring endpoint. Checking all of that by hand
before each deploy is slow and gets skipped. This framework runs those checks
**automatically on every commit** and **on a schedule**, so regressions and
outages are caught immediately instead of by a customer.

## Architecture

```
                ┌────────────────────────────────────────────┐
   git push ──► │ CI pipeline (GitHub Actions / Jenkins)       │
   schedule ──► │   mvn test                                   │
                └───────────────┬──────────────────────────────┘
                                │
        ┌───────────────────────┼───────────────────────────┐
        ▼                       ▼                            ▼
   UI tests (Selenide)     API/health (REST Assured)    Reports
   Page Object Model       status 200, content-type,    JUnit/Surefire
   navigation, content     response time, robots.txt    XML + artifacts
```

## Tech stack

| Part | Technology |
|------|-----------|
| Language | **Java 17** |
| UI automation | **Selenide** (on Selenium 4) with the **Page Object Model** |
| Test runner | **JUnit 5** (incl. parameterized tests) |
| API / health | **REST Assured** |
| Build | **Maven** |
| Cross-browser | **Chrome, Edge, Firefox** via `-Dbrowser=` |
| Parallel | JUnit 5 parallel execution + `@ResourceLock` for browser safety |
| CI/CD | **GitHub Actions** cross-browser matrix + **Jenkins** (`Jenkinsfile`) |
| Driver mgmt | Selenium Manager (auto-resolves the browser driver) |

This maps directly to projects #1 (Enterprise UI & API Automation Framework) and
#2 (CI/CD Test Automation Integration) on my CV.

---

## Run it

Prerequisites: **JDK 17** and **Maven** (and **Google Chrome** for the UI tests).

```bash
# everything (UI + API), headless, on Chrome (default)
mvn test

# pick a browser: chrome | edge | firefox
mvn test -Dbrowser=edge
mvn test -Dbrowser=firefox

# watch the browser drive the UI (great for the demo)
mvn test -Dheadless=false

# only the fast API / health checks (no browser)
mvn test -Dtest=ApiHealthTest

# point at a different environment
mvn test -DbaseUrl=https://staging.premium-renting.com
```

Test reports land in `target/surefire-reports/`. For the rich **Allure** report:

```bash
mvn test            # produces target/allure-results
mvn allure:serve    # builds the HTML report and opens it in your browser
# (or: mvn allure:report  -> static report in target/site/allure-maven-plugin/)
```

### Cross-browser & parallel

- **Cross-browser:** the suite runs on **Chrome, Edge, and Firefox** (`-Dbrowser=`).
  Selenium Manager auto-resolves each browser's driver — nothing to install.
- **Parallel:** JUnit 5 runs tests concurrently (`junit-platform.properties`).
  API/health tests run in parallel; UI tests share an exclusive `@ResourceLock`
  so exactly one browser session runs at a time (stable on every browser).
- **Cross-browser in parallel:** the GitHub Actions matrix (`.github/workflows/ci.yml`)
  runs Chrome, Edge and Firefox as **three parallel jobs** on every push.

> Verified locally: 21 tests pass on each of Chrome, Edge, and Firefox.

## What's covered

**UI (Selenide, Page Object Model)**
- Home page loads with the correct title
- Hero heading renders
- Navigation has links; "Book a demo" CTA points to `/demo`
- Clicking *Pricing* navigates correctly (SPA route change)
- Key pages (`/pricing`, `/explore`, `/about`, `/integrations`, `/contact`) render content

**API / health (REST Assured)**
- All key routes return HTTP 200
- Homepage serves HTML and responds within an SLA (response-time check)
- `robots.txt` is present

## Project layout

```
premium-renting-automation/
├─ pom.xml
├─ Jenkinsfile                     # Jenkins pipeline
├─ .github/workflows/
│  ├─ ci.yml                       # run full suite on push/PR
│  └─ health.yml                   # scheduled health monitoring
└─ src/test/java/com/premiumrenting/
   ├─ TestConfig.java              # base URL / headless / browser (‑D overrides)
   ├─ BaseUiTest.java              # Selenide setup
   ├─ pages/                       # Page Objects (Home, Pricing, Base)
   ├─ ui/                          # UI tests (HomePageTest, NavigationTest)
   └─ api/                         # ApiHealthTest (REST Assured)
```
