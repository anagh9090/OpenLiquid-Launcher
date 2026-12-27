package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.rF, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1169rF extends AbstractC0519ce {

    /* renamed from: b, reason: collision with root package name */
    public final C1337v7 f13951b;

    public C1169rF(C1337v7 c1337v7) {
        this.f13951b = c1337v7;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0519ce
    public final int a(Object obj) {
        if (obj == C1126qF.e) {
            return 0;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0519ce
    public final int b() {
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0519ce
    public final int c() {
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0519ce
    public final C0292Gd d(int i6, C0292Gd c0292Gd, boolean z5) {
        Integer num;
        Object obj = null;
        if (z5) {
            num = 0;
        } else {
            num = null;
        }
        if (z5) {
            obj = C1126qF.e;
        }
        Object obj2 = obj;
        C0591e6 c0591e6 = C0591e6.f11984b;
        c0292Gd.b(num, obj2, 0, -9223372036854775807L, true);
        return c0292Gd;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0519ce
    public final C0353Qd e(int i6, C0353Qd c0353Qd, long j6) {
        Object obj = C0353Qd.f9838m;
        c0353Qd.a(this.f13951b, false, true, null, -9223372036854775807L);
        c0353Qd.f9846i = true;
        return c0353Qd;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0519ce
    public final Object f(int i6) {
        return C1126qF.e;
    }
}
