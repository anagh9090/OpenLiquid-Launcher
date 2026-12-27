package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.fr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0663fr {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f12186a = new HashMap();

    public final C0619er a(Yq yq, Context context, Uq uq, Yi yi) {
        Zq zq;
        HashMap hashMap = this.f12186a;
        C0619er c0619er = (C0619er) hashMap.get(yq);
        if (c0619er == null) {
            if (yq == Yq.f11082k) {
                C1161r7 c1161r7 = AbstractC1293u7.I5;
                B1.r rVar = B1.r.f441d;
                int intValue = ((Integer) rVar.f444c.a(c1161r7)).intValue();
                C1161r7 c1161r72 = AbstractC1293u7.O5;
                SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
                zq = new Zq(context, yq, intValue, ((Integer) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).intValue(), ((Integer) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.Q5)).intValue(), (String) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.S5), (String) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.K5), (String) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.M5));
            } else if (yq == Yq.f11083l) {
                C1161r7 c1161r73 = AbstractC1293u7.J5;
                B1.r rVar2 = B1.r.f441d;
                int intValue2 = ((Integer) rVar2.f444c.a(c1161r73)).intValue();
                C1161r7 c1161r74 = AbstractC1293u7.P5;
                SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t72 = rVar2.f444c;
                zq = new Zq(context, yq, intValue2, ((Integer) sharedPreferencesOnSharedPreferenceChangeListenerC1249t72.a(c1161r74)).intValue(), ((Integer) sharedPreferencesOnSharedPreferenceChangeListenerC1249t72.a(AbstractC1293u7.R5)).intValue(), (String) sharedPreferencesOnSharedPreferenceChangeListenerC1249t72.a(AbstractC1293u7.T5), (String) sharedPreferencesOnSharedPreferenceChangeListenerC1249t72.a(AbstractC1293u7.L5), (String) sharedPreferencesOnSharedPreferenceChangeListenerC1249t72.a(AbstractC1293u7.N5));
            } else if (yq == Yq.f11084m) {
                C1161r7 c1161r75 = AbstractC1293u7.W5;
                B1.r rVar3 = B1.r.f441d;
                int intValue3 = ((Integer) rVar3.f444c.a(c1161r75)).intValue();
                C1161r7 c1161r76 = AbstractC1293u7.Y5;
                SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t73 = rVar3.f444c;
                zq = new Zq(context, yq, intValue3, ((Integer) sharedPreferencesOnSharedPreferenceChangeListenerC1249t73.a(c1161r76)).intValue(), ((Integer) sharedPreferencesOnSharedPreferenceChangeListenerC1249t73.a(AbstractC1293u7.Z5)).intValue(), (String) sharedPreferencesOnSharedPreferenceChangeListenerC1249t73.a(AbstractC1293u7.U5), (String) sharedPreferencesOnSharedPreferenceChangeListenerC1249t73.a(AbstractC1293u7.V5), (String) sharedPreferencesOnSharedPreferenceChangeListenerC1249t73.a(AbstractC1293u7.X5));
            } else {
                zq = null;
            }
            Qq qq = new Qq(zq);
            C0619er c0619er2 = new C0619er(qq, new C1039oG(qq, uq, yi));
            hashMap.put(yq, c0619er2);
            return c0619er2;
        }
        return c0619er;
    }
}
