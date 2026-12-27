package S4;

import P4.AbstractC0108p;

/* loaded from: classes.dex */
public final class d extends g {

    /* renamed from: n, reason: collision with root package name */
    public static final d f3153n;

    /* JADX WARN: Type inference failed for: r0v0, types: [S4.d, P4.p, S4.g] */
    static {
        int i6 = j.f3161c;
        int i7 = j.f3162d;
        long j6 = j.e;
        String str = j.f3159a;
        ?? abstractC0108p = new AbstractC0108p();
        abstractC0108p.f3155m = new b(i6, i7, j6, str);
        f3153n = abstractC0108p;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // P4.AbstractC0108p
    public final String toString() {
        return "Dispatchers.Default";
    }
}
