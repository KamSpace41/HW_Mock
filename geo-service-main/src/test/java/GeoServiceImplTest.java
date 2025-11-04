
import org.junit.jupiter.api.Test;
import ru.netology.entity.Country;
import ru.netology.entity.Location;
import ru.netology.geo.GeoServiceImpl;
import static org.junit.jupiter.api.Assertions.*;


class GeoServiceImplTest {

    private GeoServiceImpl geoService = new GeoServiceImpl();

    @Test
    void byIp_shouldReturnLocalhostLocation_whenLocalhostIp() {

        String ip = "127.0.0.1";


        Location result = geoService.byIp(ip);


        assertNotNull(result);
        assertNull(result.getCity());
        assertNull(result.getCountry());
        assertNull(result.getStreet());
        assertEquals(0, result.getBuiling());

    }
    @Test
    void byIp_shouldReturnMoscowLocation_whenMoscowIp() {

        String ip = "172.0.32.11";


        Location result = geoService.byIp(ip);


        assertNotNull(result);
        assertEquals("Moscow", result.getCity());
        assertEquals(Country.RUSSIA, result.getCountry());
        assertEquals("Lenina", result.getStreet());
        assertEquals(15, result.getBuiling());

    }


@Test
    void byIp_shouldReturnNewYorkLocation_whenNewYorkIp() {

        String ip = "96.44.183.149";


        Location result = geoService.byIp(ip);


        assertNotNull(result);
        assertEquals("New York", result.getCity());
        assertEquals(Country.USA, result.getCountry());
        assertEquals("10th Avenue", result.getStreet());
        assertEquals(32, result.getBuiling());

    }


    @Test
    void byIp_shouldReturnNull_whenUnknownIp() {

        String ip = "10.20.30.40";


        Location result = geoService.byIp(ip);


        assertNull(result);
    }




}
