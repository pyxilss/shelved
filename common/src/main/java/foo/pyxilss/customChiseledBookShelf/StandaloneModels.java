package foo.pyxilss.customChiseledBookShelf;

public class StandaloneModels {
    private static StandaloneModelAccess access;

    public static void init(StandaloneModelAccess modelAccess) {
        access = modelAccess;
    }

    public static StandaloneModelAccess get() {
        return access;
    }
}
