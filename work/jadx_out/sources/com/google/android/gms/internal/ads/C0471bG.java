package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.bG, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0471bG extends AbstractC0777iG implements Comparable {

    /* renamed from: o, reason: collision with root package name */
    public final int f11466o;

    /* renamed from: p, reason: collision with root package name */
    public final int f11467p;

    public C0471bG(int i6, C1219se c1219se, int i7, C0601eG c0601eG, int i8) {
        super(i6, c1219se, i7);
        int i9;
        this.f11466o = Ct.t(i8, c0601eG.f12011p) ? 1 : 0;
        A0 a02 = this.f12505n;
        int i10 = a02.f7135r;
        int i11 = -1;
        if (i10 != -1 && (i9 = a02.f7136s) != -1) {
            i11 = i10 * i9;
        }
        this.f11467p = i11;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0777iG
    public final int a() {
        return this.f11466o;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0777iG
    public final /* bridge */ /* synthetic */ boolean b(AbstractC0777iG abstractC0777iG) {
        return false;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f11467p, ((C0471bG) obj).f11467p);
    }
}
