import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PrimesTest {

    @Test
    void testSmallPrimes() {
        assertTrue(Primes.isPrime(2));
        assertTrue(Primes.isPrime(3));
        assertTrue(Primes.isPrime(13));
    }

    @Test
    void testNonPrimes() {
        assertFalse(Primes.isPrime(1));
        assertFalse(Primes.isPrime(0));
        assertFalse(Primes.isPrime(9));
        assertFalse(Primes.isPrime(-7));
    }

    @Test
    void testLargePrime() {
        assertTrue(Primes.isPrime(97));
    }
}
