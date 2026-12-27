package B1;

import android.content.Context;

/* renamed from: B1.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0019h extends AbstractC0033o {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f409b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Y0 f410c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f411d;
    public final /* synthetic */ C0031n e;

    public C0019h(C0031n c0031n, Context context, Y0 y02, String str) {
        this.f409b = context;
        this.f410c = y02;
        this.f411d = str;
        this.e = c0031n;
    }

    @Override // B1.AbstractC0033o
    public final Object a() {
        C0031n.H(this.f409b, "search");
        return new I();
    }

    @Override // B1.AbstractC0033o
    public final Object b(Q q5) {
        return q5.k1(new d2.b(this.f409b), this.f410c, this.f411d, 242402000);
    }

    @Override // B1.AbstractC0033o
    public final /* bridge */ /* synthetic */ Object c() {
        return ((I0) this.e.f429l).l(this.f409b, this.f410c, this.f411d, null, 3);
    }
}
