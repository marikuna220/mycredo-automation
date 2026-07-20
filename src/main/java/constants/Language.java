package constants;

/**
 * წარმოადგენს ენებს, რომლებზეც ავტორიზაციის ნეგატიური ტესტ-მონაცემები
 * (არასწორი username/password) არის შედგენილი.
 * displayName გამოიყენება ტესტის აღწერაში/ანგარიშში საჩვენებლად.
 */
public enum Language {

    GEORGIAN("ქართული"),
    MEGRELIAN("მეგრული"),
    SVAN("სვანური");

    private final String displayName;

    Language(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}