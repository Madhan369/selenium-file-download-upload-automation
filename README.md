# 📂 Selenium File Download & Upload Automation

This project demonstrates a **real-world automation scenario** using Selenium WebDriver and TestNG.

It covers:

* Downloading a file from a web application
* Validating the downloaded file
* Reusing the same file for upload
* Handling dynamic waits and file operations

---

## 🚀 Tech Stack

* Java
* Selenium WebDriver
* TestNG
* ChromeDriver

---

---

## 📦 Maven Dependency

Add the following dependency to your `pom.xml`:

```xml
<dependencies>

    <!-- Selenium WebDriver -->
    <dependency>
        <groupId>org.seleniumhq.selenium</groupId>
        <artifactId>selenium-java</artifactId>
        <version>4.14.0</version>
    </dependency>

    <!-- TestNG -->
    <dependency>
        <groupId>org.testng</groupId>
        <artifactId>testng</artifactId>
        <version>7.11.0</version>
        <scope>test</scope>
    </dependency>

</dependencies>
```
---

## 📌 Features

* ✅ Custom download directory configuration using ChromeOptions
* ✅ Automatic cleanup of old files before execution
* ✅ Explicit wait implementation (no unnecessary Thread.sleep)
* ✅ File download validation using Java File API
* ✅ Reuse of downloaded file for upload
* ✅ Test dependency handling using TestNG

---

## 🔁 Test Flow

1. Navigate to application
2. Download file
3. Wait for download completion
4. Validate file exists in local system
5. Capture file path
6. Upload the same file
7. Validate upload process

---

## 🧠 Key Concepts Covered

* Handling file downloads in Selenium
* Handling file uploads using `sendKeys()`
* Managing dynamic waits effectively
* Avoiding flaky tests
* Real-world test design using TestNG

---

## 📁 Project Structure

```
src
 └── test
      ├── java
      │     └── basics
      │           └── FileDownloadUploadTest.java
      │
      └── resources
            └── Download
```

---

## ▶️ How to Run

1. Clone the repository
2. Open in Eclipse / IntelliJ
3. Run the TestNG test

Or using Maven:

```
mvn clean test
```

---

## ⭐ Why This Project?

This is not a basic login test.

It demonstrates:

* Real-world file handling automation
* Reliable test design
* Practical Selenium skills used in industry

---

## 🔥 Future Enhancements

* Add Extent Reports
* Implement Page Object Model (POM)
* Add screenshot capture on failure
* Integrate logging (Log4j)

---

## 👨‍💻 Author

**Madhan**

---
