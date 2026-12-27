package I2;

/* loaded from: classes.dex */
public final class x extends Exception {
    public x(Exception exc) {
        super("Error thrown initializing StaticLayout " + exc.getMessage(), exc);
    }
}
