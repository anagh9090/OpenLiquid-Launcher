package com.google.android.gms.internal.ads;

import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.nj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1005nj implements Ug {

    /* renamed from: a, reason: collision with root package name */
    public final Map f13283a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f13284b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f13285c;

    /* renamed from: d, reason: collision with root package name */
    public final C1430xC f13286d;
    public final Kj e;

    public C1005nj(Map map, Map map2, Map map3, C1430xC c1430xC, Kj kj) {
        this.f13283a = map;
        this.f13284b = map2;
        this.f13285c = map3;
        this.f13286d = c1430xC;
        this.e = kj;
    }

    @Override // com.google.android.gms.internal.ads.Ug
    public final InterfaceC0615en a(int i6, String str) {
        InterfaceC0615en a6;
        InterfaceC0615en interfaceC0615en = (InterfaceC0615en) this.f13283a.get(str);
        if (interfaceC0615en != null) {
            return interfaceC0615en;
        }
        if (i6 != 1) {
            if (i6 == 4) {
                In in = (In) this.f13285c.get(str);
                if (in != null) {
                    return new C0659fn(in, new C1375w1(5));
                }
                a6 = (InterfaceC0615en) this.f13284b.get(str);
                if (a6 == null) {
                    return null;
                }
            } else {
                return null;
            }
        } else if (this.e.f9089d == null || (a6 = ((Ug) this.f13286d.e()).a(i6, str)) == null) {
            return null;
        }
        return new C0659fn(a6, new C1375w1(6));
    }
}
