package h5;

/* renamed from: h5.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1815t extends T4.J {

    /* renamed from: l, reason: collision with root package name */
    public final T4.t f21800l;

    /* renamed from: m, reason: collision with root package name */
    public final long f21801m;

    public C1815t(T4.t tVar, long j6) {
        this.f21800l = tVar;
        this.f21801m = j6;
    }

    @Override // T4.J
    public final long a() {
        return this.f21801m;
    }

    @Override // T4.J
    public final T4.t c() {
        return this.f21800l;
    }

    @Override // T4.J
    public final d5.h g() {
        throw new IllegalStateException("Cannot read raw response body of a converted body.");
    }
}
