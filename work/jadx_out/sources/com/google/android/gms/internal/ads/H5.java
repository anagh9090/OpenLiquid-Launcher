package com.google.android.gms.internal.ads;

import B1.C0035p;
import android.content.Intent;
import android.net.Uri;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes.dex */
public final class H5 implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8540a;

    public /* synthetic */ H5(int i6) {
        this.f8540a = i6;
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [com.google.android.gms.internal.ads.si, java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f8540a) {
            case 0:
                return new Object();
            case 1:
                return A1.r.f67A.g;
            case 2:
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setPackage("com.android.vending");
                intent.setData(Uri.parse("https://play.google.com/d"));
                return intent;
            case 3:
                String str = C0035p.f435f.f438c;
                Ct.C(str);
                return str;
            case 4:
                return new ArrayDeque();
            case 5:
                return m2.h.g0();
            case 6:
                return new C1110q(26);
            case 7:
                return new C0515ca(9);
            case 8:
                return new C0515ca(12);
            case 9:
                return A1.r.f67A.f88w;
            case 10:
                return new Object();
            case 11:
                return EnumC1117q6.APP_OPEN;
            case 12:
                return "app_open_ad";
            case 13:
                return EnumC1117q6.BANNER;
            case 14:
                return "banner";
            case 15:
                return new C0959mh();
            case 16:
                return new C0960mi();
            case 17:
                ?? obj = new Object();
                C1161r7 c1161r7 = AbstractC1293u7.f14540X0;
                B1.r rVar = B1.r.f441d;
                obj.f14125k = ((Integer) rVar.f444c.a(c1161r7)).intValue();
                obj.f14126l = ((Integer) rVar.f444c.a(AbstractC1293u7.Pb)).intValue();
                return obj;
            case 18:
                Set set = Collections.EMPTY_SET;
                Ct.C(set);
                return set;
            case 19:
                Set set2 = Collections.EMPTY_SET;
                Ct.C(set2);
                return set2;
            case 20:
                Set set3 = Collections.EMPTY_SET;
                Ct.C(set3);
                return set3;
            case C0898l7.zzm /* 21 */:
                Set set4 = Collections.EMPTY_SET;
                Ct.C(set4);
                return set4;
            case 22:
                Set set5 = Collections.EMPTY_SET;
                Ct.C(set5);
                return set5;
            case 23:
                Set set6 = Collections.EMPTY_SET;
                Ct.C(set6);
                return set6;
            case 24:
                Set set7 = Collections.EMPTY_SET;
                Ct.C(set7);
                return set7;
            case 25:
                return new Object();
            case 26:
                return EnumC1117q6.INTERSTITIAL;
            case 27:
                return "interstitial";
            case 28:
                return EnumC1117q6.AD_LOADER;
            default:
                return "native";
        }
    }

    public /* synthetic */ H5(int i6, boolean z5) {
        this.f8540a = i6;
    }
}
