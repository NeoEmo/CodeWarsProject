package codewars.practice.a2;

import java.math.BigInteger;

public class Faberge {
    public static BigInteger height(BigInteger n, BigInteger m) {
        if (n.equals(BigInteger.ZERO) || m.equals(BigInteger.ZERO)) {
            return BigInteger.ZERO;
        }
        int eggs = n.intValue();
        int tries = m.intValue();
        int limit = Math.min(eggs, tries);

        BigInteger sum = BigInteger.ZERO;
        BigInteger comb = BigInteger.ONE;
        for (int i = 1; i <= limit; i++) {
            comb = comb.multiply(BigInteger.valueOf(tries - i + 1))
                    .divide(BigInteger.valueOf(i));
            sum = sum.add(comb);
        }
        return sum;
    }
}

/**
 * Лог попыток, а их было три:
 * 1) Попытка была наиболее успешная, там использовался HashMap,
 * однако переполнялся стек и ничего не возможно было сделать.
 * 2) Попытка была через двухмерный массив, однако он уже не успевал по времени, т.к. размеры n и m <= 20000
 * 3) Это реализация, которая рабочая сейчас
 * Реализации 1 и 2 взяты с дипсика, т.к. я их уже успешно удалил у себя,
 * хотя первая реализация была полностью сделана мной =)
 * **/

/*
* import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

public class Faberge {
    private static final Map<String, BigInteger> cache = new HashMap<>();

    public static BigInteger height(BigInteger n, BigInteger m) {
        // Базовые случаи
        if (n.equals(BigInteger.ZERO) || m.equals(BigInteger.ZERO)) return BigInteger.ZERO;
        if (m.equals(BigInteger.ONE)) return BigInteger.ONE;
        if (n.equals(BigInteger.ONE)) return m;
        if (n.equals(BigInteger.TWO)) return m.multiply(m.add(BigInteger.ONE)).divide(BigInteger.TWO);
        if (n.compareTo(m) > 0) {
            // 2^m - 1
            return BigInteger.ONE.shiftLeft(m.intValue()).subtract(BigInteger.ONE);
        }

        String key = n + ":" + m;
        if (cache.containsKey(key)) return cache.get(key);

        BigInteger result = height(n.subtract(BigInteger.ONE), m.subtract(BigInteger.ONE))
                .add(BigInteger.ONE)
                .add(height(n, m.subtract(BigInteger.ONE)));
        cache.put(key, result);
        return result;
    }
}
* */

/*
* package codewars.practice.a2;

import java.math.BigInteger;

public class Faberge {
    public static BigInteger height(BigInteger n, BigInteger m) {
        // Базовые случаи
        if (n.equals(BigInteger.ZERO) || m.equals(BigInteger.ZERO)) return BigInteger.ZERO;
        if (m.equals(BigInteger.ONE)) return BigInteger.ONE;
        if (n.equals(BigInteger.ONE)) return m;

        int eggs = n.intValue();   // безопасно, т.к. тесты в пределах int
        int tries = m.intValue();

        // Если яиц больше, чем попыток, лишние яйца не дают преимущества
        if (eggs > tries) eggs = tries;

        // Таблица DP: dp[i][j] — максимальное количество этажей для i яиц и j попыток
        BigInteger[][] dp = new BigInteger[eggs + 1][tries + 1];

        // Инициализация
        for (int i = 0; i <= eggs; i++) {
            dp[i][0] = BigInteger.ZERO;          // ноль попыток
            dp[i][1] = BigInteger.ONE;           // одна попытка -> 1 этаж
        }
        for (int j = 0; j <= tries; j++) {
            dp[0][j] = BigInteger.ZERO;          // ноль яиц
            dp[1][j] = BigInteger.valueOf(j);    // одно яйцо -> j этажей
        }

        // Заполнение таблицы
        for (int i = 2; i <= eggs; i++) {
            for (int j = 2; j <= tries; j++) {
                // F(i,j) = F(i-1, j-1) + 1 + F(i, j-1)
                dp[i][j] = dp[i-1][j-1].add(BigInteger.ONE).add(dp[i][j-1]);
            }
        }

        return dp[eggs][tries];
    }
}
* */