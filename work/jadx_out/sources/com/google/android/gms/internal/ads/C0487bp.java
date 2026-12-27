package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* renamed from: com.google.android.gms.internal.ads.bp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0487bp implements Fp {

    /* renamed from: a, reason: collision with root package name */
    public final B1.b1 f11509a;

    /* renamed from: b, reason: collision with root package name */
    public final E1.a f11510b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f11511c;

    public C0487bp(B1.b1 b1Var, E1.a aVar, boolean z5) {
        this.f11509a = b1Var;
        this.f11510b = aVar;
        this.f11511c = z5;
    }

    @Override // com.google.android.gms.internal.ads.Fp
    public final void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        C1161r7 c1161r7 = AbstractC1293u7.f14471K4;
        B1.r rVar = B1.r.f441d;
        if (this.f11510b.f1052m >= ((Integer) rVar.f444c.a(c1161r7)).intValue()) {
            bundle.putString("app_open_version", "2");
        }
        if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14476L4)).booleanValue()) {
            bundle.putBoolean("app_switched", this.f11511c);
        }
        B1.b1 b1Var = this.f11509a;
        if (b1Var != null) {
            int i6 = b1Var.f392k;
            if (i6 == 1) {
                bundle.putString("avo", "p");
            } else if (i6 == 2) {
                bundle.putString("avo", "l");
            }
        }
    }
}
