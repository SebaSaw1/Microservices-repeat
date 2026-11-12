package pl.kurs.amount.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import pl.kurs.amount.exception.ResultValueCannotBeNullException;

@Service
@RequiredArgsConstructor
public class AmountService {

    private static final String AMOUNT_KEY = "amount:sum";

    private final StringRedisTemplate redisTemplate;


    public long addAmount(long value) {
        Long result = redisTemplate.opsForValue().increment(AMOUNT_KEY, value);
        if (result == null) {
            throw new ResultValueCannotBeNullException();
        }
        return result;
    }

    public long getAmount() {
        String value = redisTemplate.opsForValue().get(AMOUNT_KEY);
        return value == null ? 0L : Long.parseLong(value);
    }

    public long reset() {
        redisTemplate.delete(AMOUNT_KEY);
        return 0L;
    }
}
