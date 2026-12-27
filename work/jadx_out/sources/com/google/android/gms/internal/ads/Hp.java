package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class Hp {

    /* renamed from: a, reason: collision with root package name */
    public final Context f8640a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f8641b;

    /* renamed from: c, reason: collision with root package name */
    public final Wv f8642c;

    /* renamed from: d, reason: collision with root package name */
    public final RunnableC1496yr f8643d;
    public final C0875kl e;

    /* renamed from: f, reason: collision with root package name */
    public long f8644f = 0;
    public int g = 0;

    public Hp(Context context, Wv wv, Set set, RunnableC1496yr runnableC1496yr, C0875kl c0875kl) {
        this.f8640a = context;
        this.f8642c = wv;
        this.f8641b = set;
        this.f8643d = runnableC1496yr;
        this.e = c0875kl;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.gms.internal.ads.Bv, W2.a, com.google.android.gms.internal.ads.Kv] */
    public final Kv a(Object obj, Bundle bundle) {
        InterfaceC1320ur j6 = K.j(this.f8640a, 8);
        j6.d();
        Set<Gp> set = this.f8641b;
        ArrayList arrayList = new ArrayList(set.size());
        List arrayList2 = new ArrayList();
        C1161r7 c1161r7 = AbstractC1293u7.Na;
        B1.r rVar = B1.r.f441d;
        boolean isEmpty = ((String) rVar.f444c.a(c1161r7)).isEmpty();
        SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
        if (!isEmpty) {
            arrayList2 = Arrays.asList(((String) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r7)).split(","));
        }
        List list = arrayList2;
        A1.r rVar2 = A1.r.f67A;
        rVar2.f75j.getClass();
        this.f8644f = SystemClock.elapsedRealtime();
        Bundle bundle2 = new Bundle();
        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f14513S1)).booleanValue() && bundle != null) {
            rVar2.f75j.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            if (obj instanceof Bundle) {
                bundle.putLong("client-signals-start", currentTimeMillis);
            } else {
                bundle.putLong("gms-signals-start", currentTimeMillis);
            }
        }
        for (Gp gp : set) {
            if (!list.contains(String.valueOf(gp.b()))) {
                if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.o5)).booleanValue() || gp.b() != 44) {
                    A1.r.f67A.f75j.getClass();
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    W2.a e = gp.e();
                    e.a(new RunnableC1044oe(this, elapsedRealtime, gp, bundle2), AbstractC0257Bd.f7313f);
                    arrayList.add(e);
                }
            }
        }
        AbstractC1191ru m5 = AbstractC1191ru.m(arrayList);
        CallableC0566dh callableC0566dh = new CallableC0566dh(arrayList, obj, bundle, bundle2, 2);
        ?? bv = new Bv(m5, true, false);
        bv.f9115z = new Jv(bv, callableC0566dh, this.f8642c);
        bv.v();
        if (RunnableC1540zr.a()) {
            L.h0(bv, this.f8643d, j6, false);
        }
        return bv;
    }
}
