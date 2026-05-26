package com.re.session11_bai1.logistics;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class ShippingFeeCalculatorTest {

    private final ShippingFeeCalculator calculator = new ShippingFeeCalculator();

    @Test
    void testWeightUnderOrEqual1kg_DistanceUnder10km() {
        double fee = calculator.calculateFee(1.0, 5.0);
        assertThat(fee).isEqualTo(50000);
    }

    @Test
    void testWeightGreaterThan1kg_Integer_DistanceBetween10And50km() {
        double fee = calculator.calculateFee(3.0, 20.0);
        assertThat(fee).isEqualTo(170000);
    }

    @Test
    void testWeightFractional_DistanceGreaterThan50km() {
        double fee = calculator.calculateFee(1.5, 60.0);
        assertThat(fee).isEqualTo(300000);
    }

    @Test
    void testDistanceExactly10kmAnd50km() {
        double fee10 = calculator.calculateFee(2.0, 10.0);
        assertThat(fee10).isEqualTo(110000);

        double fee50 = calculator.calculateFee(2.0, 50.0);
        assertThat(fee50).isEqualTo(310000);
    }

    @Test
    void testInvalidInputThrowsException() {
        assertThatThrownBy(() -> calculator.calculateFee(0, 10))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> calculator.calculateFee(2, -5))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
