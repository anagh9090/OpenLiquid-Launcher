package f3;

import java.io.IOException;

/* renamed from: f3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1742c extends IOException {
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.IOException, f3.c] */
    public static C1742c a() {
        return new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
