import org.junit.jupiter.api.Test;
import ru.netology.entity.Country;
import ru.netology.i18n.LocalizationServiceImpl;
import static org.junit.jupiter.api.Assertions.*;


class LocalizationServiceImplTest {

    private LocalizationServiceImpl localizationService = new LocalizationServiceImpl();


    @Test
    void located_sholdReturnWelcome_whenContryUSA() {

        Country country = Country.USA;

        String result = localizationService.locale(country);

        assertEquals("Welcome", result);

    }


    @Test
    void located_sholdReturnDobro_whenContryRussia() {

        Country country = Country.RUSSIA;

        String result = localizationService.locale(country);

        assertEquals("Добро пожаловать", result);

    }


    @Test
    void located_sholdReturnWelcome_whenContryGermany() {

        Country country = Country.GERMANY;

        String result = localizationService.locale(country);

        assertEquals("Welcome", result);

    }

    @Test
    void located_sholdReturnWelcome_whenContryBrazil() {

        Country country = Country.BRAZIL;

        String result = localizationService.locale(country);

        assertEquals("Welcome", result);


    }
}
