package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.ie, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0782ie extends D.u {

    /* renamed from: l, reason: collision with root package name */
    public final InterfaceC0306Ie f12506l;

    /* renamed from: m, reason: collision with root package name */
    public final AbstractC1088pe f12507m;

    /* renamed from: n, reason: collision with root package name */
    public final String f12508n;

    /* renamed from: o, reason: collision with root package name */
    public final String[] f12509o;

    public C0782ie(InterfaceC0306Ie interfaceC0306Ie, AbstractC1088pe abstractC1088pe, String str, String[] strArr) {
        super(2);
        this.f12506l = interfaceC0306Ie;
        this.f12507m = abstractC1088pe;
        this.f12508n = str;
        this.f12509o = strArr;
        A1.r.f67A.f90y.f12676k.add(this);
    }

    @Override // D.u
    public final void d() {
        try {
            this.f12507m.r(this.f12508n, this.f12509o);
        } finally {
            com.google.android.gms.ads.internal.util.J.f6997l.post(new G4(12, this));
        }
    }

    @Override // D.u
    public final W2.a e() {
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14479M1)).booleanValue() && (this.f12507m instanceof C1307ue)) {
            return AbstractC0257Bd.e.c(new CallableC1262td(1, this));
        }
        return super.e();
    }
}
