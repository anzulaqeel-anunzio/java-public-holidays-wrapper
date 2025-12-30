# Public Holidays API Wrapper (Java)

A Java wrapper for the [Nager.Date API](https://date.nager.at/) to fetch public holidays for various countries.

## Features

-   **Get Holidays**: Fetch public holidays for a specific year and country code.
-   **Next Public Holidays**: Get upcoming public holidays for a country.
-   **Long Weekends**: Retrieve long weekends for a country.
-   **Lightweight**: Uses `java.net.http` (Java 11+).

## Installation

Add the dependency to your `pom.xml` (after building locally):

```xml
<dependency>
    <groupId>com.anunzio</groupId>
    <artifactId>holidays-api-wrapper</artifactId>
    <version>1.0.0</version>
</dependency>
```

## Usage

```java
import com.anunzio.holidays.HolidaysClient;

public class Main {
    public static void main(String[] args) {
        HolidaysClient client = new HolidaysClient();

        try {
            // Get holidays for US in 2024
            String holidays = client.getHolidays(2024, "US");
            System.out.println(holidays);

            // Get next public holidays worldwide
            String nextHolidays = client.getNextPublicHolidaysWorldwide();
            System.out.println(nextHolidays);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
```

## Contact

Developed for Anunzio International by Anzul Aqeel.
Contact +971545822608 or +971585515742.

## License

MIT


---
### 🔗 Part of the "Ultimate Utility Toolkit"
This tool is part of the **[Anunzio International Utility Toolkit](https://github.com/anzulaqeel-anunzio/ultimate-utility-toolkit)**.
Check out the full collection of **180+ developer tools, scripts, and templates** in the master repository.

Developed for Anunzio International by Anzul Aqeel.
