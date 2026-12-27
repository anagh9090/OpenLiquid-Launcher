package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;

/* loaded from: classes.dex */
public final class Uo implements Gp {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10468a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f10469b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f10470c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f10471d;
    public final Object e;

    public Uo(Context context, C0250Ad c0250Ad, Iq iq, E1.a aVar) {
        this.f10468a = 6;
        this.f10471d = context;
        this.f10469b = c0250Ad;
        this.f10470c = iq;
        this.e = aVar;
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final int b() {
        switch (this.f10468a) {
            case 0:
                return 7;
            case 1:
                return 1;
            case 2:
                return 9;
            case 3:
                return 17;
            case 4:
                return 22;
            case 5:
                return 26;
            case 6:
                return 53;
            default:
                return 35;
        }
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final W2.a e() {
        Xo xo;
        switch (this.f10468a) {
            case 0:
                return At.X(((C0923lp) this.f10469b).e(), new C0822jc(4, this), AbstractC0257Bd.f7313f);
            case 1:
                C1161r7 c1161r7 = AbstractC1293u7.Ia;
                B1.r rVar = B1.r.f441d;
                boolean booleanValue = ((Boolean) rVar.f444c.a(c1161r7)).booleanValue();
                Yo yo = (Yo) this.e;
                if (booleanValue && (xo = yo.f11081b) != null) {
                    return At.Q(xo);
                }
                C1161r7 c1161r72 = AbstractC1293u7.h1;
                SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
                if (!At.k((String) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)) && (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r7)).booleanValue() || (!yo.f11080a.get() && ((El) this.f10471d).f7909b))) {
                    yo.f11080a.set(true);
                    return ((C0250Ad) this.f10469b).c(new CallableC1262td(7, this));
                }
                return At.Q(new Xo(0, new Bundle()));
            case 2:
                return ((C0250Ad) this.f10469b).c(new CallableC1262td(9, this));
            case 3:
                return ((C0250Ad) this.f10469b).c(new CallableC1262td(13, this));
            case 4:
                return ((C0250Ad) this.f10469b).c(new CallableC1262td(17, this));
            case 5:
                return ((C0250Ad) this.f10469b).c(new CallableC1262td(19, this));
            case 6:
                return ((C0250Ad) this.f10469b).c(new CallableC1262td(21, this));
            default:
                return ((C0250Ad) this.f10469b).c(new CallableC1262td(23, this));
        }
    }

    public /* synthetic */ Uo(C0250Ad c0250Ad, Object obj, Object obj2, String str, int i6) {
        this.f10468a = i6;
        this.f10469b = c0250Ad;
        this.f10471d = obj;
        this.f10470c = obj2;
        this.e = str;
    }

    public /* synthetic */ Uo(Object obj, Object obj2, Object obj3, Object obj4, int i6) {
        this.f10468a = i6;
        this.f10469b = obj;
        this.f10470c = obj2;
        this.f10471d = obj3;
        this.e = obj4;
    }
}
