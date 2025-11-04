import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import ru.netology.entity.Country;
import ru.netology.entity.Location;
import ru.netology.geo.GeoService;
import ru.netology.geo.GeoServiceImpl;
import ru.netology.i18n.LocalizationService;
import ru.netology.i18n.LocalizationServiceImpl;
import ru.netology.sender.MessageSenderImpl;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;


class MessageSenderTest {


    GeoService geoService = Mockito.mock(GeoServiceImpl.class);
    LocalizationService localizationService = Mockito.mock(LocalizationServiceImpl.class);
    MessageSenderImpl messageSenderimpl = new MessageSenderImpl(geoService, localizationService);

    @Test
    void send_shouldReturnRussianText_whenIpFromRussia() {


        String ip = "172.0.32.11";
        String expectedRussianText = "Добро пожаловать";

        Location location = new Location("Moscow", Country.RUSSIA, "Ленина", 15);


        when(geoService.byIp(ip)).thenReturn(location);
        when(localizationService.locale(Country.RUSSIA)).thenReturn(expectedRussianText);

        String result = messageSenderimpl.send(Map.of("x-real-ip", ip));
        assertEquals(expectedRussianText, result);


    }

    @Test
    void send_shouldReturnEnglishText_whenIpFromUSA() {

        String ip = "96.44.183.149";
        String expectedText = "Welcome";
        Location location = new Location("New York", Country.USA, "10th Avenue", 32);

        when(geoService.byIp(ip)).thenReturn(location);
        when(localizationService.locale(Country.USA)).thenReturn(expectedText);


        String result = messageSenderimpl.send(Map.of("x-real-ip", ip));


        assertEquals(expectedText, result);
    }

}