package com.fooddelivery.config;

import com.fooddelivery.strategy.DeliveryFeeStrategy;
import com.fooddelivery.strategy.DistanceBasedFeeStrategy;
import com.fooddelivery.strategy.FlatFeeStrategy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class DeliveryFeeConfig {

    @Bean
    @ConditionalOnProperty(name = "delivery.fee.rule", havingValue = "distance", matchIfMissing = true)
    public DeliveryFeeStrategy distanceBasedFee(
            @Value("${delivery.fee.rate-per-km:50}") BigDecimal ratePerKm) {
        return new DistanceBasedFeeStrategy(ratePerKm);
    }

    @Bean
    @ConditionalOnProperty(name = "delivery.fee.rule", havingValue = "flat")
    public DeliveryFeeStrategy flatFee(
            @Value("${delivery.fee.flat-amount:300}") BigDecimal flatAmount) {
        return new FlatFeeStrategy(flatAmount);
    }
}
