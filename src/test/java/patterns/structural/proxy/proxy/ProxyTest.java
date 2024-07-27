package patterns.structural.proxy.proxy;

import org.junit.jupiter.api.Test;
import patterns.structural.proxy.service.Service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ProxyTest {

    @Test
    void pay() {
        var service = new Service();
        var proxy = new Proxy(service);

        var actual = 10_000;
        var expected = proxy.pay(actual);

        assertEquals(expected, actual);

        assertThrows(IllegalArgumentException.class, () -> proxy.pay(11_000));
    }
}