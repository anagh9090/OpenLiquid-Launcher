package com.google.android.gms.ads.internal.util;

import B1.B0;
import android.content.Context;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C0264Cd;
import com.google.android.gms.internal.ads.C0922lo;
import com.google.android.gms.internal.ads.C1049oj;
import com.google.android.gms.internal.ads.C1377w3;
import java.util.HashMap;
import java.util.Map;
import q3.C2030b;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public static B0 f7067a;

    /* renamed from: b, reason: collision with root package name */
    public static final Object f7068b = new Object();

    public t(Context context) {
        B0 b02;
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        synchronized (f7068b) {
            try {
                if (f7067a == null) {
                    AbstractC1293u7.a(context);
                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.W3)).booleanValue()) {
                        b02 = C0243l.j(context);
                    } else {
                        b02 = new B0(new P3.h(new C1049oj(context.getApplicationContext())), new C0922lo(5));
                        b02.d();
                    }
                    f7067a = b02;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [com.google.android.gms.internal.ads.Cd, java.lang.Object, com.google.android.gms.ads.internal.util.r] */
    public static r a(int i6, String str, HashMap hashMap, byte[] bArr) {
        byte[] bArr2;
        ?? c0264Cd = new C0264Cd();
        m2.h hVar = new m2.h(str, c0264Cd, 18, false);
        E1.j jVar = new E1.j();
        q qVar = new q(i6, str, c0264Cd, hVar, bArr, hashMap, jVar);
        if (E1.j.c()) {
            try {
                Map c6 = qVar.c();
                if (bArr == null) {
                    bArr2 = null;
                } else {
                    bArr2 = bArr;
                }
                if (E1.j.c()) {
                    jVar.d("onNetworkRequest", new C2030b(str, "GET", c6, bArr2));
                }
            } catch (C1377w3 e) {
                E1.k.h(e.getMessage());
            }
        }
        f7067a.b(qVar);
        return c0264Cd;
    }
}
