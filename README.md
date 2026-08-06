# MyCredo Test Automation

ავტომატური UI და API ტესტების ფრეიმვორქი [old.mycredo.ge](https://old.mycredo.ge) საიტის ავტორიზაციის გვერდისთვის.

## გამოყენებული ტექნოლოგიები

| ტექნოლოგია | დანიშნულება |
|---|---|
| Java 21 | ძირითადი ენა |
| Selenium WebDriver 4 | ბრაუზერის მართვა |
| TestNG | ტესტ-რანერი, data provider-ები, retry |
| Page Object Model + PageFactory | გვერდის ელემენტების ორგანიზება (`@FindBy`) |
| RestAssured | API-ის ტესტირება |
| Allure | რეპორტინგი |
| Log4j2 | ლოგირება |
| WebDriverManager | ChromeDriver-ის ავტომატური მართვა |
| Maven | build/dependency მართვა |

## პროექტის სტრუქტურა

```
src/main/java
├── api/            RestAssured კლიენტი (ApiClient)
├── base/           BasePage - საერთო Selenium-ის action/wait მეთოდები
├── components/     გვერდის განმეორებადი ნაწილები (ენის switcher, error მესიჯები)
├── constants/       enum-ები (Language)
├── driver/         WebDriver-ის factory
├── pages/          Page Object-ები (PageFactory-ით)
└── utils/          ConfigReader, დამხმარე utility კლასები

src/test/java
├── api/            API ტესტები
├── base/           BaseTest (setup/teardown, screenshot on failure)
├── dataproviders/  TestNG data provider-ები
├── listeners/      RetryAnalyzer
└── (root)          UI ტესტ-კლასები
```

## Design Pattern

გამოყენებულია **Page Object Model + PageFactory** (`@FindBy` ანოტაციები, `PageFactory.initElements()` ინიციალიზაცია `BasePage`-ის კონსტრუქტორში).

## ტესტ-ქეისები

**UI (Selenium):**
1. ცარიელი/არასწორი login მონაცემების ვალიდაცია (3 ენაზე, data-driven)
2. Login გვერდის header-ის სწორად ჩატვირთვა
3. "დაგავიწყდათ პაროლი" ლინკის ნავიგაცია
4. "რეგისტრაცია" ღილაკის ნავიგაცია
5. პაროლის ხილვადობის toggle-ის ქცევა

**API (RestAssured):**
6. GET მოთხოვნა და status code / response ველის დამოწმება

## კონფიგურაცია

ყველა გარემოსდამოკიდებული პარამეტრი (URL-ები, ტაიმაუტები) გატანილია `src/main/resources/config.properties`-ში და იკითხება `utils.ConfigReader` კლასის საშუალებით — კოდში hardcode არაფერია.

```properties
baseUrl=https://mycredo.ge/landing/main/auth
oldSiteUrlPart=old.mycredo.ge
browser=chrome
explicitWaitSeconds=10
credentialsErrorTimeoutSeconds=20
apiBaseUrl=https://reqres.in
```

## გაშვება

```bash
mvn clean test
```

## რეპორტის ნახვა

```bash
mvn allure:serve
```

(პირველად საჭიროა `pom.xml`-ში allure-maven plugin-ის `resultsDirectory` კონფიგურაცია, რომელიც უკვე დაყენებულია.)

## შენიშვნა

Login-ის ნეგატიური ტესტები არ იყენებს რეალურ/ვალიდურ ანგარიშის მონაცემებს — მხოლოდ შემთხვევით გენერირებულ, არასწორ მონაცემებს, რათა არცერთი ნამდვილი ანგარიში არ იყოს ჩართული ტესტირებაში.# Final-project
