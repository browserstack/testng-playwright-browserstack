# TestNG Playwright with BrowserStack

[TestNG](https://testng.org/) + [Playwright for Java](https://playwright.dev/java/) sample that runs on [BrowserStack Automate](https://automate.browserstack.com/) using the BrowserStack Java SDK.

## Prerequisites

- A BrowserStack account (sign up for a free trial [here](https://www.browserstack.com/users/sign_up))
- Java 8 or later (tested on Java 17)
- Maven 3.6 or later

## Setup

1. Clone the repo:

   ```sh
   git clone https://github.com/browserstack/testng-playwright-browserstack.git
   cd testng-playwright-browserstack
   ```

2. Install dependencies:

   ```sh
   mvn compile
   ```

3. Set your BrowserStack credentials as environment variables, or put them in `userName` and `accessKey` in `browserstack.yml`. You can find them on your [account settings](https://www.browserstack.com/accounts/settings) page.

   ```sh
   export BROWSERSTACK_USERNAME="YOUR_USERNAME"
   export BROWSERSTACK_ACCESS_KEY="YOUR_ACCESS_KEY"
   ```

## Run Sample Test

Runs the add-to-cart test on bstackdemo.com across the platforms listed in `browserstack.yml`:

```sh
mvn test -P sample-test
```

## Run Local Test

Runs a test against `bs-local.com:45454` through BrowserStack Local. The SDK starts and stops the Local tunnel for you because `browserstackLocal: true` is set in `browserstack.yml`:

```sh
mvn test -P sample-local-test
```

## Notes

- Platforms, parallels and build name are set in `browserstack.yml`; the SDK applies them without code changes.
- View your test results on the [Automate dashboard](https://automate.browserstack.com/).
- Understand how many parallel sessions you need with the [Parallel Test Calculator](https://www.browserstack.com/automate/parallel-calculator?ref=github).
