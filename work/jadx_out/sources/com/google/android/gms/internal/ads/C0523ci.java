package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.gms.internal.ads.ci, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0523ci extends AbstractC1429xB implements Oh, InterfaceC0436ai {

    /* renamed from: m, reason: collision with root package name */
    public final C1539zq f11631m;

    /* renamed from: n, reason: collision with root package name */
    public final AtomicBoolean f11632n;

    public C0523ci(Set set, C1539zq c1539zq) {
        super(set);
        this.f11632n = new AtomicBoolean();
        this.f11631m = c1539zq;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0436ai
    public final void h() {
        if (this.f11631m.f15945b == 1) {
            i1();
        }
    }

    public final void i1() {
        B1.Z0 z02;
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Y6)).booleanValue() && this.f11632n.compareAndSet(false, true) && (z02 = this.f11631m.f15951e0) != null && z02.f378k == 3) {
            g1(new C0922lo(24, this));
        }
    }

    @Override // com.google.android.gms.internal.ads.Oh
    public final void s() {
        int i6 = this.f11631m.f15945b;
        if (i6 != 2 && i6 != 5 && i6 != 4 && i6 != 6 && i6 != 7) {
            return;
        }
        i1();
    }
}
