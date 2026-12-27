package H0;

import java.util.Objects;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f1432a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1433b;

    public b(String str) {
        this.f1432a = str;
        this.f1433b = 0;
    }

    public b(byte[] bArr) {
        Objects.requireNonNull(bArr);
        this.f1432a = null;
        this.f1433b = 1;
    }

    public b(String str, int i6) {
        this.f1432a = str;
        this.f1433b = i6;
    }
}
