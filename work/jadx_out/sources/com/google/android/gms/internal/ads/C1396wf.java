package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.wf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1396wf {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15184a;

    /* renamed from: b, reason: collision with root package name */
    public final C1308uf f15185b;

    /* renamed from: c, reason: collision with root package name */
    public C0924lq f15186c;

    /* renamed from: d, reason: collision with root package name */
    public C0618eq f15187d;
    public Bi e;

    /* renamed from: f, reason: collision with root package name */
    public C1530zh f15188f;

    public /* synthetic */ C1396wf(C1308uf c1308uf, int i6) {
        this.f15184a = i6;
        this.f15185b = c1308uf;
    }

    public C1440xf a() {
        Ct.J(Bi.class, this.e);
        Ct.J(C1530zh.class, this.f15188f);
        return new C1440xf(this.f15185b, this.e, this.f15188f, new Yi(), this.f15186c, this.f15187d);
    }

    public C0294Gf b() {
        Ct.J(Bi.class, this.e);
        Ct.J(C1530zh.class, this.f15188f);
        return new C0294Gf(this.f15185b, this.e, this.f15188f, new Yi(), this.f15186c, this.f15187d);
    }

    public final /* bridge */ Object c() {
        switch (this.f15184a) {
            case 0:
                return a();
            default:
                return b();
        }
    }
}
