package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.gq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0706gq implements InterfaceC1542zt {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12289a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Qq f12290b;

    public /* synthetic */ C0706gq(Qq qq, int i6) {
        this.f12289a = i6;
        this.f12290b = qq;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1542zt
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        switch (this.f12289a) {
            case 0:
                E1.k.f();
                com.google.android.gms.ads.internal.util.E.k("Failed to get a cache key, reverting to legacy flow.");
                Qq qq = this.f12290b;
                C0750hq c0750hq = new C0750hq(null, qq.D());
                qq.f9902n = c0750hq;
                return c0750hq;
            default:
                C0910lc c0910lc = (C0910lc) obj;
                C0750hq c0750hq2 = new C0750hq(c0910lc, new C0575dr(c0910lc.f12939t));
                this.f12290b.f9902n = c0750hq2;
                return c0750hq2;
        }
    }
}
