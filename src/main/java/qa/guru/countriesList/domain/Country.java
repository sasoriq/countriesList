package qa.guru.countriesList.domain;

public record Country(String name, String code) {
    @Override
    public String name() {
        return name;
    }

    @Override
    public String code() {
        return code;
    }
}
