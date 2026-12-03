package net.parksy;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class CountryCode {
    private final String code;
    private final String description;

    public CountryCode(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static List<CountryCode> getCountryCodes() {
        return Stream.of(
                new CountryCode("AU", "AUSTRALIA"),
                new CountryCode("BR", "BRAZIL"),
                new CountryCode("CA", "CANADA"),
                new CountryCode("CN", "CHINA"),
                new CountryCode("DE", "GERMANY"),
                new CountryCode("FR", "FRANCE"),
                new CountryCode("GB", "UNITED KINGDOM"),
                new CountryCode("IN", "INDIA"),
                new CountryCode("IT", "ITALY"),
                new CountryCode("JP", "JAPAN"),
                new CountryCode("MX", "MEXICO"),
                new CountryCode("NZ", "NEW ZEALAND"),
                new CountryCode("US", "UNITED STATES")
        ).sorted(Comparator.comparingInt((CountryCode country) -> switch (country.getCode()) {
            case "MX" -> 0;
            case "IN" -> 1;
            default -> 2;
        }).thenComparing(CountryCode::getCode)).toList();
    }
}