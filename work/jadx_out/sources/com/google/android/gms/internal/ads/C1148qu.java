package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.qu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1148qu extends AbstractC1191ru {

    /* renamed from: m, reason: collision with root package name */
    public final transient int f13904m;

    /* renamed from: n, reason: collision with root package name */
    public final transient int f13905n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ AbstractC1191ru f13906o;

    public C1148qu(AbstractC1191ru abstractC1191ru, int i6, int i7) {
        this.f13906o = abstractC1191ru;
        this.f13904m = i6;
        this.f13905n = i7;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu
    public final int d() {
        return this.f13906o.e() + this.f13904m + this.f13905n;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu
    public final int e() {
        return this.f13906o.e() + this.f13904m;
    }

    @Override // java.util.List
    public final Object get(int i6) {
        Ct.k(i6, this.f13905n);
        return this.f13906o.get(i6 + this.f13904m);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu
    public final boolean i() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu
    public final Object[] j() {
        return this.f13906o.j();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1191ru, java.util.List
    /* renamed from: k */
    public final AbstractC1191ru subList(int i6, int i7) {
        Ct.V(i6, i7, this.f13905n);
        int i8 = this.f13904m;
        return this.f13906o.subList(i6 + i8, i7 + i8);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f13905n;
    }
}
