package androidx.lifecycle;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public EnumC0210m f6289a;

    /* renamed from: b, reason: collision with root package name */
    public p f6290b;

    public final void a(r rVar, EnumC0209l enumC0209l) {
        EnumC0210m a6 = enumC0209l.a();
        EnumC0210m enumC0210m = this.f6289a;
        I4.d.e(enumC0210m, "state1");
        if (a6.compareTo(enumC0210m) < 0) {
            enumC0210m = a6;
        }
        this.f6289a = enumC0210m;
        this.f6290b.a(rVar, enumC0209l);
        this.f6289a = a6;
    }
}
