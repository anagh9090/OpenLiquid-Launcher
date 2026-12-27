package T4;

/* loaded from: classes.dex */
public final class H extends J {

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f3350l;

    /* renamed from: m, reason: collision with root package name */
    public final long f3351m;

    /* renamed from: n, reason: collision with root package name */
    public final Object f3352n;

    /* renamed from: o, reason: collision with root package name */
    public final d5.h f3353o;

    public /* synthetic */ H(Object obj, long j6, d5.h hVar, int i6) {
        this.f3350l = i6;
        this.f3352n = obj;
        this.f3351m = j6;
        this.f3353o = hVar;
    }

    @Override // T4.J
    public final long a() {
        switch (this.f3350l) {
            case 0:
                return this.f3351m;
            default:
                return this.f3351m;
        }
    }

    @Override // T4.J
    public final t c() {
        switch (this.f3350l) {
            case 0:
                return (t) this.f3352n;
            default:
                String str = (String) this.f3352n;
                if (str == null) {
                    return null;
                }
                try {
                    return t.a(str);
                } catch (IllegalArgumentException unused) {
                    return null;
                }
        }
    }

    @Override // T4.J
    public final d5.h g() {
        switch (this.f3350l) {
            case 0:
                return (d5.f) this.f3353o;
            default:
                return (d5.q) this.f3353o;
        }
    }
}
