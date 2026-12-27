package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.qF, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1126qF extends AbstractC0906lF {
    public static final Object e = new Object();

    /* renamed from: c, reason: collision with root package name */
    public final Object f13804c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f13805d;

    public C1126qF(AbstractC0519ce abstractC0519ce, Object obj, Object obj2) {
        super(abstractC0519ce);
        this.f13804c = obj;
        this.f13805d = obj2;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0906lF, com.google.android.gms.internal.ads.AbstractC0519ce
    public final int a(Object obj) {
        Object obj2;
        if (e.equals(obj) && (obj2 = this.f13805d) != null) {
            obj = obj2;
        }
        return this.f12924b.a(obj);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0906lF, com.google.android.gms.internal.ads.AbstractC0519ce
    public final C0292Gd d(int i6, C0292Gd c0292Gd, boolean z5) {
        this.f12924b.d(i6, c0292Gd, z5);
        if (AbstractC1230sp.c(c0292Gd.f8332b, this.f13805d) && z5) {
            c0292Gd.f8332b = e;
        }
        return c0292Gd;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0906lF, com.google.android.gms.internal.ads.AbstractC0519ce
    public final C0353Qd e(int i6, C0353Qd c0353Qd, long j6) {
        this.f12924b.e(i6, c0353Qd, j6);
        if (AbstractC1230sp.c(c0353Qd.f9840a, this.f13804c)) {
            c0353Qd.f9840a = C0353Qd.f9838m;
        }
        return c0353Qd;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0906lF, com.google.android.gms.internal.ads.AbstractC0519ce
    public final Object f(int i6) {
        Object f6 = this.f12924b.f(i6);
        if (AbstractC1230sp.c(f6, this.f13805d)) {
            return e;
        }
        return f6;
    }
}
