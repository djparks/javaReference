package net.parksy;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;

class CountryCodeTest {
    @Test
    void constructorExposesCodeAndDescription() {
        CountryCode country = new CountryCode("IN", "INDIA");

        assertThat(country.getCode()).isEqualTo("IN");
        assertThat(country.getDescription()).isEqualTo("INDIA");
    }

    @Test
    void countryCodesPrioritizeMexicoAndIndiaThenSortByCode() {
        assertThat(CountryCode.getCountryCodes())
                .extracting(CountryCode::getCode, CountryCode::getDescription)
                .containsExactly(
                        tuple("MX", "MEXICO"),
                        tuple("IN", "INDIA"),
                        tuple("AU", "AUSTRALIA"),
                        tuple("BR", "BRAZIL"),
                        tuple("CA", "CANADA"),
                        tuple("CN", "CHINA"),
                        tuple("DE", "GERMANY"),
                        tuple("FR", "FRANCE"),
                        tuple("GB", "UNITED KINGDOM"),
                        tuple("IT", "ITALY"),
                        tuple("JP", "JAPAN"),
                        tuple("NZ", "NEW ZEALAND"),
                        tuple("US", "UNITED STATES")
                );
    }
}