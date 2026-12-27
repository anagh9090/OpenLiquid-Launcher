package com.google.android.gms.internal.ads;

import I2.C0057a;
import android.content.Context;
import android.os.Looper;

/* renamed from: com.google.android.gms.internal.ads.us, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1321us {

    /* renamed from: a, reason: collision with root package name */
    public final Context f14905a;

    /* renamed from: b, reason: collision with root package name */
    public final Looper f14906b;

    public C1321us(Context context, Looper looper) {
        this.f14905a = context;
        this.f14906b = looper;
    }

    public final void a(String str) {
        Bs x2 = Cs.x();
        String packageName = this.f14905a.getPackageName();
        x2.e();
        Cs.y((Cs) x2.f8546l, packageName);
        x2.e();
        Cs.A((Cs) x2.f8546l);
        C1541zs x5 = As.x();
        x5.e();
        As.y((As) x5.f8546l, str);
        x5.e();
        As.z((As) x5.f8546l);
        x2.e();
        Cs.z((Cs) x2.f8546l, (As) x5.b());
        C0057a c0057a = new C0057a(this.f14905a, this.f14906b, (Cs) x2.b());
        synchronized (c0057a.f1561o) {
            try {
                if (!c0057a.f1557k) {
                    c0057a.f1557k = true;
                    ((Gs) c0057a.f1559m).n();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
