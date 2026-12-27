package com.google.android.gms.ads.internal.util;

import com.google.android.gms.internal.ads.C0264Cd;
import com.google.android.gms.internal.ads.G3;
import com.google.android.gms.internal.ads.I3;
import java.util.Map;
import q3.C2030b;

/* loaded from: classes.dex */
public final class s extends I3 {

    /* renamed from: w, reason: collision with root package name */
    public final C0264Cd f7065w;

    /* renamed from: x, reason: collision with root package name */
    public final E1.j f7066x;

    public s(String str, C0264Cd c0264Cd) {
        super(0, str, new f5.h(26, c0264Cd));
        this.f7065w = c0264Cd;
        E1.j jVar = new E1.j();
        this.f7066x = jVar;
        if (!E1.j.c()) {
            return;
        }
        jVar.d("onNetworkRequest", new C2030b(str, "GET", (Map) null, (byte[]) null));
    }

    @Override // com.google.android.gms.internal.ads.I3
    public final V0.b a(G3 g32) {
        return new V0.b(g32, com.google.android.gms.internal.ads.L.A(g32));
    }

    @Override // com.google.android.gms.internal.ads.I3
    public final void e(Object obj) {
        byte[] bArr;
        G3 g32 = (G3) obj;
        Map map = g32.f8265c;
        E1.j jVar = this.f7066x;
        jVar.getClass();
        if (E1.j.c()) {
            int i6 = g32.f8263a;
            jVar.d("onNetworkResponse", new E1.h(i6, map));
            if (i6 < 200 || i6 >= 300) {
                jVar.d("onNetworkRequestError", new E1.g(null, 0));
            }
        }
        if (E1.j.c() && (bArr = g32.f8264b) != null) {
            jVar.d("onNetworkResponseBody", new R0.f(3, bArr));
        }
        this.f7065w.b(g32);
    }
}
