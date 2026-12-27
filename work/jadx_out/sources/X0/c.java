package X0;

import java.io.IOException;

/* loaded from: classes.dex */
public final class c extends IOException {
    public c(String str, IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(str), indexOutOfBoundsException);
    }

    public c(IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
    }

    public c(String str, int i6, IOException iOException) {
        super(str + ", status code: " + i6, iOException);
    }

    public c(int i6, int i7) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space (pos " + i6 + " limit " + i7 + ").");
    }
}
