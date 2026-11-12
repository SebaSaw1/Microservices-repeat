package pl.kurs.amount.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import pl.kurs.amount.model.dto.AmountDto;
import pl.kurs.amount.service.AmountService;

@RestController
@RequestMapping("/api/v1/amount")
public class AmountController {

    private final AmountService amountService;
    private final String instance;

    public AmountController(AmountService amountService, @Value("${app.instance-name}") String instance) {
        this.amountService = amountService;
        this.instance = instance;
    }

    @PostMapping("/add/{value}")
    public AmountDto add(@PathVariable long value) {
        return new AmountDto(amountService.addAmount(value), instance);
    }

    @GetMapping
    public AmountDto getAmount() {
        return new AmountDto(amountService.getAmount(), instance);
    }

    @DeleteMapping
    public AmountDto reset() {
        return new AmountDto(amountService.reset(), instance);
    }
}