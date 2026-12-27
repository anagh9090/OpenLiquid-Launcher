package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import java.util.List;

/* loaded from: classes.dex */
public final class Z1 implements F {

    /* renamed from: a, reason: collision with root package name */
    public final F f11102a;

    /* renamed from: b, reason: collision with root package name */
    public final C1110q f11103b;

    /* renamed from: c, reason: collision with root package name */
    public Qq f11104c;

    public Z1(F f6, C1110q c1110q) {
        this.f11102a = f6;
        this.f11103b = c1110q;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void c() {
        this.f11102a.c();
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void e(long j6, long j7) {
        Qq qq = this.f11104c;
        if (qq != null) {
            int i6 = 0;
            while (true) {
                SparseArray sparseArray = (SparseArray) qq.f9902n;
                if (i6 >= sparseArray.size()) {
                    break;
                }
                Y1 y12 = ((C0457b2) sparseArray.valueAt(i6)).g;
                if (y12 != null) {
                    y12.mo9e();
                }
                i6++;
            }
        }
        this.f11102a.e(j6, j7);
    }

    @Override // com.google.android.gms.internal.ads.F
    public final F f() {
        return this.f11102a;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final int h(G g, J j6) {
        return this.f11102a.h(g, j6);
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void i(H h6) {
        Qq qq = new Qq(h6, this.f11103b);
        this.f11104c = qq;
        this.f11102a.i(qq);
    }

    @Override // com.google.android.gms.internal.ads.F
    public final List j() {
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        return Iu.f8795o;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final boolean k(G g) {
        return this.f11102a.k(g);
    }
}
