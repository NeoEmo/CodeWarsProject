package codewars.practice.a2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigInteger;

import static java.math.BigInteger.valueOf;
import static org.junit.jupiter.api.Assertions.assertEquals;

/*
*
* Мной написанные тесты, однако есть нюанс в том, что формулировка задачи была такой себе,
* поэтому пришлось гуглить что от меня вообще требуется :D
*
* */

public class MyFabergeTest {
    private static void test(int a, int b, int shouldBe) {
        assertEquals(valueOf(shouldBe), Faberge.height(valueOf(a), valueOf(b)));
    }

    private static void test(String a, String b, String shouldBe) {
        assertEquals(new BigInteger(shouldBe), Faberge.height(new BigInteger(a), new BigInteger(b)));
    }


    @Test
    void fabergeIntSimpleTest() {
        // Сколько бы у нас не было попыток, у нас одно яйцо и мы идём с первого этажа до m
        test(1, 50, 50);
        test(1, 1000, 1000);

        // Сколько бы у нас не было яиц, у нас одна попытка, поэтому ответ 1-ый этаж
        test(35, 1, 1);

        // Нет попыток, нет яиц => этажей 0
        test(0,0,0);

        // Последовательность: m*(m+1)/2 для двух яиц
        test(2, 1, 1);
        test(2, 2, 3);
        test(2, 3, 6);
        test(2, 4, 10);
        test(2, 5, 15);
    }

    @Test
    void fabergeIntAdvancedTest() {
        // Для этих тестов уже есть формула рекуррентного динамического программирования:
        // F(n, m) = (F(n-1, m-1)) + 1 + (F(n, m-1))
        // т.е. Для F(3, 2) = F(2, 1) + 1 + F(3,1) => 1 + 1 + 1 => 3
        test(3, 1, 1);
        test(3, 2, 3);
        test(3, 3, 7);
        test(3, 4, 14);
        test(3, 5, 25);

        test(4, 1, 1);
        test(4, 2, 3);
        test(4, 3, 7);
        test(4, 4, 15);
        test(4, 5, 30);

        test(5, 1, 1);
        test(5, 2, 3);
        test(5, 3, 7);
        test(5, 4, 15);
        test(5, 5, 31);

        // Тесты на то, что n > m => вычисляются по формуле 2^m - 1
        test(10, 3, 7);
        test(100, 10, 1023);
    }
}
