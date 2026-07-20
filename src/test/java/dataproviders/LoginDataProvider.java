package dataproviders;

import constants.Language;
import org.testng.annotations.DataProvider;
import utils.RandomDataUtils;

/**
 * ავტორიზაციის ნეგატიური ტესტ-ქეისების მონაცემები.
 * თითოეული სცენარი მეორდება სამივე ენისთვის (Language enum-ის მიხედვით),
 * ოთხი სცენარი:
 *  1. ორივე ველი ცარიელი
 *  2. Username შევსებულია, Password ცარიელია
 *  3. Username ცარიელია, Password შევსებულია
 *  4. ორივე ველი შევსებულია არასწორი (არარსებული) მონაცემით
 */
public class LoginDataProvider {

    @DataProvider(name = "invalidLoginData")
    public static Object[][] invalidLoginData() {
        Language[] languages = Language.values();
        int scenariosPerLanguage = 4;
        Object[][] data = new Object[languages.length * scenariosPerLanguage][4];

        int row = 0;
        for (Language language : languages) {

            // სცენარი 1: ორივე ველი ცარიელი
            data[row++] = new Object[]{
                    language, "", "", "ორივე ველი ცარიელია"
            };

            // სცენარი 2: username შევსებულია, password ცარიელია
            data[row++] = new Object[]{
                    language, RandomDataUtils.randomInvalidUsername(), "",
                    "Password ველი ცარიელია"
            };

            // სცენარი 3: username ცარიელია, password შევსებულია
            data[row++] = new Object[]{
                    language, "", RandomDataUtils.randomInvalidPassword(),
                    "Username ველი ცარიელია"
            };

            // სცენარი 4: ორივე ველი შევსებულია არასწორი მონაცემით
            data[row++] = new Object[]{
                    language, RandomDataUtils.randomInvalidUsername(),
                    RandomDataUtils.randomInvalidPassword(),
                    "არასწორი username/password კომბინაცია"
            };
        }

        return data;
    }
}