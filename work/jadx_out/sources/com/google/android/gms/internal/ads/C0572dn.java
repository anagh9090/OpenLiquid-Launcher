package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import j0.C1841a;
import n0.C1969b;

/* renamed from: com.google.android.gms.internal.ads.dn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0572dn {

    /* renamed from: a, reason: collision with root package name */
    public l0.d f11898a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f11899b;

    public C0572dn(Context context) {
        this.f11899b = context;
    }

    public final W2.a a() {
        int i6;
        C1969b c1969b;
        try {
            Context context = this.f11899b;
            int i7 = Build.VERSION.SDK_INT;
            C1841a c1841a = C1841a.f21870a;
            if (i7 >= 30) {
                c1841a.a();
            }
            if (i7 >= 30) {
                i6 = c1841a.a();
            } else {
                i6 = 0;
            }
            l0.d dVar = null;
            if (i6 >= 5) {
                c1969b = new C1969b(context);
            } else {
                c1969b = null;
            }
            if (c1969b != null) {
                dVar = new l0.d(c1969b);
            }
            this.f11898a = dVar;
            if (dVar == null) {
                return At.N(new IllegalStateException("MeasurementManagerFutures is null"));
            }
            return dVar.b();
        } catch (Exception e) {
            return At.N(e);
        }
    }
}
