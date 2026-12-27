package androidx.lifecycle;

/* loaded from: classes.dex */
public final class J implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final t f6260k;

    /* renamed from: l, reason: collision with root package name */
    public final EnumC0209l f6261l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6262m;

    public J(t tVar, EnumC0209l enumC0209l) {
        I4.d.e(tVar, "registry");
        I4.d.e(enumC0209l, "event");
        this.f6260k = tVar;
        this.f6261l = enumC0209l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.f6262m) {
            this.f6260k.d(this.f6261l);
            this.f6262m = true;
        }
    }
}
