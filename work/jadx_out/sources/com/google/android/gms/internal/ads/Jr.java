package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class Jr implements InterfaceC0447at {

    /* renamed from: k, reason: collision with root package name */
    public final boolean f8950k;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f8951l = new ArrayList(1);

    /* renamed from: m, reason: collision with root package name */
    public int f8952m;

    /* renamed from: n, reason: collision with root package name */
    public C1455xu f8953n;

    public Jr(boolean z5) {
        this.f8950k = z5;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public /* synthetic */ Map a() {
        return Collections.EMPTY_MAP;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final void b(Vz vz) {
        vz.getClass();
        ArrayList arrayList = this.f8951l;
        if (!arrayList.contains(vz)) {
            arrayList.add(vz);
            this.f8952m++;
        }
    }

    public final void g() {
        C1455xu c1455xu = this.f8953n;
        int i6 = AbstractC1230sp.f14158a;
        for (int i7 = 0; i7 < this.f8952m; i7++) {
            ((Vz) this.f8951l.get(i7)).i(c1455xu, this.f8950k);
        }
        this.f8953n = null;
    }

    public final void h(C1455xu c1455xu) {
        for (int i6 = 0; i6 < this.f8952m; i6++) {
            ((Vz) this.f8951l.get(i6)).getClass();
        }
    }

    public final void k(C1455xu c1455xu) {
        this.f8953n = c1455xu;
        for (int i6 = 0; i6 < this.f8952m; i6++) {
            ((Vz) this.f8951l.get(i6)).k(this, c1455xu, this.f8950k);
        }
    }

    public final void y(int i6) {
        C1455xu c1455xu = this.f8953n;
        int i7 = AbstractC1230sp.f14158a;
        for (int i8 = 0; i8 < this.f8952m; i8++) {
            ((Vz) this.f8951l.get(i8)).a(c1455xu, this.f8950k, i6);
        }
    }
}
